package org.example.three.papersOOP;

import java.util.*;
import java.util.stream.Collectors;

public class InspectorOOP {
    private PersonFactory personFactory = new PersonFactory();

    private Set<String> allowedNations = new HashSet<>();//ок громадянство
    private Set<String> bannedNations = new HashSet<>(); //nou громадянство

    private Set<String> requiredForForeigners = new HashSet<>(); // Для іноземців
    private Set<String> requiredForCitizens = new HashSet<>();// Для громадян Arstotzka
    private Set<String> requiredForWorkers = new HashSet<>();// Для робітників
    private Set<String> requiredForAllEntrantsVaccines = new HashSet<>();// обов'язкова вакцинація

    private Map<String, Set<String>> requiredVaccinationsMap = new HashMap<>();// обов щеплення громадян різних стран
    private Set<String> vaccinesNotRequiredForEntrants = new HashSet<>();// ЦІ щеплення НЕПОТРІБНІ ДЛЯ УСІХ

    private String wantedCriminal = null;

    public void receiveBulletin(String bulletin) {
        BulletinParser bulletinParser = new BulletinParser();
        bulletinParser.parseBulletin(bulletin);
        wantedCriminal = null;
        String[] bulletinLines = bulletin.split("\n");
        for (String bulletinFild : bulletinLines) {
            if (bulletinFild.startsWith("Allow citizens of ")) { //якщо + громадянство
                String value = bulletinFild.substring("Allow citizens of ".length());
                if (value.contains(", ")) {
                    String[] nations = value.split(", ");
                    for (String string : nations) {
                        allowedNations.add(string.trim());
                        bannedNations.remove(string.trim());
                    }
                } else {
                    allowedNations.add(value.trim());
                    bannedNations.remove(value.trim());
                }
            } else if (bulletinFild.startsWith("Deny citizens of ")) {  //якщо - громадянство
                String value = bulletinFild.substring("Deny citizens of ".length());
                if (value.contains(", ")) {
                    String[] nations = value.split(", ");
                    for (String string : nations) {
                        bannedNations.add(string.trim());
                    }
                } else {
                    bannedNations.add(value.trim());
                }
            } else if (bulletinFild.startsWith("Foreigners require ")) {  //Іноземцям потрібен дозвіл на в'їзд
                String document = bulletinFild.substring("Foreigners require ".length());
                requiredForForeigners.add(document.trim());
            } else if (bulletinFild.startsWith("Citizens of Arstotzka require ")) {  //Громадянам Арстоцька потрібне посвідчення особи
                String document = bulletinFild.substring("Citizens of Arstotzka require ".length());
                requiredForCitizens.add(document.trim());
            } else if (bulletinFild.startsWith("Workers require ")) { //Працівникам потрібен робоча перепустка
                String document = bulletinFild.substring("Workers require ".length());
                requiredForWorkers.add(document.trim());
            } else if (bulletinFild.startsWith("Entrants no longer require ") &&
                    (bulletinFild.endsWith("vaccination") || bulletinFild.endsWith("vaccinations"))) {
                String vaccine = bulletinFild.substring("Entrants no longer require ".length()).trim();
                vaccine = vaccine.replaceAll("(?i) vaccinations?$", "");
                if (vaccine.contains(", ")) {
                    for (String v : vaccine.split(", ")) {
                        requiredForAllEntrantsVaccines.remove(v.trim());
                    }
                } else {
                    requiredForAllEntrantsVaccines.remove(vaccine.trim());
                }
            } else if (bulletinFild.startsWith("Entrants require ") &&
                    (bulletinFild.endsWith("vaccination") || bulletinFild.endsWith("vaccinations"))) {
                String vaccine = bulletinFild.substring("Entrants require ".length()).trim();
                vaccine = vaccine.replaceAll("(?i) vaccinations?$", "");
                if (vaccine.contains(", ")) {
                    for (String v : vaccine.split(", ")) {
                        requiredForAllEntrantsVaccines.add(v.trim());
                    }
                } else {
                    requiredForAllEntrantsVaccines.add(vaccine.trim());
                }
            } else if (bulletinFild.startsWith("Citizens of ") &&
                    (bulletinFild.endsWith("vaccination") || bulletinFild.endsWith("vaccinations"))) {//вакц стран
                boolean remove = bulletinFild.contains("no longer require");
                int indCountryStart = "Citizens of ".length();
                int indCountryEnd = bulletinFild.indexOf(remove ? " no longer require" : " require");
                String countriesPart = bulletinFild.substring(indCountryStart, indCountryEnd).trim();
                int indV = bulletinFild.indexOf("require ");
                String vaccinePart = bulletinFild.substring(indV + "require ".length())
                        .replace(" vaccination", "")
                        .replace(" vaccinations", "")
                        .trim();
                Set<String> vaccines = Arrays.stream(vaccinePart.split(","))
                        .map(String::trim)
                        .collect(Collectors.toSet());
                String[] countries = countriesPart.split(",\\s*");
                for (String c : countries) {
                    if (remove) {
                        if (requiredVaccinationsMap.containsKey(c)) {
                            requiredVaccinationsMap.get(c).removeAll(vaccines);
                        }
                    } else {
                        requiredVaccinationsMap.putIfAbsent(c, new HashSet<>());
                        requiredVaccinationsMap.get(c).addAll(vaccines);
                    }
                }
            } else if (bulletinFild.startsWith("Foreigners no longer require ") &&
                    (bulletinFild.endsWith("vaccination") || bulletinFild.endsWith("vaccinations"))) {//непотрібні вакціни
                String vaccine = bulletinFild.substring("Foreigners no longer require ".length())
                        .replace(" vaccination", "")
                        .replace(" vaccinations", "");
                if (vaccine.contains(", ")) {
                    String[] stringsVaccinas = vaccine.split(", ");
                    for (String s : stringsVaccinas) {
                        vaccinesNotRequiredForEntrants.add(s.trim());
                        requiredForForeigners.remove(s.trim() + " vaccination");
                    }
                } else {
                    vaccinesNotRequiredForEntrants.add(vaccine.trim());
                    requiredForForeigners.remove(vaccine.trim() + " vaccination");
                }
            } else if (bulletinFild.startsWith("Wanted by the State: ")) {//злочинець
                wantedCriminal = bulletinFild.substring("Wanted by the State: ".length());
            }
        }
        System.out.println(allowedNations);//+ країни
        System.out.println(bannedNations);//-країни
        System.out.println(requiredForForeigners);  //для іноземців
        System.out.println(requiredForCitizens);//для громадян
        System.out.println(requiredForWorkers);//Для робітників
        System.out.println(requiredForAllEntrantsVaccines);// обов'язкова вакцинація
        System.out.println(requiredVaccinationsMap);// обов щеплення громадян різних стран
        System.out.println(vaccinesNotRequiredForEntrants);//ЦІ щеплення НЕПОТРІБНІ ДЛЯ УСІХ
        System.out.println("розиск - " + wantedCriminal);// запрет особі
    }

