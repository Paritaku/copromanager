package ma.servalog.copromanager.services;

import com.opencsv.bean.AbstractBeanField;
import com.opencsv.exceptions.CsvConstraintViolationException;
import com.opencsv.exceptions.CsvDataTypeMismatchException;

import lombok.NoArgsConstructor;
import ma.servalog.copromanager.entities.Coef;
import ma.servalog.copromanager.enums.TypeCoef;

@NoArgsConstructor
public class UsageCoefConverter extends AbstractBeanField<Coef, String> {
    private static CoefService coefService;

    public UsageCoefConverter(CoefService coefService) {
        UsageCoefConverter.coefService = coefService;
    }

    @Override
    protected Object convert(String value) throws CsvDataTypeMismatchException, CsvConstraintViolationException {
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Paramètre invalide pour la colonne usage");
        }

        return coefService.findCoefByTypeAndName(value, TypeCoef.USAGE);
    }

}
