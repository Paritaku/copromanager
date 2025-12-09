package ma.servalog.copromanager.controllers;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import lombok.RequiredArgsConstructor;
import ma.servalog.copromanager.services.MainService;

import java.math.BigDecimal;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequiredArgsConstructor
public class MainController {
    private final MainService mainService;

    @PostMapping("/import")
    public ResponseEntity<?> importCsv(@RequestParam MultipartFile file, @RequestParam char separator,
            @RequestParam BigDecimal charge) {
        if (file == null) {
            return ResponseEntity.badRequest().body("Aucun fichier a été importé");
        }

        if (!file.getOriginalFilename().endsWith(".csv")) {
            return ResponseEntity.badRequest().body("Vous devez passer un fichier csv");
        }
        return ResponseEntity.ok(mainService.importCsvLot(file, separator, charge));
    }
}
