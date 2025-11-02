package com.pixmanager.pix_key_api.adapters.out.persistence.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "pix_keys")
public class PixKeyEntity {

    @Id
    private String id;

    private String type;

    @Indexed(unique = true)
    private String key;

    private String holderName;
    private String holderDocument;
    private String status;
    private LocalDateTime createdAt;

    // Construtores
    public PixKeyEntity() {}

    public PixKeyEntity(String type, String key, String holderName,
                        String holderDocument, String status, LocalDateTime createdAt) {
        this.type = type;
        this.key = key;
        this.holderName = holderName;
        this.holderDocument = holderDocument;
        this.status = status;
        this.createdAt = createdAt;
    }

    // Getters e Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getHolderName() {
        return holderName;
    }

    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }

    public String getHolderDocument() {
        return holderDocument;
    }

    public void setHolderDocument(String holderDocument) {
        this.holderDocument = holderDocument;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}