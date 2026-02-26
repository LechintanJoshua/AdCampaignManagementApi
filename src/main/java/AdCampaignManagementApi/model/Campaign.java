package AdCampaignManagementApi.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

/**
 * Entitate care reprezinta o campanie
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "campaigns")
public class Campaign {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Numele este obligatoriu")
    @Size(min = 2, max = 30, message = "Numele trebuie sa fie intre 2 si 30 de caractere")
    @Column(nullable = false)
    private String name;

    @NotNull(message = "Bugetul este obligatoriu")
    @Min(value = 1, message = "Bugetul trebuie sa fie pozitiv (minim 1)")
    private Double budget;

    @NotNull(message = "Statusul este obligatoriu")
    @Enumerated(EnumType.STRING)
    private Status status;

    @CreationTimestamp
    private LocalDateTime date;

    @ManyToOne
    @JoinColumn(name = "advertiser_id", nullable = false)
    private Advertiser advertiser;

    public enum Status {ACTIVE, PAUSED, ENDED}
}

