package com.procesador.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.procesador.validation.IValidation;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor

public class ColumnConfig {
    private String name;
    private int columnIndex;
    private ColumnType type;
    @JsonIgnore
    private transient IValidation validator;

    private Boolean required;
    private Boolean unique;

    private Integer minLength;
    private Integer maxLength;

    private Integer min;
    private Integer max;

    private Double minDecimal;
    private Double maxDecimal;

    private String regex;

    private String dateFormat;

    private Boolean trim;
    private Boolean capitalize;
}
