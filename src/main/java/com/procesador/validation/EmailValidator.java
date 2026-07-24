package com.procesador.validation;

import java.util.regex.Pattern;

import com.procesador.model.ColumnConfig;
import com.procesador.model.ValidationResult;

public class EmailValidator implements IValidation {
    private static final Pattern EMAIL =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    @Override
    public ValidationResult validate(String value, ColumnConfig config) {

        ValidationResult result = new ValidationResult();

        if(value == null || value.isBlank()){

            if(config.getRequired())
                result.addError("Correo obligatorio");

            return result;
        }

        if(!EMAIL.matcher(value).matches()){
            result.addError("Correo inválido");
        }

        return result;
    }
}
