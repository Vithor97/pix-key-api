package com.pixmanager.pix_key_api.application.service;

import com.pixmanager.pix_key_api.application.ports.in.FindPixKeyUseCase;
import com.pixmanager.pix_key_api.application.ports.out.PixKeyRepositoryPort;
import com.pixmanager.pix_key_api.domain.exception.PixKeyNotFoundException;
import com.pixmanager.pix_key_api.domain.model.PixKey;

public class FindPixKeyService implements FindPixKeyUseCase {

    private final PixKeyRepositoryPort repositoryPort;

    public FindPixKeyService(PixKeyRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public PixKey findByKey(String key) {
        return repositoryPort.findByKey(key)
                .orElseThrow(() -> new PixKeyNotFoundException(
                        "Chave PIX não encontrada: " + key
                ));
    }
}
