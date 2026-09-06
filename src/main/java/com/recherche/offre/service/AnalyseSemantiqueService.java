package com.recherche.offre.service;

import com.recherche.offre.conf.AIConfiguration;
import com.recherche.offre.dto.AnalyseSemantiqueDto;
import com.recherche.offre.dto.ProfilDto;
import com.recherche.offre.dto.RechercheOffreDetailsDto;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AnalyseSemantiqueService {

    private final AIConfiguration aiConfiguration;
    private final ChatClient.Builder chatClientBuilder;

    public AnalyseSemantiqueDto demanderUneAnalyse(final RechercheOffreDetailsDto offreDto, final ProfilDto profilDto) {
        return chatClientBuilder.build().prompt(new Prompt(aiConfiguration.getPromptTemplate().formatted(offreDto.toString(), profilDto.toString()),
                        OllamaChatOptions.builder()
                                .model(aiConfiguration.getModel())
                                .temperature(aiConfiguration.getTemperature())
                                .build())
                ).call()
                .entity(AnalyseSemantiqueDto.class);
    }

}