    public String inspect(Map<String, String> personMap) {

        Person person = personFactory.fromMap(personMap);
        Wanted wanted = new Wanted(wantedCriminal);

        if (wantedCriminal != null && wanted.matchesName(person.getNames())) {   //перевірка на розшук
            return "Detainment: Entrant is a wanted criminal.";
        }
        if (person.hasNameMismatch()) {
            return "Detainment: name mismatch.";
        }
        if (person.hasIdMismatch()) {    //перевірка на валідність ід
            return "Detainment: ID number mismatch.";
        }
        if (!person.isHasPassportDocument()) {  //паспорта -
            return "Entry denied: missing required passport.";
        }
        String mismatch = person.complianceCheck();
        if (mismatch != null) {    //валідність доків
            return mismatch;
        }
        if (person.isExpired(person.getPassportExps())) {  //дата паспорта
            return "Entry denied: passport expired.";
        }
        String nation = person.getNationality().stream().findFirst().orElse(null);
        if (bannedNations.contains(nation)) {
            return "Entry denied: citizen of banned nation.";    //нація  бан
        }
        if (!allowedNations.isEmpty() && !allowedNations.contains(nation)) {   //нація явно дозволене
            return "Entry denied: citizen of banned nation.";
        }
        if ("Arstotzka".equals(nation)) {    // перевір  громадянства Артроц ід без бюлетеня
            if (!requiredForCitizens.isEmpty()) {
                if (requiredForCitizens.contains("ID card")) {
                    if (!person.isHasIdCardDocument()) {//перевірка id на наявність
                        return "Entry denied: missing required ID card.";
                    }
                    if (person.isExpired(person.getIdCardExps())) {  //дата id
                        return "Entry denied: ID card expired.";
                    }
                }
            }
            if (!requiredForAllEntrantsVaccines.isEmpty()) {
                if (!person.isHasCertificateOfVaccinationDocument()) {//перевірка сертифіката на наявність
                    return "Entry denied: missing required certificate of vaccination.";
                }
                if (person.isExpired(person.getCertificateOfVaccinationExps())) {  //дата сертифіката
                    return "Entry denied: certificate of vaccination expired.";
                }
                if (!person.hasAllVaccines(requiredForAllEntrantsVaccines)) {//є наявні вакціни у персона
                    return "Entry denied: missing required vaccination.";
                }
            }
            if (!requiredVaccinationsMap.isEmpty() && requiredVaccinationsMap.containsKey(nation)
                    && !requiredVaccinationsMap.get(nation).isEmpty()) {
                Set<String> vaccinasIsMap = requiredVaccinationsMap.get(nation);
                if (!person.isHasCertificateOfVaccinationDocument()) {//перевірка сертифіката на наявність
                    return "Entry denied: missing required certificate of vaccination.";
                }
                if (person.isExpired(person.getCertificateOfVaccinationExps())) {  //дата сертифіката
                    return "Entry denied: certificate of vaccination expired.";
                }
                if (!person.hasAllVaccines(vaccinasIsMap)) {//є наявні вакціни у персона
                    return "Entry denied: missing required vaccination.";
                }
            }
            return "Glory to Arstotzka.";

        } else if (!"Arstotzka".equals(nation)) {
            boolean conditionalReservation = false;
            if (person.isHasDiplomaticAuthorizationDocument()) {
                if (person.isExpired(person.getDiplomaticAuthorizationExps())) {
                    return "Entry denied: diplomatic authorization expired.";
                }
                Set<String> listAccess = person.getNormalizedDiplomaticAccess();
                if (!listAccess.contains("Arstotzka")) {
                    return "Entry denied: invalid diplomatic authorization.";
                }
                conditionalReservation = true;
            }
            if (person.isHasGrantOfAsylumDocument()) {
                if (person.isExpired(person.getGrantOfAsylumExps())) {
                    return "Entry denied: grant of asylum expired.";
                }
                conditionalReservation = true;
            }
            if (person.isHasWorkPassDocument()) {
                if (person.isExpired(person.getWorkPassExps())) {
                    return "Entry denied: work pass expired.";
                }
            }
            if (requiredForWorkers.contains("work pass") && person.isPurposeWork()) {
                if (!person.isHasWorkPassDocument()) {  // якщо "work_pass" ключа персона нема
                    return "Entry denied: missing required work pass.";
                }
                if (person.isExpired(person.getWorkPassExps())) {
                    return "Entry denied: work pass expired.";
                }
            }
            if (!requiredForForeigners.isEmpty()) {
                if (requiredForForeigners.contains("access permit")) {
                    // якщо permit поданий → перевіряємо expiry завжди
                    if (person.isHasAccessPermitDocument()) {
                        if (person.isExpired(person.getAccessPermitExps())) {
                            return "Entry denied: access permit expired.";
                        }
                    }
                    // якщо permit обовʼязковий і нема броні → missing
                    if (!conditionalReservation && !person.isHasAccessPermitDocument()) {
                        return "Entry denied: missing required access permit.";
                    }
                }
                Set<String> vaccinesAreNeeded = person.getVaccinesAreNeeded(requiredForForeigners);
                if (!vaccinesAreNeeded.isEmpty()) {
                    if (!person.isHasCertificateOfVaccinationDocument()) {
                        return "Entry denied: missing required certificate of vaccination.";
                    }
                    if (person.isExpired(person.getCertificateOfVaccinationExps())) {
                        return "Entry denied: certificate of vaccination expired.";
                    }
                    boolean allVaccinesPresent = vaccinesAreNeeded.stream()
                            .allMatch(vaccina -> person.getVaccines().stream()
                                    .anyMatch(v -> v.equalsIgnoreCase(vaccina)));
                    if (!allVaccinesPresent) {
                        return "Entry denied: missing required vaccination.";
                    }
                }
            }
            if (!requiredVaccinationsMap.isEmpty() && requiredVaccinationsMap.containsKey(nation)
                    && !requiredVaccinationsMap.get(nation).isEmpty()) {
                Set<String> vaccinasIsMap = requiredVaccinationsMap.get(nation);
                if (!person.isHasCertificateOfVaccinationDocument()) {//перевірка сертифіката на наявність
                    return "Entry denied: missing required certificate of vaccination.";
                }
                if (person.isExpired(person.getCertificateOfVaccinationExps())) {
                    return "Entry denied: certificate of vaccination expired.";
                }
                if (!person.hasAllVaccines(vaccinasIsMap)) {//є наявні вакціни у персона
                    return "Entry denied: missing required vaccination.";
                }
            }
            if (!requiredForAllEntrantsVaccines.isEmpty()) {
                if (!person.isHasCertificateOfVaccinationDocument()) {//перевірка сертифіката на наявність
                    return "Entry denied: missing required certificate of vaccination.";
                }
                if (person.isExpired(person.getCertificateOfVaccinationExps())) {
                    return "Entry denied: certificate of vaccination expired.";
                }
                if (!person.hasAllVaccines(requiredForAllEntrantsVaccines)) {//є наявні вакціни у персона
                    return "Entry denied: missing required vaccination.";
                }
            }
            return "Cause no trouble.";
        }
        return null;
    }

}