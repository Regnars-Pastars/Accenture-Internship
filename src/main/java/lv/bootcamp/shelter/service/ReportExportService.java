package lv.bootcamp.shelter.service;

import lv.bootcamp.shelter.model.Animal;
import lv.bootcamp.shelter.service.data.ImportResult;
import lv.bootcamp.shelter.service.data.ShelterReportData;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ReportExportService {

    public void writeReport(List<ShelterReportData> reportDataList) {

        for (ShelterReportData reportData : reportDataList) {
            List<Animal> allAnimals = reportData.importResult().allAnimals();
        }
        try (BufferedWriter bw = Files.newBufferedWriter(Path.of("intake.csv"), StandardCharsets.UTF_8)) {
            bw.write("====Shelter intake report====");
            bw.newLine();
            bw.newLine();
            bw.write("Date: " + LocalDate.now());
            bw.newLine();
            bw.write("Total imported: " + allAnimals.size());
            bw.newLine();
            bw.write("Total skipped: " + reportData.importResult().skippedCount());
            bw.newLine();
            bw.newLine();
            bw.write("====Unique species====");
            bw.newLine();
            bw.newLine();
            bw.write(getUniqueSpecies(reportData));
            bw.newLine();
            writeSpeciesBreakdown(bw, reportData);
            bw.newLine();
            writeOldest(bw, reportData);
            bw.newLine();
            writeAnimalsNeedingVetInput(bw, reportData);
            writeSkippedRows(bw, reportData);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        // TODO Step 4:
        // 1) Write upload-report.txt in required format.
        // 2) Include generated date, imported/skipped totals.
        // 3) Include unique species and per-species breakdown.
        // 4) Include oldest animal per species.
        // 5) Include animalsNeedingVetInput as name(species), name2(species2).
        // 6) Use UTF-8 and try-with-resources.

        throw new UnsupportedOperationException("TODO: implement report export");
    }
    private String getUniqueSpecies(ShelterReportData reportData) {
        return String.join(", ", reportData.uniqueSpecies());
    }

    private void writeSpeciesBreakdown(BufferedWriter bw, ShelterReportData reportData) throws IOException {
        bw.write("====Per-species breakdown====");
        bw.newLine();

        for (String species : reportData.uniqueSpecies()) {
            List<Animal> speciesAnimals = reportData.animalsBySpecies().getOrDefault(species, List.of());
            int total = speciesAnimals.size();
            String vaccinatedOutOfTotal = reportData.vaccinatedPerSpecie().getOrDefault(species, "0/0");
            String line = String.format("%-8s %d total, %s vaccinated", species + ":", total, vaccinatedOutOfTotal);
            bw.write(line);
            bw.newLine();
        }
    }

    private void writeOldest(BufferedWriter bw, ShelterReportData reportData) throws IOException {
        bw.write("====Oldest per species====");
        bw.newLine();

        for (Animal animal : reportData.oldestAnimalPerSpecie().values()) {
            String line = String.format("%-8s %s (age %d)", animal.getSpecies() + ":", animal.getName(), animal.getAge());
            bw.write(line);
            bw.newLine();
        }
    }

    private void writeAnimalsNeedingVetInput(BufferedWriter bw, ShelterReportData reportData) throws IOException {
        bw.write("====Needs Vet input====");
        for (Animal animal : reportData.animalsNeedingVetInput()) {
            bw.newLine();
            bw.write(String.format("%s(%s)", animal.getName(), animal.getSpecies()));
        }
    }

    private void writeSkippedRows(BufferedWriter bw, ShelterReportData reportData) throws IOException {
        bw.newLine();
        bw.write("Invalid Rows: " + String.join(", ", reportData.importResult().skippedRows().toString()));
    }
}
