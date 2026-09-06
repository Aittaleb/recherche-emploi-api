package com.recherche.offre.dto;

import lombok.Data;

import java.util.List;

@Data
public class AnalyseSemantiqueDto {

    private int score;
    private List<String> competencesTrouvees;
    private List<String> competencesManquantes;
    private String explication;

}
