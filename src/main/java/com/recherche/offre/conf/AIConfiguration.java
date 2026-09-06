package com.recherche.offre.conf;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
@Getter
public class AIConfiguration {

    @Value("${assistant.ai.prompt.template}")
    private String promptTemplate;

    @Value("${assistant.ai.model}")
    private String model;

    @Value("${assistant.ai.model.temperature}")
    private Double temperature;
}
