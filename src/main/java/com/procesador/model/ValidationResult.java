package com.procesador.model;

import java.util.ArrayList;
import java.util.List;

public class ValidationResult {
    private List<String> errors = new ArrayList<>();

    public void addError(String error){
        errors.add(error);
    }

    public void addErrors(List<String> nuevos) {
        errors.addAll(nuevos);
    }

    public boolean isValid(){
        return errors.isEmpty();
    }

    public List<String> getErrors(){
        return errors;
    }
}
