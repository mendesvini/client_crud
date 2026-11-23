package com.araujo.Cliente.services;

import com.araujo.Cliente.Dto.ClientDto;
import com.araujo.Cliente.entities.Client;
import com.araujo.Cliente.repositories.ClientRepository;
import com.araujo.Cliente.services.exceptions.DatabaseException;
import com.araujo.Cliente.services.exceptions.ResourceAlreadyExist;
import com.araujo.Cliente.services.exceptions.ResourseNotFoundException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


@Service
public class ClientService {
    private ClientRepository clientRepository;
    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public ClientDto findById(Long id) {
        Client client = clientRepository.findById(id).orElseThrow(()-> new ResourseNotFoundException("Cliente não encontrado"));
        ClientDto clientDto = new ClientDto(client);
        return clientDto;
    }

    public Page<ClientDto> findAll(Pageable pageable) {
        Page<Client> clients = clientRepository.findAll(pageable);
        return clients.map(x -> new ClientDto(x));
    }

    private void transfereData(ClientDto clientDto, Client client) {
        String cpfLimpo = clientDto.getCpf().replaceAll("[^\\p{L}\\p{N}]", "");
        client.setName(clientDto.getName());
        client.setCpf(cpfLimpo);
        client.setIncome(clientDto.getIncome());
        client.setBirthDate(clientDto.getBirthDate());
        client.setChildren(clientDto.getChildren());
    }

    public ClientDto insertNewClient(ClientDto clientDto) {
        try{
            Client client = new Client();
            transfereData(clientDto, client);
            client = clientRepository.save(client);
            return new ClientDto(client);
        }catch(DataIntegrityViolationException e){
            throw new ResourceAlreadyExist("O cpf já esta cadastrado, utilize outro cpf");
        }

    }

    public ClientDto updateClient(ClientDto clientDto,Long id) {
        try{
            Client client = clientRepository.getReferenceById(id);
            transfereData(clientDto, client);
            client = clientRepository.save(client);
            return new ClientDto(client);
        }catch(EntityNotFoundException e){
            throw new ResourseNotFoundException("Cliente não encontrado");
        }
    }

    public void deleteClient(Long id) {
        if(!clientRepository.existsById(id)){
            throw new ResourseNotFoundException("Cliente não encontrado");
        }
        try{
            clientRepository.deleteById(id);
        }catch(DataIntegrityViolationException e){
            throw new DatabaseException("Violação do Banco de Dados");
        }
    }
}
