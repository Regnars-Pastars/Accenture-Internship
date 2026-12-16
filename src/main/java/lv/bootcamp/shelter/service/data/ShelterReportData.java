package lv.bootcamp.shelter.service.data;

public record ShelterReportData(ImportResult importResult, java.util.Set<String> uniqueSpecies,
                                java.util.Map<String,java.util.List<lv.bootcamp.shelter.model.Animal>> animalsBySpecies,
                                java.util.List<lv.bootcamp.shelter.model.Animal> animalsNeedingVetInput,
                                java.util.TreeMap<String, String> vaccinatedPerSpecie,
                                java.util.Map<String,lv.bootcamp.shelter.model.Animal> oldestAnimalPerSpecie) {

}
