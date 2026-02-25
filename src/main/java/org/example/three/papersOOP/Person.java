package org.example.three.papersOOP;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class Person {
    private boolean hasPassportDocument = false;
    private boolean hasIdCardDocument = false;
    private boolean hasWorkPassDocument = false;
    private boolean hasAccessPermitDocument = false;
    private boolean hasDiplomaticAuthorizationDocument = false;
    private boolean hasGrantOfAsylumDocument = false;
    private boolean hasCertificateOfVaccinationDocument = false;
    private Set<String> names = new HashSet<>();
    private Set<String> idNumbers = new HashSet<>();
    private Set<String> nationality = new HashSet<>();
    private Set<String> dob = new HashSet<>();
    private Set<String> passportExps = new HashSet<>();
    private Set<String> idCardExps = new HashSet<>();
    private Set<String> workPassExps = new HashSet<>();
    private Set<String> accessPermitExps = new HashSet<>();
    private Set<String> diplomaticAuthorizationExps = new HashSet<>();
    private Set<String> grantOfAsylumExps = new HashSet<>();
    private Set<String> certificateOfVaccinationExps = new HashSet<>();
    private Set<String> vaccines = new HashSet<>();
    private Set<String> diplomaticAccess = new HashSet<>();
    private boolean purposeIsWork = false;
    private boolean purposeIsDiplomat = false;
    private boolean purposeIsAsylum = false;

    public boolean isHasPassportDocument() {
        return hasPassportDocument;
    }

    public boolean isHasIdCardDocument() {
        return hasIdCardDocument;
    }

    public boolean isHasWorkPassDocument() {
        return hasWorkPassDocument;
    }

    public boolean isHasAccessPermitDocument() {
        return hasAccessPermitDocument;
    }

    public boolean isHasDiplomaticAuthorizationDocument() {
        return hasDiplomaticAuthorizationDocument;
    }

    public boolean isHasGrantOfAsylumDocument() {
        return hasGrantOfAsylumDocument;
    }

    public boolean isHasCertificateOfVaccinationDocument() {
        return hasCertificateOfVaccinationDocument;
    }

    public void setHasPassportDocument(boolean hasPassportDocument) {
        this.hasPassportDocument = hasPassportDocument;
    }

    public void setHasIdCardDocument(boolean hasIdCardDocument) {
        this.hasIdCardDocument = hasIdCardDocument;
    }

    public void setHasWorkPassDocument(boolean hasWorkPassDocument) {
        this.hasWorkPassDocument = hasWorkPassDocument;
    }

    public void setHasAccessPermitDocument(boolean hasAccessPermitDocument) {
        this.hasAccessPermitDocument = hasAccessPermitDocument;
    }

    public void setHasDiplomaticAuthorizationDocument(boolean hasDiplomaticAuthorizationDocument) {
        this.hasDiplomaticAuthorizationDocument = hasDiplomaticAuthorizationDocument;
    }

    public void setHasGrantOfAsylumDocument(boolean hasGrantOfAsylumDocument) {
        this.hasGrantOfAsylumDocument = hasGrantOfAsylumDocument;
    }

    public void setHasCertificateOfVaccinationDocument(boolean hasCertificateOfVaccinationDocument) {
        this.hasCertificateOfVaccinationDocument = hasCertificateOfVaccinationDocument;
    }

    // ===================== Методи додавання =====================
    public void addName(String name) {
        if (name != null) names.add(name);
    }

    public void addIdNumber(String id) {
        if (id != null) idNumbers.add(id);
    }

    public void addPassportExp(String exp) {
        if (exp != null) passportExps.add(exp);
    }

    public void addIdCardExp(String exp) {
        if (exp != null) idCardExps.add(exp);
    }

    public void addWorkPassExp(String exp) {
        if (exp != null) workPassExps.add(exp);
    }

    public void addAccessPermitExp(String exp) {
        if (exp != null) accessPermitExps.add(exp);
    }

    public void addDiplomaticAuthorizationExp(String exp) {
        if (exp != null) diplomaticAuthorizationExps.add(exp);
    }

    public void addGrantOfAsylumExp(String exp) {
        if (exp != null) grantOfAsylumExps.add(exp);
    }

    public void addCertificateOfVaccinationExp(String exp) {
        if (exp != null) certificateOfVaccinationExps.add(exp);
    }

    public void addVaccine(String vaccine) {
        if (vaccine != null) vaccines.add(vaccine);
    }

    public void addDiplomaticAccess(String nameCountry) {
        if (nameCountry != null) diplomaticAccess.add(nameCountry);
    }

    public void addDob(String date) {
        if (date != null) dob.add(date);
    }

    public void addNationality(String nation) {
        if (nation != null) nationality.add(nation);
    }

    // ===================== Геттери =====================
    public Set<String> getNames() {
        return names;
    }

    public Set<String> getDiplomaticAccess() {
        return diplomaticAccess;
    }

    public Set<String> getIdNumbers() {
        return idNumbers;
    }

    public Set<String> getNationality() {
        return nationality;
    }

    public Set<String> getDob() {
        return dob;
    }

    public Set<String> getPassportExps() {
        return passportExps;
    }

    public Set<String> getIdCardExps() {
        return idCardExps;
    }

    public Set<String> getWorkPassExps() {
        return workPassExps;
    }

    public Set<String> getAccessPermitExps() {
        return accessPermitExps;
    }

    public Set<String> getDiplomaticAuthorizationExps() {
        return diplomaticAuthorizationExps;
    }

    public Set<String> getGrantOfAsylumExps() {
        return grantOfAsylumExps;
    }

    public Set<String> getCertificateOfVaccinationExps() {
        return certificateOfVaccinationExps;
    }

    public Set<String> getVaccines() {
        return vaccines;
    }

    // ===================== Цілі прибуття =====================
    public boolean isPurposeWork() {
        return purposeIsWork;
    }

    public boolean isPurposeDiplomat() {
        return purposeIsDiplomat;
    }

    public boolean isPurposeAsylum() {
        return purposeIsAsylum;
    }

    public void setPurposeWork(boolean purposeIsWork) {
        this.purposeIsWork = purposeIsWork;
    }

    public void setPurposeDiplomat(boolean purposeIsDiplomat) {
        this.purposeIsDiplomat = purposeIsDiplomat;
    }

    public void setPurposeAsylum(boolean purposeIsAsylum) {
        this.purposeIsAsylum = purposeIsAsylum;
    }

    public boolean hasNameMismatch() {
        return names.stream()
                .map(this::normalize)
                .distinct()
                .count() > 1;
    }

    public String normalize(String name) {
        return Arrays.stream(name.toUpperCase(Locale.ROOT).trim().split("\\s+"))
                .sorted()
                .collect(Collectors.joining(" "));
    }

    public boolean hasIdMismatch() {
        return idNumbers.size() > 1;
    }

    public String complianceCheck() {

        if (names.size() > 1) {
            return "Detainment: name mismatch.";
        }
        if (idNumbers.size() > 1) {
            return "Detainment: ID number mismatch.";
        }
        if (nationality.size() > 1) {
            return "Detainment: nationality mismatch.";
        }
        if (dob.size() > 1) {
            return "Detainment: date of birth mismatch.";
        }
        return null; // всі документи співпадають
    }

    public boolean isExpired(Set<String> dateForInspection) {
        if (dateForInspection == null || dateForInspection.isEmpty()) {
            return false;   // НЕТ ДАТЫ = НЕ ПРОСРОЧЕН
        }
        String data = dateForInspection.iterator().next();
        String[] arrData = data.split("\\.");
        int yyyy = Integer.parseInt(arrData[0]);
        int mm = Integer.parseInt(arrData[1]);
        int dd = Integer.parseInt(arrData[2]);
        if (yyyy < 1982) return true;
        if (yyyy == 1982) {
            if (mm < 11) return true;
            if (mm == 11 && dd <= 22) return true;
        }
        return false;
    }

    public boolean hasAllVaccines(Set<String> required) {
        for (String req : required) {
            boolean has = vaccines.stream()
                    .anyMatch(v -> v.equalsIgnoreCase(req));
            if (!has) {
                return false;
            }
        }
        return true;
    }

    public boolean hasConditionalReservation() {
        return purposeIsWork || purposeIsDiplomat || purposeIsAsylum;
    }

    public Set<String> getVaccinesAreNeeded(Set<String> ballotRequirements) {
        return ballotRequirements.stream()
                .filter(a -> a.endsWith(" vaccination"))
                .map(a -> a.replace(" vaccination", "").trim().toLowerCase()) // робимо lowercase для порівняння
                .collect(Collectors.toSet());
    }

    public Set<String> getNormalizedDiplomaticAccess() {
      return   diplomaticAccess.stream()
                .flatMap(a -> Arrays.stream(a.split(", ")))
                .map(String::trim)
                .collect(Collectors.toSet());
    }

    @Override
    public String toString() {
        return "Person{" + "\n" +
                "  hasPassportDocument=" + hasPassportDocument + ",\n" +
                "  hasIdCardDocument=" + hasIdCardDocument + ",\n" +
                "  hasWorkPassDocument=" + hasWorkPassDocument + ",\n" +
                "  hasAccessPermitDocument=" + hasAccessPermitDocument + ",\n" +
                "  hasDiplomaticAuthorizationDocument=" + hasDiplomaticAuthorizationDocument + ",\n" +
                "  hasGrantOfAsylumDocument=" + hasGrantOfAsylumDocument + ",\n" +
                "  hasCertificateOfVaccinationDocument=" + hasCertificateOfVaccinationDocument + ",\n" +
                "  names=" + names + ",\n" +
                "  idNumbers=" + idNumbers + ",\n" +
                "  nationality=" + nationality + ",\n" +
                "  dob=" + dob + ",\n" +
                "  passportExps=" + passportExps + ",\n" +
                "  idCardExps=" + idCardExps + ",\n" +
                "  workPassExps=" + workPassExps + ",\n" +
                "  accessPermitExps=" + accessPermitExps + ",\n" +
                "  diplomaticAuthorizationExps=" + diplomaticAuthorizationExps + ",\n" +
                "  grantOfAsylumExps=" + grantOfAsylumExps + ",\n" +
                "  certificateOfVaccinationExps=" + certificateOfVaccinationExps + ",\n" +
                "  vaccines=" + vaccines + ",\n" +
                "  diplomaticAccess=" + diplomaticAccess + ",\n" +
                "  purposeIsWork=" + purposeIsWork + ",\n" +
                "  purposeIsDiplomat=" + purposeIsDiplomat + ",\n" +
                "  purposeIsAsylum=" + purposeIsAsylum + "\n" +
                '}';
    }
}

