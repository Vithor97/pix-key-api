package com.pixmanager.pix_key_api.application.ports.in;

import com.pixmanager.pix_key_api.domain.model.PixKey;

public interface CreatePixKeyUseCase {

    record CreatePixKeyCommand(
            String type,
            String key,
            String holderName,
            String holderDocument
    ) {}

    PixKey execute(CreatePixKeyCommand command);
}
