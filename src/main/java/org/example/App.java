package org.example;

import java.util.*;
import java.util.stream.Collectors;
//import org.example.collection.ListExample;
//import org.example.collection.MapExample;
//import org.example.collection.SetExample;
import org.example.model.User;

import static org.example.CollectionTasks.createTestUsers;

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
        List<User> testUsers = createTestUsers();
        outPrinting(testUsers);

    }
    public static void outPrinting(List<User> testUsers){
        while (true){
            System.out.println("Введите 0 чтобы получить Тестовые данные");
            System.out.println("Введите 1 чтобы получить пользователей старше 27");
            System.out.println("Введите 2 чтобы получить самого младшего и старшего");
            System.out.println("Введите 3 чтобы найти пользователя по email");
            System.out.println("Введите 4 чтобы получить пользователей c определенной буквой в имени");
            System.out.println("Введите 5 чтобы найти существует ли пользователь с конкретным именем");
            System.out.println("Введите 6 чтобы вернуть Set<Integer> с возрастами всех пользователей без повторений");
            System.out.println("Введите 7 чтобы найти сумму возрастов всех пользователей");
            System.out.println("Введите ' ' чтобы выйти из программы");
            Scanner scanner = new Scanner(System.in);
            String enter = scanner.nextLine();
            switch (enter) {
                case "0":
                    System.out.println("Тестовые данные: " + testUsers);
                    break;
                case "1":
                    Map<String, Integer> usersOver = findUsersOver(testUsers);
                    System.out.println("Пользователи старше 27 лет: " + usersOver);
                    break;
                case "2":
                    User youngest = findYoungestUser(testUsers);
                    System.out.println("Самый младший пользователь: " + youngest);
                    User oldest = findOldestUser(testUsers);
                    System.out.println("Самый старший пользователь: " + oldest);
                    break;
                case "3":
                    System.out.println("Введите email пользователя: ");
                    String email = scanner.nextLine();
                    User byEmail = findUserByEmail(testUsers, email);
                    System.out.println("Пользователь с email: " + byEmail);
                    break;
                case "4":
                    System.out.println("Введите букву: ");
                    String input = scanner.nextLine();
                    if (!input.isEmpty()) {
                        char alphabet = input.charAt(0);
                        Map<Character, Integer> firstUsersAlphabet = findFirstUsersAlphabet(testUsers, alphabet);
                        System.out.println("Количество пользователей, у которых имя начинается на букву " + alphabet + ": " + firstUsersAlphabet);
                    } else {
                        System.out.println("Пустой ввод.");
                    }
                    break;
                case "5":
                    System.out.println("Введите имя пользователя: ");
                    String nameUser = scanner.nextLine();
                    boolean findUser = findUser(testUsers, nameUser);
                    if (findUser) {
                        System.out.println("Пользователь найден с данным именем: " + nameUser);
                    } else {
                        System.out.println("Пользователь не найден с данным именем: " + nameUser);
                    }
                    break;
                case "6":
                    Set<Integer> ageUser = returnAgeUsers(testUsers);
                    System.out.println(ageUser);
                    break;
                case "7":
                    int sumAgeAllUser = findSumAgeUsers(testUsers);
                    System.out.println(sumAgeAllUser);
                    break;
                case " ":
                    System.out.println("Выход из программы.");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Неверный ввод. Попробуйте снова.");
                    break;
            }
        }
    }


    public static Map<String, Integer> findUsersOver(List<User> users) {
        return users.stream()
                .filter(user -> user.getAge() > 27)
                .collect(Collectors.toMap(User::getName, User::getAge));
    }
    public static User findYoungestUser(List<User> users){
        return users.stream()
                .min(Comparator.comparingInt(User::getAge))
                .orElse(null);
    }
    public static User findOldestUser(List<User> users){
        return users.stream()
                .max(Comparator.comparingInt(User::getAge))
                .orElse(null);
    }
    public static User findUserByEmail(List<User> users, String email){
        return users.stream()
                .filter(user ->user.getEmail() != null && user.getEmail().equals(email))
                .findFirst()
                .orElse(null);
    }
    public static Map<Character, Integer> findFirstUsersAlphabet(List<User> users, char alphabet) {
        long count = users.stream()
                .filter(user -> user.getName().charAt(0) == alphabet)
                .count();

        return count > 0 ? Map.of(alphabet, (int) count) : Map.of();
    }
    public static boolean findUser(List<User> users, String userName){
        return users.stream()
                .anyMatch(user -> user.getName().equals(userName));
    }
    public static Set<Integer> returnAgeUsers(List<User> users){
        return users.stream()
                .map(User::getAge)
                .collect(Collectors.toSet());
    }
    public static int findSumAgeUsers(List<User> users){
        return users.stream()
                .mapToInt(user -> user.getAge() != null ? user.getAge() : 0 )
                .sum();

    }
}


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