package org.example;

import java.util.*;
import java.util.stream.Collectors;

import org.example.model.User;

public class CollectionTasks {

    // Метод для создания тестовых данных
    public static List<User> createTestUsers() {
        List<User> users = new ArrayList<>();
        users.add(new User(1L, "Анна", 25, "anna@mail.com"));
        users.add(new User(2L, "Иван", 30, "ivan@mail.com"));
        users.add(new User(3L, "Мария", 22, "maria@mail.com"));
        users.add(new User(4L, "Петр", 35, "petr@mail.com"));
        users.add(new User(5L, "Ольга", 28, "olga@mail.com"));
        users.add(new User(6L, "Сергей", 27, "sergey@mail.com"));
        users.add(new User(7L, "Елена", 29, "elena@mail.com"));
        users.add(new User(8L, "Алексей", 31, "alex@mail.com"));
        users.add(new User(9L, "Дмитрий", 26, "dmitry@mail.com"));
        users.add(new User(10L, "Светлана", 33, "svetlana@mail.com"));
        return users;
    }

    public static Map<String, Integer> getUsersOver27Age(List<User> users) {
        return users.stream()
                .filter(user -> user.getAge() > 27)
                .collect(Collectors.toMap(
                        User::getName,
                        User::getAge)
                );
    }

    public static User getYoungest(List<User> users) {
        return users.stream()
                .min(Comparator.comparing(User::getAge))
                .get();
    }

    public static User getOldest(List<User> users) {
        return users.stream()
                .max(Comparator.comparing(User::getAge))
                .get();
    }

    public static User findFirstUserByEmail(List<User> users, String email) {
        return users.stream()
                .filter(user -> user.getEmail().equals(email))
                .findFirst()
                .get();
    }

    public static Map<Character, Integer> getUsersByFirstCharacterOfName(List<User> users) {
        return users.stream()
                .collect(Collectors.groupingBy(
                        user -> user.getName().charAt(0),
                        Collectors.collectingAndThen(Collectors.counting(), Long::intValue)));
    }

    public static boolean checkUserByName(List<User> users, String name) {
        return users.stream()
                .anyMatch(user -> user.getName().equals(name));
    }

    public static Set<Integer> getUniqueUserAges(List<User> users) {
        return users.stream()
                .map(User::getAge)
                .collect(Collectors.toSet());
    }

    public static Integer getSumOfUserAges(List<User> users) {
        return users.stream()
                .mapToInt(User::getAge)
                .sum();
    }
}