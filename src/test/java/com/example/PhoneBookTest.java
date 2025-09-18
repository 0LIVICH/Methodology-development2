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
}
