package AdCampaignManagementApi.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Entitate care reprezinta un advertiser
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "advertisers")
public class Advertiser {
    /**
     *
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotBlank(message = "Numele este obligatoriu")
    @Size(min = 3, max = 30, message = "Numele trebuie sa aibe intre 3 si 30 de caractere")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Email-ul este obligatoriu")
    @Email(message = "Formatul email-ului nu este valid")
    @Column(unique = true)
    private String email;

    @NotBlank(message = "Industria este obligatorie")
    @Size(min = 2, max = 30, message = "Numele trebuie sa aibe intre 3 si 30 de caractere")
    private String industry;

    @OneToMany(mappedBy = "advertiser", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Campaign> campaigns;
}
