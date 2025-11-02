package com.pixmanager.pix_key_api.domain.model;

import java.time.LocalDateTime;

public class PixKey {

    private String id;
    private PixKeyType type;
    private String key;
    private String holderName;
    private String holderDocument;
    private PixKeyStatus status;
    private LocalDateTime createdAt;

    // Flexible Constructor Bodies (Java 25 - JEP 482)
    // Permite validações ANTES da inicialização dos campos
    public PixKey(PixKeyType type, String key, String holderName, String holderDocument) {
        // Validações antes da inicialização
        if (key == null || key.isBlank()) {
            throw new IllegalArgumentException("Chave PIX não pode ser vazia");
        }
        if (holderName == null || holderName.length() < 3) {
            throw new IllegalArgumentException("Nome do titular deve ter no mínimo 3 caracteres");
        }
        if (!type.validateKey(key)) {
            throw new IllegalArgumentException("Formato de chave inválido para o tipo " + type);
        }

        // Inicializa os campos
        this.type = type;
        this.key = key;
        this.holderName = holderName;
        this.holderDocument = holderDocument;
        this.status = PixKeyStatus.ACTIVE;
        this.createdAt = LocalDateTime.now();
    }

    // Getters
    public String getId() {
        return id;
    }

    public PixKeyType getType() {
        return type;
    }

    public String getKey() {
        return key;
    }

    public String getHolderName() {
        return holderName;
    }

    public String getHolderDocument() {
        return holderDocument;
    }

    public PixKeyStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    // Setter para ID (usado pelo mapper de persistência)
    public void setId(String id) {
        this.id = id;
    }
}
