package com.pixmanager.pix_key_api.config;

import com.pixmanager.pix_key_api.application.ports.out.PixKeyRepositoryPort;
import com.pixmanager.pix_key_api.application.service.CreatePixKeyService;
import com.pixmanager.pix_key_api.application.service.FindPixKeyService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public CreatePixKeyService createPixKeyService(PixKeyRepositoryPort repositoryPort) {
        return new CreatePixKeyService(repositoryPort);
    }

    @Bean
    public FindPixKeyService findPixKeyService(PixKeyRepositoryPort repositoryPort) {
        return new FindPixKeyService(repositoryPort);
    }
}
