package tn.esprit.autoloc.web.dto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AgenceDTO {


    private Long idAgence;
    private String nomAgence;   // 'nom' renommé pour l'API
    private String ville;
    private String adresse;
    private String telephone;
}