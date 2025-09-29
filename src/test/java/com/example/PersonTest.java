package com.example;

import com.google.gson.Gson;
import nl.jqno.equalsverifier.EqualsVerifier;
import nl.jqno.equalsverifier.Warning;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PersonTest {

    @Test
    void testEqualsAndHashCode() {
        // Основна перевірка EqualsVerifier для final класу
        EqualsVerifier.forClass(Person.class)
                .verify();
    }

    @Test
    void testEqualsAndHashCodeWithUsingGetClass() {
        // Явне вказівка використання getClass() замість instanceof
        EqualsVerifier.forClass(Person.class)
                .usingGetClass()
                .verify();
    }

    @Test
    void testEqualsAndHashCodeSimple() {
        // Спрощена версія для швидкої перевірки
        EqualsVerifier.simple().forClass(Person.class).verify();
    }

    @Test
    void testBasicEquals() {
        Person person1 = new Person("Іван", "Петренко", 30);
        Person person2 = new Person("Іван", "Петренко", 30);
        Person person3 = new Person("Петро", "Іваненко", 25);

        // Рефлексивність
        assertEquals(person1, person1);
        
        // Симетричність
        assertEquals(person1, person2);
        assertEquals(person2, person1);
        
        // Транзитивність
        Person person4 = new Person("Іван", "Петренко", 30);
        assertEquals(person1, person2);
        assertEquals(person2, person4);
        assertEquals(person1, person4);
        
        // Об'єкти різні
        assertNotEquals(person1, person3);
        assertNotEquals(person1, null);
        assertNotEquals(person1, new Object());
    }

    @Test
    void testHashCodeConsistency() {
        Person person = new Person("Іван", "Петренко", 30);
        int hashCode1 = person.hashCode();
        int hashCode2 = person.hashCode();
        
        assertEquals(hashCode1, hashCode2);
    }

    @Test
    void testHashCodeEquality() {
        Person person1 = new Person("Іван", "Петренко", 30);
        Person person2 = new Person("Іван", "Петренко", 30);
        
        assertEquals(person1.hashCode(), person2.hashCode());
    }

    @Test
    void testJsonSerializationDeserialization() {
        // Тестування повного циклу JSON серіалізації/десеріалізації
        Person original = new Person("Марія", "Іваненко", 28);
        Gson gson = new Gson();
        
        String json = gson.toJson(original);
        Person deserialized = gson.fromJson(json, Person.class);
        
        assertEquals(original, deserialized);
        assertEquals(original.hashCode(), deserialized.hashCode());
        
        // Додаткова перевірка JSON вмісту
        assertTrue(json.contains("Марія"));
        assertTrue(json.contains("Іваненко"));
        assertTrue(json.contains("28"));
    }

    @Test
    void testDifferentObjects() {
        Person person1 = new Person("Іван", "Петренко", 30);
        Person person2 = new Person("Іван", "Петренко", 31); // різний вік
        Person person3 = new Person("Іван", "Коваленко", 30); // різне прізвище
        Person person4 = new Person("Петро", "Петренко", 30); // різне ім'я
        Person person5 = new Person(null, "Петренко", 30); // null ім'я
        Person person6 = new Person("Іван", null, 30); // null прізвище
        
        assertNotEquals(person1, person2);
        assertNotEquals(person1, person3);
        assertNotEquals(person1, person4);
        
        // Перевірка з null значеннями
        if (person5.getFirstName() == null) {
            assertNotEquals(person1, person5);
        }
        if (person6.getLastName() == null) {
            assertNotEquals(person1, person6);
        }
    }

    @Test
    void testGetters() {
        Person person = new Person("Олена", "Сидоренко", 35);
        
        assertEquals("Олена", person.getFirstName());
        assertEquals("Сидоренко", person.getLastName());
        assertEquals(35, person.getAge());
    }

    @Test
    void testNullSafety() {
        Person person1 = new Person(null, null, 0);
        Person person2 = new Person(null, null, 0);
        
        // Перевірка що два об'єкти з null полями рівні
        assertEquals(person1, person2);
        assertEquals(person1.hashCode(), person2.hashCode());
    }

    @Test
    void testToString() {
        Person person = new Person("Тарас", "Шевченко", 40);
        String toString = person.toString();
        
        assertTrue(toString.contains("Тарас"));
        assertTrue(toString.contains("Шевченко"));
        assertTrue(toString.contains("40"));
    }
}