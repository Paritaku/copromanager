package ma.servalog.copromanager.entities;

import java.math.BigDecimal;
import java.math.RoundingMode;

import com.opencsv.bean.CsvBindByName;
import com.opencsv.bean.CsvCustomBindByName;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.servalog.copromanager.services.EtageCoefConverter;
import ma.servalog.copromanager.services.UsageCoefConverter;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Lot {
    @CsvBindByName(column = "LOT_ID")
    private Long lotId;

    @CsvBindByName(column = "BATIMENT")
    private String batiment;

    @CsvBindByName(column = "ESCALIER")
    private String escalier;

    @CsvCustomBindByName(converter = EtageCoefConverter.class, column = "ETAGE")
    private Coef etageCoef;

    @CsvCustomBindByName(converter = UsageCoefConverter.class, column = "USAGE")
    private Coef usagCoef;

    @CsvBindByName(column = "SURFACE")
    private BigDecimal surface;

    private BigDecimal tantieme;

    private BigDecimal percentage_tantieme;

    private BigDecimal percentage_part_charge;

    private BigDecimal charge_annuelle;

    public BigDecimal getSurfacePondere() {
        if (etageCoef == null) {
            throw new NullPointerException("Le coefficient d'etage ne peut pas être nul");
        }
        if (usagCoef == null) {
            throw new NullPointerException("Le coefficient d'usage ne peut pas être nul");
        }
        if (surface == null || surface.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("La surface du lot ne peut pas être inférieure ou égale à 0");
        }
        return surface.multiply(etageCoef.getCoef())
                .multiply(usagCoef.getCoef())
                .setScale(2, RoundingMode.HALF_UP);
    }
}
