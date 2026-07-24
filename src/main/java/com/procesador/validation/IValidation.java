package com.procesador.validation;

import com.procesador.model.ColumnConfig;
import com.procesador.model.ValidationResult;

public interface IValidation {
    ValidationResult validate(String value, ColumnConfig config);
}
