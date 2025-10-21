package org.example;

import org.example.model.User;
import org.example.util.CompletedTasks;

import java.util.List;

public class App {

  public static void main(String[] args) {
//    ListExample listExample = new ListExample();
//    listExample.showExample();
//
//    SetExample setExample = new SetExample();
//    setExample.showExample();
//
//    MapExample mapExample = new MapExample();
//    mapExample.showExample();

    // Создание тестовых данных для решения задач
    List<User> testUsers = CollectionTasks.createTestUsers();
    System.out.println("Тестовые данные: " + testUsers);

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

    System.out.println("Старше 27: " + CompletedTasks.findAllUsersOlderThan(testUsers, 27));
    System.out.println("Самый старший: " + CompletedTasks.findOldestUser(testUsers));
    System.out.println("Самый младший: " + CompletedTasks.findYoungestUser(testUsers));
    System.out.println("anna@mail.com: " + CompletedTasks.findUserByEmail(testUsers, "anna@mail.com"));
    System.out.println("Первая буква имени = количество пользователей: " + CompletedTasks.groupUsersByFirstLetter(testUsers));
    System.out.println("Пользователь с именем Анна существует: " + CompletedTasks.containsUserWithName(testUsers, "Анна"));
    System.out.println("Все возраста: " + CompletedTasks.getAllUsersAges(testUsers));
    System.out.println("Сумма возрастов: " + CompletedTasks.getSumOfUsersAges(testUsers));
  }

}
