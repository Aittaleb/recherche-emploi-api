package com.recherche.offre.service;

import com.recherche.offre.conf.AIConfiguration;
import com.recherche.offre.dto.AnalyseSemantiqueDto;
import com.recherche.offre.dto.ProfilDto;
import com.recherche.offre.dto.RechercheOffreDetailsDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AnalyseSemantiqueService {

    private final AIConfiguration aiConfiguration;
    private final ChatClient.Builder chatClientBuilder;

    public AnalyseSemantiqueDto demanderUneAnalyse(final RechercheOffreDetailsDto offreDto, final ProfilDto profilDto) {
        try {
            return chatClientBuilder.build().prompt(new Prompt(aiConfiguration.getPromptTemplate().formatted(offreDto.toString(), profilDto.toString()),
                            OllamaChatOptions.builder()
                                    .model(aiConfiguration.getModel())
                                    .temperature(aiConfiguration.getTemperature())
                                    .build())
                    ).call()
                    .entity(AnalyseSemantiqueDto.class);
        } catch (final Exception exception) {
            log.error("Erreur lors de l'appel à l'API d'analyse sémantique : {}", exception.getMessage(), exception);
            return new AnalyseSemantiqueDto()
                    .setScore(0)
                    .setCompetencesTrouvees(null)
                    .setCompetencesManquantes(null)
                    .setExplication("Erreur lors de l'appel à l'API d'analyse sémantique");
        }
    }

}