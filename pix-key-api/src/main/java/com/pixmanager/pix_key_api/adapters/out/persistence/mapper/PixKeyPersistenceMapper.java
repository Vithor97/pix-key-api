package com.pixmanager.pix_key_api.adapters.out.persistence.mapper;

import com.pixmanager.pix_key_api.adapters.out.persistence.entity.PixKeyEntity;
import com.pixmanager.pix_key_api.domain.model.PixKey;
import com.pixmanager.pix_key_api.domain.model.PixKeyType;
import org.springframework.stereotype.Component;

@Component
public class PixKeyPersistenceMapper {

    public PixKeyEntity toEntity(PixKey domain) {
        PixKeyEntity entity = new PixKeyEntity();
        entity.setId(domain.getId());
        entity.setType(domain.getType().name());
        entity.setKey(domain.getKey());
        entity.setHolderName(domain.getHolderName());
        entity.setHolderDocument(domain.getHolderDocument());
        entity.setStatus(domain.getStatus().name());
        entity.setCreatedAt(domain.getCreatedAt());
        return entity;
    }

    public PixKey toDomain(PixKeyEntity entity) {
        PixKey domain = new PixKey(
                PixKeyType.valueOf(entity.getType()),
                entity.getKey(),
                entity.getHolderName(),
                entity.getHolderDocument()
        );
        domain.setId(entity.getId());
        return domain;
    }
}
