package org.example.three.papersOOP;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

public class Wanted {
    public Set<String> names = new HashSet<>();

    public Wanted(String name) {
        if (name != null) addNames(name);
    }

    public void addNames(String name) {
        if (name != null) names.add(name);
    }

    public Set<String> getNames() {
        return names;
    }

    public boolean matchesName(Set<String> personNames) {
        System.out.println(personNames);
        Set<String> normalizedPerson = normalize(personNames);
        Set<String> normalizedWanted = normalize(names);
        return normalizedPerson.containsAll(normalizedWanted);
    }

    private Set<String> normalize(Set<String> name) {
        return name.stream()
                .flatMap(a -> Arrays.stream(a.replace(",", "").split("\\s+")))
                .map(String::trim)
                .map(String::toUpperCase)
                .collect(Collectors.toSet());
    }

}
