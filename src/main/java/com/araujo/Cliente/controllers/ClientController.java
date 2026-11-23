package com.araujo.Cliente.controllers;

import com.araujo.Cliente.services.ClientService;
import com.araujo.Cliente.Dto.ClientDto;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping(value = "/client")
public class ClientController {
    private ClientService clientService;
    @Autowired
    public void setClientService(ClientService clientService) {
        this.clientService = clientService;
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<ClientDto> getClientById(@PathVariable Long id) {
        ClientDto clientDto = clientService.findById(id);
        return ResponseEntity.ok(clientDto);
    }

    @GetMapping
    public ResponseEntity<Page<ClientDto>> getAllClients(Pageable pageable) {
        Page<ClientDto> clientDtoPage = clientService.findAll(pageable);
        return ResponseEntity.ok(clientDtoPage);
    }

    @PostMapping
    public ResponseEntity<ClientDto> saveClient(@Valid  @RequestBody ClientDto clientDto) {
        clientDto = clientService.insertNewClient(clientDto);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").
                buildAndExpand(clientDto.getId()).toUri();
        return ResponseEntity.created(uri).body(clientDto);
    }

    @PostMapping(value= "/{id}")
    public ResponseEntity<ClientDto>update(@PathVariable Long id,@Valid @RequestBody ClientDto clientDto){
        clientDto = clientService.updateClient(clientDto,id);
        return ResponseEntity.ok(clientDto);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<ClientDto> deleteClient(@PathVariable Long id) {
        clientService.deleteClient(id);
        return ResponseEntity.noContent().build();
    }


}
