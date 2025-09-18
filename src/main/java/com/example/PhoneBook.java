package com.example;

public class PhoneBook {
    private final java.util.Map<String, String> nameToNumber = new java.util.HashMap<>();

    public int add(String name, String phoneNumber) {
        if (!nameToNumber.containsKey(name)) {
            nameToNumber.put(name, phoneNumber);
        }
        return nameToNumber.size();
    }

    public String findByNumber(String phoneNumber) {
        return null;
    }
}
