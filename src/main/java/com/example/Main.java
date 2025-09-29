package com.example;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class Main {
    public static void main(String[] args) {
        Person originalPerson = new Person("Іван", "Петренко", 30);
        System.out.println("Оригінальний об'єкт: " + originalPerson);

        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        String json = gson.toJson(originalPerson);
        System.out.println("\nJSON представлення:");
        System.out.println(json);

        Person deserializedPerson = gson.fromJson(json, Person.class);
        System.out.println("\nДесеріалізований об'єкт: " + deserializedPerson);

        boolean areEqual = originalPerson.equals(deserializedPerson);
        System.out.println("\nРезультат порівняння equals: " + areEqual);
        System.out.println("Хеш-коди оригінального: " + originalPerson.hashCode());
        System.out.println("Хеш-коди десеріалізованого: " + deserializedPerson.hashCode());

        if (areEqual) {
            System.out.println("\n✅ Тест пройшов успішно! Об'єкти ідентичні.");
        } else {
            System.out.println("\n❌ Тест не пройшов! Об'єкти різні.");
        }

        System.out.println("\n--- Додаткові перевірки ---");
        Person differentPerson = new Person("Петро", "Іваненко", 25);
        System.out.println("Порівняння з іншим об'єктом: " + originalPerson.equals(differentPerson));
    }
}