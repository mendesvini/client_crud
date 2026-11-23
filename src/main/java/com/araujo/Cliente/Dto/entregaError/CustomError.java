package com.araujo.Cliente.Dto.entregaError;

import java.time.Instant;

public class CustomError {

    private Instant moment;
    private Integer status;
    private String errorMessage;
    private String path;

    public CustomError(Instant moment, Integer status, String errorMessage, String path) {
        this.moment = moment;
        this.status = status;
        this.errorMessage = errorMessage;
        this.path = path;
    }

    public Instant getMoment() {
        return moment;
    }

    public Integer getStatus() {
        return status;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public String getPath() {
        return path;
    }
}
