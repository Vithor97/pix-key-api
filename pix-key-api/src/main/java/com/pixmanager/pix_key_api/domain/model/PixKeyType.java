package com.pixmanager.pix_key_api.domain.model;

public enum PixKeyType {
    CPF, CNPJ, EMAIL, PHONE, RANDOM;

    // Pattern Matching para tipos primitivos (Java 25 - JEP 507)
    public boolean validateKey(String key) {
        if (key == null || key.isBlank()) {
            return false;
        }

        return switch(this) {
            case CPF -> key.matches("^\\d{11}$");
            case CNPJ -> key.matches("^\\d{14}$");
            case EMAIL -> key.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
            case PHONE -> key.matches("^\\+?\\d{10,15}$");
            case RANDOM -> key.matches("^[a-zA-Z0-9-]{32,36}$");
        };
    }
}
