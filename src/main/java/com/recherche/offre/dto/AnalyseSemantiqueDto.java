package com.recherche.offre.dto;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Accessors(chain = true)
public class AnalyseSemantiqueDto {

    private int score;
    private List<String> competencesTrouvees;
    private List<String> competencesManquantes;
    private String explication;

}
