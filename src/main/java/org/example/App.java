package org.example;

import java.util.List;
import org.example.collection.ListExample;
import org.example.collection.MapExample;
import org.example.collection.SetExample;
import org.example.model.User;

public class App {

    public static void main(String[] args) {
        ListExample listExample = new ListExample();
        listExample.showExample();

        SetExample setExample = new SetExample();
        setExample.showExample();

        MapExample mapExample = new MapExample();
        mapExample.showExample();

        // Создание тестовых данных для решения задач
        List<User> testUsers = CollectionTasks.createTestUsers();
        System.out.println("Тестовые данные: " + testUsers);

        // === Задача 1 ===
        System.out.println("\n=== Задача 1 ===");
        System.out.println("Пользователи старше 27 в Map: " + CollectionTasks.getUsersOver27Age(testUsers));

        // === Задача 2 ===
        System.out.println("\n=== Задача 2 ===");
        System.out.println("Самый молодой пользователь: " + CollectionTasks.getYoungest(testUsers));
        System.out.println("Самый взрослый пользователь: " + CollectionTasks.getOldest(testUsers));

        // === Задача 3 ===
        System.out.println("\n=== Задача 3 ===");
        System.out.println("Результат поиска с email 'sergey@mail.com': " +
                CollectionTasks.findFirstUserByEmail(testUsers, "sergey@mail.com"));


        // === Задача 4 ===
        System.out.println("\n=== Задача 4 ===");
        System.out.println("Количество пользователей сгруппированных по первому символу имени: " +
                CollectionTasks.getUsersByFirstCharacterOfName(testUsers));

        // === Задача 5 ===
        System.out.println("\n=== Задача 5 ===");
        System.out.println("Проверка существующего пользователя с именем 'Сергей': " +
                CollectionTasks.checkUserByName(testUsers, "Сергей"));
        System.out.println("Проверка несуществующего пользователя с именем 'Абоба': " +
                CollectionTasks.checkUserByName(testUsers, "Абоба"));

        // === Задача 6 ===
        System.out.println("\n=== Задача 6 ===");
        System.out.println("Уникальные возраста пользователей: " + CollectionTasks.getUniqueUserAges(testUsers));

        // === Задача 7 ===
        System.out.println("\n=== Задача 7 ===");
        System.out.println("Сумма возрастов пользователей: " +
                CollectionTasks.getSumOfUserAges(testUsers));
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
}
