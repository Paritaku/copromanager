package ma.servalog.copromanager.services;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;

import lombok.RequiredArgsConstructor;
import ma.servalog.copromanager.entities.Lot;

@Service
@RequiredArgsConstructor
public class MainService {
    private final CoefService coefService;

    public List<Lot> importCsvLot(MultipartFile file, char separator, BigDecimal charge) {
        if (file == null) {
            throw new NullPointerException("Le fichier ne peut pas être vide");
        }
        if (separator == '.') {
            throw new IllegalArgumentException("Le séparateur ne peut pas être vide ou un point");
        }
        if (charge.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Le montant des charges générales ne peut pas être inférieure ou égale à 0");
        }

        Reader reader;
        try {
            reader = new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8);
            new EtageCoefConverter(coefService);
            new UsageCoefConverter(coefService);
            CsvToBean<Lot> csvToBean = new CsvToBeanBuilder<Lot>(reader)
                    .withType(Lot.class)
                    .withSeparator(separator)
                    .withIgnoreLeadingWhiteSpace(true)
                    .withIgnoreQuotations(true)
                    .build();

            List<Lot> lots = csvToBean.parse();
            double totalPondere = lots.stream()
                    .mapToDouble(l -> l.getSurfacePondere().doubleValue())
                    .sum();
            if (totalPondere <= 0) {
                throw new IllegalStateException(
                        "Vérifiez les champs du fichier csv. Total pondéré incorrect: " + totalPondere);
            }

            lots.forEach(l -> l.setTantieme(
                    l.getSurfacePondere()
                            .multiply(BigDecimal.valueOf(1000))
                            .divide(BigDecimal.valueOf(totalPondere), 2, RoundingMode.HALF_UP)));

            lots.forEach(l -> {
                l.setPercentage_tantieme(
                        l.getTantieme()
                                .multiply(BigDecimal.valueOf(100))
                                .divide(BigDecimal.valueOf(1000), 2, RoundingMode.HALF_UP));

            });

            double sumTantieme = lots.stream().mapToDouble(l -> l.getTantieme().doubleValue()).sum();
            lots.forEach(l -> l.setPercentage_part_charge(
                    l.getPercentage_tantieme().divide(BigDecimal.valueOf(sumTantieme), 2, RoundingMode.HALF_UP)
                            .multiply(BigDecimal.valueOf(100))));

            lots.forEach(l -> l.setCharge_annuelle(
                    l.getPercentage_part_charge().multiply(charge).divide(BigDecimal.valueOf(100), 2,
                            RoundingMode.HALF_UP)));

            return lots;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
}
