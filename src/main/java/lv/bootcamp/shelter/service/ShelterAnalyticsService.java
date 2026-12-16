package lv.bootcamp.shelter.service;

import lv.bootcamp.shelter.model.Animal;
import lv.bootcamp.shelter.service.data.ImportResult;
import lv.bootcamp.shelter.service.data.ShelterReportData;

import java.util.*;
import java.util.stream.Collectors;
public class ShelterAnalyticsService {
    public List<ShelterReportData> buildReportData(ImportResult importResult) {

        List<ShelterReportData> result = new ArrayList<>();
        List<Animal> allAnimals = importResult.allAnimals();

        Set<String> uniqueSpecies = allAnimals.stream()
                .map(Animal::getSpecies)
                .sorted(Comparator.naturalOrder())
                .collect(Collectors.toCollection(TreeSet::new));

        Map<String, List<Animal>> animalsBySpecies = allAnimals.stream()
                .collect(Collectors.groupingBy(Animal::getSpecies, TreeMap::new, Collectors.toCollection(ArrayList::new)));

        List<Animal> animalsNeedingVetInput = allAnimals.stream()
                .filter(animal -> animal.getOptionalAge().isEmpty())
                .sorted(Comparator.comparing(Animal::getSpecies))
                .toList();

        TreeMap<String, String> vaccinatedPerSpecie = allAnimals.stream()
                .collect(Collectors.groupingBy(Animal::getSpecies, TreeMap::new, Collectors.collectingAndThen(Collectors.partitioningBy(Animal::isVaccinated, Collectors.counting()), counts -> counts.getOrDefault(true, 0L) + " |vaccinated|, " + counts.getOrDefault(false, 0L) + " |not-vaccinated|")));

        Map<String, Animal> oldestAnimalPerSpecie = allAnimals.stream()
                .filter(animal -> animal.getOptionalAge().isPresent())
                .collect(Collectors.groupingBy(Animal::getSpecies, TreeMap::new, Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparing(animal -> animal.getOptionalAge().orElseThrow())), Optional::orElseThrow)));
        result.add(new ShelterReportData(importResult, uniqueSpecies, animalsBySpecies, animalsNeedingVetInput, vaccinatedPerSpecie, oldestAnimalPerSpecie));
        return result;
    }
}
