package com.pixmanager.pix_key_api.adapters.out.persistence;

import com.pixmanager.pix_key_api.adapters.out.persistence.mapper.PixKeyPersistenceMapper;
import com.pixmanager.pix_key_api.application.ports.out.PixKeyRepositoryPort;
import com.pixmanager.pix_key_api.domain.model.PixKey;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class PixKeyPersistenceAdapter implements PixKeyRepositoryPort {

    private final PixKeyMongoRepository repository;
    private final PixKeyPersistenceMapper mapper;

    public PixKeyPersistenceAdapter(PixKeyMongoRepository repository,
                                    PixKeyPersistenceMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public PixKey save(PixKey pixKey) {
        var entity = mapper.toEntity(pixKey);
        var savedEntity = repository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public Optional<PixKey> findByKey(String key) {
        return repository.findByKey(key)
                .map(mapper::toDomain);
    }

    @Override
    public boolean existsByKey(String key) {
        return repository.existsByKey(key);
    }
}
