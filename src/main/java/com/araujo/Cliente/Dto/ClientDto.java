package com.araujo.Cliente.Dto;

import com.araujo.Cliente.entities.Client;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public class ClientDto {
    private Long id;

    @NotBlank(message = "Campo requerido")
    @Size(min =3,max = 80,message = "O nome deve ter entre 3 e 80 caracteres")
    private String name;
    @Pattern(regexp = "\\d+", message = "O campo deve conter apenas números")
    @Size(min = 11,max=11,message = "Cpf invalido")
    private String cpf;
    @Positive(message = "O valor da renda deve ser positivo")
    private Double income;
    @PastOrPresent
    private LocalDate birthDate;
    private Integer children;

    public ClientDto(Long id, String name, String cpf, Double income, LocalDate birthDate, Integer children) {
        this.id = id;
        this.name = name;
        this.cpf = cpf;
        this.income = income;
        this.birthDate = birthDate;
        this.children = children;
    }

    public ClientDto(Client client) {
        this.id = client.getId();
        this.name = client.getName();
        this.cpf = client.getCpf();
        this.income = client.getIncome();
        this.birthDate = client.getBirthDate();
        this.children = client.getChildren();
    }

    public ClientDto() {}

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCpf() {
        return cpf;
    }

    public Double getIncome() {
        return income;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public Integer getChildren() {
        return children;
    }
}
