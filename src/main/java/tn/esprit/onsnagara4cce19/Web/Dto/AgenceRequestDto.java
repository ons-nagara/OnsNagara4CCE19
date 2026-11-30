package tn.esprit.onsnagara4cce19.Web.Dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class AgenceRequestDto {

    private Long idAgence;
    private String nom;
    private String ville;
    private String adresse;
    private String telephone;
}