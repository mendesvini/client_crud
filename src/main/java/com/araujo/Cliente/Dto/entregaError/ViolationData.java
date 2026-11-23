package com.araujo.Cliente.Dto.entregaError;


import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class ViolationData extends CustomError{

    public ViolationData(Instant moment, Integer status, String errorMessage, String path) {
        super(moment, status, errorMessage, path);
    }

    List<FildError> fildError = new ArrayList<>();

    public void addFildError(String fild, String message) {
        fildError.add(new FildError(fild,message));
    }

    public List<FildError> getFildError() {
        return fildError;
    }


}
