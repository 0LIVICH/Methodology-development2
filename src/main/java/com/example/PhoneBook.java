package com.example;

public class PhoneBook {
    private final java.util.Map<String, String> nameToNumber = new java.util.HashMap<>();
    private final java.util.Map<String, String> numberToName = new java.util.HashMap<>();
    private final java.util.SortedSet<String> names = new java.util.TreeSet<>();

    public int add(String name, String phoneNumber) {
        if (!nameToNumber.containsKey(name)) {
            nameToNumber.put(name, phoneNumber);
            numberToName.put(phoneNumber, name);
            names.add(name);
        }
        return nameToNumber.size();
    }

    public String findByNumber(String phoneNumber) {
        return numberToName.get(phoneNumber);
    }

    public String findByName(String name) {
        return nameToNumber.get(name);
    }

    public String printAllNames() {
        return String.join("\n", names);
    }
}
