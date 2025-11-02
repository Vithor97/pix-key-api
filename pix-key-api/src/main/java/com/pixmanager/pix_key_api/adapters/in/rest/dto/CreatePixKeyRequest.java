package com.pixmanager.pix_key_api.adapters.in.rest.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreatePixKeyRequest(

        @NotBlank(message = "Tipo é obrigatório")
        String type,

        @NotBlank(message = "Chave é obrigatória")
        @Size(max = 77, message = "Chave não pode ter mais de 77 caracteres")
        String key,

        @NotBlank(message = "Nome do titular é obrigatório")
        @Size(min = 3, max = 100, message = "Nome deve ter entre 3 e 100 caracteres")
        String holderName,

        String holderDocument
) {}
