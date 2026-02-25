package org.example.three.papersOOP;

import java.util.Locale;
import java.util.Map;

public class PersonFactory {

    public Person fromMap(Map<String, String> mapPerson) {
        Person person = new Person();
        for (Map.Entry<String, String> entry : mapPerson.entrySet()) {
            String nameDocument = entry.getKey();
            String contentsDocument = entry.getValue();
            parseDocument(nameDocument, contentsDocument, person);
        }
        return person;
    }

    private void parseDocument(String nameDocument, String contentsDocument, Person person) {
        if (contentsDocument == null || contentsDocument.isBlank()) {
            return; // документ є ключем, але фактично порожній → ігноруємо
        }
        switch (nameDocument.toLowerCase()) {
            case "passport" -> person.setHasPassportDocument(true);
            case "id_card" -> person.setHasIdCardDocument(true);
            case "work_pass" -> person.setHasWorkPassDocument(true);
            case "access_permit" -> person.setHasAccessPermitDocument(true);
            case "grant_of_asylum" -> person.setHasGrantOfAsylumDocument(true);
            case "certificate_of_vaccination" -> person.setHasCertificateOfVaccinationDocument(true);
            case "diplomatic_authorization" -> person.setHasDiplomaticAuthorizationDocument(true);
        }
        for (String documentContent : contentsDocument.split("\n")) {
            if (documentContent.startsWith("NAME: ")) {
                person.addName(documentContent.substring("NAME: ".length()).trim());
            } else if (documentContent.startsWith("ID")) {
                person.addIdNumber(documentContent.substring("ID#: ".length()).trim());
            } else if (documentContent.startsWith("DOB: ")) {
                person.addDob(documentContent.substring("DOB: ".length()).trim());
            } else if (documentContent.startsWith("NATION: ")) {
                person.addNationality(documentContent.substring("NATION: ".length()).trim());
            } else if (documentContent.startsWith("PURPOSE: ")) {
                String purpose = documentContent.substring("PURPOSE: ".length()).trim();
                if ("WORK".equals(purpose)) {
                    person.setPurposeWork(true);
                } else if ("DIPLOMAT".equals(purpose)) {
                    person.setPurposeDiplomat(true);
                } else if ("ASYLUM".equals(purpose)) {
                    person.setPurposeAsylum(true);
                }
            } else if (documentContent.startsWith("EXP: ")) {
                if ("passport".equals(nameDocument)) {
                    person.addPassportExp(documentContent.substring("EXP: ".length()).trim());
                }
                if ("ID_card".equals(nameDocument) || "id_card".equals(nameDocument)) {
                    person.addIdCardExp(documentContent.substring("EXP: ".length()).trim());
                }
                if ("access_permit".equals(nameDocument)) {
                    person.addAccessPermitExp(documentContent.substring("EXP: ".length()).trim());
                }
                if ("work_pass".equals(nameDocument)) {
                    person.addWorkPassExp(documentContent.substring("EXP: ".length()).trim());
                }
                if ("grant_of_asylum".equals(nameDocument)) {
                    person.addGrantOfAsylumExp(documentContent.substring("EXP: ".length()).trim());
                }
                if ("certificate_of_vaccination".equals(nameDocument)) {
                    person.addCertificateOfVaccinationExp(documentContent.substring("EXP: ".length()).trim());
                }
                if ("diplomatic_authorization".equals(nameDocument)) {
                    person.addDiplomaticAuthorizationExp(documentContent.substring("EXP: ".length()).trim());
                }
            } else if (documentContent.startsWith("VACCINES: ")) {
                String lineVaccines = documentContent.substring("VACCINES: ".length()).trim();
                for (String vaccines : lineVaccines.split(", ")) {
                    person.addVaccine(vaccines);
                }
            }else if (documentContent.startsWith("ACCESS: ")) {
                person.addDiplomaticAccess(documentContent.substring("ACCESS: ".length()).trim());
            }
        }
    }
}
