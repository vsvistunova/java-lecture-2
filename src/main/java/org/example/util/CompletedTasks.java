package org.example.util;

import lombok.experimental.UtilityClass;
import org.example.model.User;

import java.util.*;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toMap;

@UtilityClass
public class CompletedTasks {

    public static Map<String, Integer> findAllUsersOlderThan(List<User> users, int age) {
        return users.stream()
                .filter(user -> user.getAge() > age)
                .collect(toMap(User::getName, User::getAge));
    }

    public static Optional<User> findOldestUser(List<User> users) {
        return users.stream().max(Comparator.comparing(User::getAge));
    }

    public static Optional<User> findYoungestUser(List<User> users) {
        return users.stream().min(Comparator.comparing(User::getAge));
    }

    public static Optional<User> findUserByEmail(List<User> users, String email) {
        return users.stream()
                .filter(user -> user.getEmail().equals(email))
                .findFirst();
    }

    public static Map<Character, Integer> groupUsersByFirstLetter(List<User> users) {
        Map<Character, Integer> map = new HashMap<>();

        for (User user : users) {
            char firstLetterOfName = user.getName().charAt(0);

            if (!map.containsKey(firstLetterOfName)) {
                map.put(firstLetterOfName, 1);
                continue;
            }

            map.put(firstLetterOfName, map.get(firstLetterOfName) + 1);
        }

        return map;
    }

    public static boolean containsUserWithName(List<User> users, String name) {
        for (User user : users) {
            if (name.equals(user.getName())) {
                return true;
            }
        }

        return false;
    }

    public static Set<Integer> getAllUsersAges(List<User> users) {
        return users.stream()
                .map(User::getAge)
                .collect(Collectors.toSet());
    }

    public static int getSumOfUsersAges(List<User> users) {
        return users.stream()
                .mapToInt(User::getAge)
                .sum();
    }

}
