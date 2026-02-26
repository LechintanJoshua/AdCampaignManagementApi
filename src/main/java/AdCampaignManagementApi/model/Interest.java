package AdCampaignManagementApi.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Entitate care reprezinta un interes
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "interests")
public class Interest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotBlank(message = "Numele este obligatoriu")
    @Size(min = 2, max = 30, message = "Numele trebuie sa fie intre 2 si 30 de caractere")
    @Column(unique = true)
    private String name;

    @ManyToMany(mappedBy = "interests", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<AppUser> users;
}
