package com.pixmanager.pix_key_api.application.ports.in;

import com.pixmanager.pix_key_api.domain.model.PixKey;

public interface FindPixKeyUseCase {

    PixKey findByKey(String key);
}