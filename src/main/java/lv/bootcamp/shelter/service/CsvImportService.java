package lv.bootcamp.shelter.service;

import lombok.extern.slf4j.Slf4j;
import lv.bootcamp.shelter.model.Animal;
import lv.bootcamp.shelter.service.data.ImportResult;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Slf4j
public class CsvImportService {

    public ImportResult importAnimals(Path inputPath) throws IOException {
        log.info("Starting import from {}", inputPath);

        List<Animal> allAnimals = new ArrayList<>();
        int skippedCount = 0;
        List<Integer> skippedLines = new ArrayList<>();
        return new ImportResult(allAnimals, skippedCount, skippedLines);
        BufferedReader in = new BufferedReader(new FileReader("intake.csv"));
        try (BufferedReader br = Files.newBufferedReader(inputPath, StandardCharsets.UTF_8)) {
            String header = br.readLine();
            String line;
            int lines = 0;

            while ((line = br.readLine()) != null) {
                lines++;
                String[] parts = line.split(",", -1);
                if (parts.length < 5) {
                    log.warn("Skipping malformed line: {}", line);
                    skippedCount++;
                    continue;
                }

                String name;
                if (parts[0].trim().isBlank()) {
                    log.warn("Invalid value: name cant be blank in line: {}", line);
                    skippedCount++;
                    skippedLines.add(lines);
                    continue;
                }
                name = parts[0].trim();

                String species;
                if (parts[1].trim().isBlank()) {
                    log.warn("Invalid value: species cant be blank in line: {}", line);
                    skippedCount++;
                    skippedLines.add(lines);
                    continue;
                }
                species = parts[1].trim();
                
                Integer age;
                String ageLine = parts[2].trim();
                if (ageLine.isBlank()) {
                    age = null;
                } else {
                    try {
                        age =  Integer.parseInt(ageLine);
                    } catch (NumberFormatException e) {
                        log.warn("Invalid age |{}| in line: |{}|", ageLine, line);
                        skippedCount++;
                        skippedLines.add(lines);
                        continue;
                    }
                }

                boolean vaccinated = Boolean.parseBoolean(parts[3].trim());
                LocalDate intakeDate;
                try {
                    intakeDate = LocalDate.parse(parts[4].trim(), DateTimeFormatter.ofPattern("dd.MM.yyyy"));
                } catch  (DateTimeParseException e) {
                    log.warn("Invalid date |{}| in line: |{}|",  parts[4].trim(), line);
                    skippedCount++;
                    skippedLines.add(lines);
                    continue;
                }

                Animal animal = new Animal (name, species, age, vaccinated, intakeDate);
                allAnimals.add(animal);
                log.info("Successfully imported animal named: |{}|!🎉", name);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        // TODO Step 1:
        // 1) Read intake.csv with UTF-8. done
        // 2) Skip header row. done
        // 3) Skip malformed rows and log warnings. done
        // 4) Allow blank age as unknown (null), but reject non-numeric age values. done
        // 5) Parse intakeDate using DateTimeFormatter. done
        // 6) Map each row to Animal object. done

        return new ImportResult(allAnimals, skippedCount, skippedLines);
    }
}
