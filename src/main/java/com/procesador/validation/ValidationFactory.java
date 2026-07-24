package com.procesador.validation;

import com.procesador.model.ColumnConfig;
import com.procesador.model.ColumnType;

public class ValidationFactory {

    public static IValidation createValidator(ColumnType type) {
        return switch (type) {
            case STRING -> new StringValidator();
            case INTEGER -> new IntegerValidator();
            case EMAIL -> new EmailValidator();
            default -> null;
        };
    }

    public static void assignValidator(ColumnConfig config) {
        if (config.getType() != null) {
            config.setValidator(createValidator(config.getType()));
        }
    }
}
