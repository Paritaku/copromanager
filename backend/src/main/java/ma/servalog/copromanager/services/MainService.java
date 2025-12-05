package ma.servalog.copromanager.services;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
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

    public byte[] importCsvLot(MultipartFile file, char separator) {
        if (file == null) {
            throw new NullPointerException("Le fichier ne peut pas être vide");
        }
        if (separator == '.') {
            throw new IllegalArgumentException("Le séparateur ne peut pas être vide ou un point");
        }
        Reader reader;
        try {
            reader = new FileReader(file.getResource().getFile());
            CsvToBean<Lot> csvToBean = new CsvToBeanBuilder(reader)
                    .withType(Lot.class)
                    .withSeparator(separator)
                    .build();

            List<Lot> lots = csvToBean.parse();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

        return null;
    }
}
