package com.provaSubstitutiva.SoftAgil.gerencia;

import com.fasterxml.jackson.annotation.JsonCreator;

import java.util.Locale;

public enum Prioridade {
    BAIXA,
    MEDIA,
    ALTA;

    @JsonCreator
    public static Prioridade fromJson(String valor) {
        return valueOf(valor.toUpperCase(Locale.ROOT));
    }
}
