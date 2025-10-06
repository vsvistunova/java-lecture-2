package org.example;

import java.util.*;

import org.example.collection.ListExample;
import org.example.collection.MapExample;
import org.example.collection.SetExample;

import java.util.List;
import org.example.model.User;

public class App {

  public static void main(String[] args) {
    // Создание тестовых данных для решения задач
    List<User> testUsers = CollectionTasks.createTestUsers();
    System.out.println("Тестовые данные: " + testUsers);
      System.out.println("\n=== ПОЛЬЗОВАТЕЛИ СТАРШЕ 27 ЛЕТ ===");
      Map<String, Integer> olderUsers = OldestPeople(testUsers);
      System.out.println("Результат: " + olderUsers);

      User oldest = Oldest(testUsers);
      System.out.println("Самый старший: " + oldest.getName() + " (" + oldest.getAge() + " лет)");

      User youngest = Younger(testUsers);
      System.out.println("Самый младший: " + youngest.getName() + " (" + youngest.getAge() + " лет)");

      Map<Long, String> Emailss = Emails(testUsers);
      System.out.println("Результат: " + Emailss);

      Map<Character, Integer> letterCount = FirChar(testUsers);
      System.out.println("Количество пользователей по первой букве:");


      for (Map.Entry<Character, Integer> entry : letterCount.entrySet()) {
          System.out.println(entry.getKey() + ": " + entry.getValue() + " пользователь(ей)");
      }
      boolean hasAnna = SameName(testUsers, "Анна");
      System.out.println("Есть пользователь с именем Анна: " + hasAnna);

      Set<Integer> UniqueAges = Ages(testUsers);
      System.out.println("Уникальные возраста: " + UniqueAges);
      System.out.println("Сумма всех возрастов = " + SummAges(testUsers));
    /*

      ==== Задачи ===

      Каждую задачу решить в отдельном методе. Использовать testUsers.

      1. Найти всех пользователей старше 27 лет. Вернуть Map, где ключ -
      имя пользователя, значение - возраст этого пользователя.

      2. Написать 2 метода: для поиска самого старшего и самого младшего пользователя.

      3. Написать метод, который принимает 2 параметра: список пользователей
      и какой-то email (String). Найти первого пользователя с этим email и вернуть
      его.

      4. Вернуть Map<Character, Integer>, в котором ключ - буква, значение -
      количество пользователей, у которых имя начинается на эту букву. Например,
      А - 2 ("Анна" и "Алексей").

      5. Написать метод, который принимает список пользователей и какое-то имя и
      проверяет, есть ли пользователь с таким именем в списке. Вернуть true или
      false. Не использовать contains().

      6. Вернуть Set<Integer> с возрастами всех пользователей без повторений.

      7. Найти сумму возрастов всех пользователей.

     */
  }
    public static Map<String, Integer> OldestPeople(List<User> users) {
        Map<String, Integer> result = new HashMap<>();
        for (User user : users) {
            if (user.getAge() > 27) {
                result.put(user.getName(), user.getAge());
            }
        }
        return result;
    }
    public static Map<Long, String> Emails(List<User> users) {
        Map<Long, String> result = new HashMap<>();
        for (User user : users) {
            if (user.getEmail() != null) {
                result.put(user.getId(), user.getEmail());
            }
        }
        return result;
    }
    public static Set<Integer> Ages(List<User> users) {
        Set<Integer> Unique = new HashSet<>();
        for (User user : users) {
            if (user.getEmail() != null) {
                Unique.add(user.getAge());
            }
        }
        return Unique;
    }
    public static int SummAges(List<User> users) {
       int AgesToSumm = 0;
        for (User user : users) {
            if (user.getEmail() != null) {
                AgesToSumm += user.getAge();
            }
        }
        return AgesToSumm;
    }
    public static boolean SameName(List<User> users, String name) {
        for (User user : users) {
            if (user.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }
    public static Map<Character, Integer> FirChar(List<User> users) {
        Map<Character, Integer> result = new HashMap<>();
        for (User user : users) {
            if (user.getEmail() != null && !user.getName().isEmpty()) {
                char firstLetter = user.getName().charAt(0);
                result.put(firstLetter, result.getOrDefault(firstLetter, 0) + 1);
            }
        }
        return result;
    }

    public static User Younger(List<User> users) {
        User youngest = users.get(0);
        for (User user : users) {
            if (user.getAge() < youngest.getAge()) {
                youngest = user;
            }
        }
        return youngest;
    }
    public static User Oldest(List<User> users) {
        User oldest = users.get(0);
        for (User user : users) {
            if (user.getAge() > oldest.getAge()) {
                oldest = user;
            }
        }
        return oldest;
    }
}
