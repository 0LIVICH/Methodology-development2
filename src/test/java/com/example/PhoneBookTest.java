package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PhoneBookTest {
    @Test
    public void testAddReturnsCount() {
        PhoneBook phoneBook = new PhoneBook();
        int count1 = phoneBook.add("John", "123");
        int count2 = phoneBook.add("Jane", "456");
        assertEquals(1, count1);
        assertEquals(2, count2);
    }

    @Test
    public void testFindByNumberReturnsName() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("John", "123");
        phoneBook.add("Jane", "456");
        assertEquals("John", phoneBook.findByNumber("123"));
        assertEquals("Jane", phoneBook.findByNumber("456"));
        assertNull(phoneBook.findByNumber("999"));
    }

    @Test
    public void testFindByNameReturnsNumber() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("John", "123");
        phoneBook.add("Jane", "456");
        assertEquals("123", phoneBook.findByName("John"));
        assertEquals("456", phoneBook.findByName("Jane"));
        assertNull(phoneBook.findByName("Alice"));
    }

    @Test
    public void testPrintAllNamesSortedWithoutExplicitSorting() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Mark", "789");
        phoneBook.add("Anna", "000");
        phoneBook.add("John", "123");
        String result = phoneBook.printAllNames();
        assertEquals("Anna\nJohn\nMark", result);
    }
}
