package com.pixmanager.pix_key_api.application.ports.out;

import com.pixmanager.pix_key_api.domain.model.PixKey;

import java.util.Optional;

public interface PixKeyRepositoryPort {

    PixKey save(PixKey pixKey);

    Optional<PixKey> findByKey(String key);

    boolean existsByKey(String key);
}
