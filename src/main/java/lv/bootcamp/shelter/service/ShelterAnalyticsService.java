package lv.bootcamp.shelter.service;

import lv.bootcamp.shelter.model.Animal;
import lv.bootcamp.shelter.service.data.ImportResult;
import lv.bootcamp.shelter.service.data.ShelterReportData;

import java.util.*;
import java.util.stream.Collectors;
public class ShelterAnalyticsService {
// in total there are these values: name, age, species, vaccinated, intakeDate,
    public ShelterReportData buildReportData(ImportResult importResult) {

        List<Animal> allAnimals = importResult.allAnimals();
        allAnimals.sort(Comparator.comparing(Animal::getName));
        allAnimals.sort(Comparator.comparing(Animal::getAge));
        allAnimals.sort(Comparator.comparing(Animal::getIntakeDate));

        Set<String> uniqueSpecies = allAnimals.stream()
                .map(Animal::getSpecies)
                .sorted(Comparator.naturalOrder())
                .collect(Collectors.toCollection(TreeSet::new));

        Map<String, List<Animal>> animalsBySpecies = allAnimals.stream()
                .collect(Collectors.groupingBy(Animal::getSpecies, TreeMap::new, Collectors.toCollection(ArrayList::new)));

        List<String> animalsNeedingVetInput = new ArrayList<>();

        // TODO Step 2:
        // Fill all collections:
        // - allAnimals (already available from import)
        // - uniqueSpecies
        // - animalsBySpecies
        // - animalsNeedingVetInput with format name(species)

        // TODO Step 3:
        // Add necessary fields to ShelterReportData
        // Use stream pipelines for:
        // - vaccinated vs unvaccinated counts per species
        // - oldest animal per species (excluding unknown ages)

        return new ShelterReportData(importResult);
    }
}
