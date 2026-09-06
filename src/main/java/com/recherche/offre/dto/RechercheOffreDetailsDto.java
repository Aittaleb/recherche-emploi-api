package com.recherche.offre.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.util.CollectionUtils;

import java.io.Serializable;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@Accessors(chain = true)
public class RechercheOffreDetailsDto extends RechercheOffreDto implements Serializable {

    private String description;
    private String typeContratLibelle;
    private String natureContrat;
    private String experienceLibelle;
    private String dureeTravail;

    @Override
    public String toString() {

        final StringBuilder competencesStr = new StringBuilder();
        final List<SkillDto> competences = super.getCompetences();
        if (!CollectionUtils.isEmpty(competences)) {
            for (SkillDto skill : competences) {
                competencesStr.append(skill.getLibelle()).append(", ");
            }
        }

        return "Offre de travail : " + super.getIntituleOffre() + ", Lieu : " + super.getLieuTravail() + ", Code postal : " + super.getCodePostal() + ", Salaire : " + super.getSalaire() + ", Description : " + description + ", Type de contrat : " + typeContratLibelle + ", Nature du contrat : " + natureContrat + ", Experience requise : " + experienceLibelle + ", Duree du travail : " + dureeTravail
                + ", Competences requises : " + competencesStr;
    }
}
