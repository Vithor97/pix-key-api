package com.pixmanager.pix_key_api.application.service;

import com.pixmanager.pix_key_api.application.ports.in.CreatePixKeyUseCase;
import com.pixmanager.pix_key_api.application.ports.out.PixKeyRepositoryPort;
import com.pixmanager.pix_key_api.domain.exception.PixKeyAlreadyExistsException;
import com.pixmanager.pix_key_api.domain.model.PixKey;
import com.pixmanager.pix_key_api.domain.model.PixKeyType;

public class CreatePixKeyService implements CreatePixKeyUseCase {

    private final PixKeyRepositoryPort repositoryPort;

    public CreatePixKeyService(PixKeyRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public PixKey execute(CreatePixKeyCommand command) {
        // Verifica se a chave já existe
        if (repositoryPort.existsByKey(command.key())) {
            throw new PixKeyAlreadyExistsException(
                    "Chave PIX já cadastrada: " + command.key()
            );
        }

        // Converte o tipo String para Enum
        PixKeyType type;
        try {
            type = PixKeyType.valueOf(command.type().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    "Tipo inválido. Tipos aceitos: CPF, CNPJ, EMAIL, PHONE, RANDOM"
            );
        }

        // Cria o domínio (validações automáticas no construtor)
        PixKey pixKey = new PixKey(
                type,
                command.key(),
                command.holderName(),
                command.holderDocument()
        );

        // Salva e retorna
        return repositoryPort.save(pixKey);
    }
}
