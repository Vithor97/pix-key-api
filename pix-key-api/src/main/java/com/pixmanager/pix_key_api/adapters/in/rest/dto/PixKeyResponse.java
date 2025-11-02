package com.pixmanager.pix_key_api.adapters.in.rest.dto;

import com.pixmanager.pix_key_api.domain.model.PixKey;

import java.time.LocalDateTime;

public record PixKeyResponse(
        String id,
        String type,
        String key,
        String holderName,
        String holderDocument,
        String status,
        LocalDateTime createdAt
) {
    public static PixKeyResponse from(PixKey pixKey) {
        return new PixKeyResponse(
                pixKey.getId(),
                pixKey.getType().name(),
                pixKey.getKey(),
                pixKey.getHolderName(),
                pixKey.getHolderDocument(),
                pixKey.getStatus().name(),
                pixKey.getCreatedAt()
        );
    }
}
