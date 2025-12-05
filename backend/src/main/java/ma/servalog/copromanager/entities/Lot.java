package ma.servalog.copromanager.entities;

import java.math.BigDecimal;
import java.math.RoundingMode;

import com.opencsv.bean.CsvBindByName;
import com.opencsv.bean.CsvBindByPosition;
import com.opencsv.bean.CsvCustomBindByName;

import lombok.Builder;
import lombok.Data;
import ma.servalog.copromanager.services.CoefConverter;

@Data
@Builder
public class Lot {
    @CsvBindByName(column = "LOT_ID")
    @CsvBindByPosition(position = 0)
    private Long lotId;

    @CsvBindByPosition(position = 1)
    @CsvBindByName(column = "BATIMENT")
    private String batiment;

    @CsvBindByPosition(position = 2)
    @CsvBindByName(column = "ESCALIER")
    private String escalier;

    @CsvBindByPosition(position = 3)
    @CsvBindByName(column = "ETAGE")
    @CsvCustomBindByName(converter = CoefConverter.class)
    private Coef etageCoef;

    @CsvBindByPosition(position = 4)
    @CsvBindByName(column = "USAGE")
    private Coef usagCoef;

    @CsvBindByPosition(position = 5)
    @CsvBindByName(column = "SURFACE")
    private BigDecimal surface;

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
