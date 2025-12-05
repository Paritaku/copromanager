package ma.servalog.copromanager.services;

import java.lang.ProcessBuilder.Redirect.Type;

import org.springframework.stereotype.Service;

import com.opencsv.bean.AbstractBeanField;
import com.opencsv.exceptions.CsvConstraintViolationException;
import com.opencsv.exceptions.CsvDataTypeMismatchException;

import lombok.RequiredArgsConstructor;
import ma.servalog.copromanager.entities.Coef;
import ma.servalog.copromanager.enums.TypeCoef;
import ma.servalog.copromanager.repositories.CoefRepository;

@Service
@RequiredArgsConstructor
public class CoefConverter extends AbstractBeanField<Coef, String> {
    private final CoefRepository coefRepository;
    private final CoefService coefService;
    private TypeCoef typeCoef;

    @Override
    protected Object convert(String value) throws CsvDataTypeMismatchException, CsvConstraintViolationException {
        return coefService.findCoefByTypeAndName(value, typeCoef);
    }

}
