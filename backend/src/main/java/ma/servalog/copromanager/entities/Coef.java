package ma.servalog.copromanager.entities;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.DecimalMin;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.servalog.copromanager.enums.TypeCoef;

@Entity
@Data
@Builder
@Table(uniqueConstraints = @UniqueConstraint(columnNames = { "type_coef", "intitule" }))
@NoArgsConstructor
@AllArgsConstructor
public class Coef {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TypeCoef typeCoef;

    @Column(nullable = false, unique = true)
    private String nom;

    @Column(nullable = false, scale = 2)
    @DecimalMin(value = "0.0", inclusive = false, message = "Le coefficient doit être supérieure à 0")
    private BigDecimal coef;
}
