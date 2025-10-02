package org.example.collection;

import java.util.HashSet;
import java.util.Set;
import org.example.model.User;

public class SetExample extends CollectionExample {

  @Override
  public void showExample() {
    System.out.println("\n======== Примеры использования Set ========\n");

    // Set - это коллекция, которая НЕ хранит дубликаты элементов.
    // HashSet - самая популярная реализация Set,
    // которая использует хэш-таблицу для хранения элементов.
    // Мы пишем слева Set, а справа HashSet, потому что:
    // Set - это родитель, HashSet - наследник. Это позволяет легко поменять реализацию
    Set<User> users = new HashSet<>();

    // ========== ДОБАВЛЕНИЕ ЭЛЕМЕНТОВ В SET ==========
    System.out.println("=== ДОБАВЛЕНИЕ ЭЛЕМЕНТОВ ===");

    // Создаем пользователей
    User userAnna = new User(1L, "Анна", 25, "anna@mail.com");
    User userIvan = new User(2L, "Иван", 30, "ivan@mail.com");
    User userMaria = new User(3L, "Мария", 22, "maria@mail.com");
    User userPetr = new User(4L, "Петр", 35, "petr@mail.com");
    User userOlga = new User(5L, "Ольга", 28, "olga@mail.com");

    // Добавление элементов по одному
    users.add(userAnna);
    users.add(userIvan);
    users.add(userMaria);
    users.add(userPetr);
    users.add(userOlga);

    System.out.println("После добавления пользователей: " + users);
    System.out.println("Размер: " + users.size());
    System.out.println();

    // Попытка добавить дубликат - НЕ добавится!
    // add() возвращает true, если добавление успешное, false - если ничего не добавилось
    boolean duplicateAdded = users.add(new User(1L, "Анна", 25, "anna@mail.com"));
    System.out.println("Дубликат Анны добавлен? " + duplicateAdded);
    System.out.println("Размер после попытки добавить дубликат: " + users.size());

    // Создаем второй Set
    Set<User> additionalUsers = new HashSet<>();
    additionalUsers.add(new User(6L, "Сергей", 27, "sergey@mail.com"));
    additionalUsers.add(new User(7L, "Елена", 29, "elena@mail.com"));
    additionalUsers.add(new User(8L, "Алексей", 31, "alex@mail.com"));

    // Добавление всех элементов из другого Set
    users.addAll(additionalUsers);
    System.out.println("\nПосле добавления всех из другого Set: " + users);

    // ========== ПРОВЕРКА СОДЕРЖИМОГО SET ==========
    System.out.println("\n=== ПРОВЕРКА СОДЕРЖИМОГО ===");

    // Проверка наличия элемента
    boolean containsAnna = users.contains(userAnna);
    System.out.println("Содержит элемент Анна? " + containsAnna);

    // Проверка наличия несуществующего элемента
    User unknownUser = new User(99L, "Неизвестный", 99, "unknown@mail.com");
    boolean containsUnknown = users.contains(unknownUser);
    System.out.println("Содержит пользователя \"Неизвестный\"? " + containsUnknown);

    // Проверка пустоты Set
    boolean isEmpty = users.isEmpty();
    System.out.println("Set пустой? " + isEmpty);

    // ========== УДАЛЕНИЕ ЭЛЕМЕНТОВ ИЗ SET ==========
    System.out.println("\n=== УДАЛЕНИЕ ЭЛЕМЕНТОВ ===");

    // Удаление - true если удалось удалить, false если не удалось
    boolean removed = users.remove(userAnna);
    System.out.println("Пользователь Анна удален? " + removed);
    System.out.println("Размер после удаления Анны: " + users.size());

    // Попытка удалить несуществующий элемент
    boolean removedUnknown = users.remove(unknownUser);
    System.out.println("Неизвестный пользователь удален? " + removedUnknown);
    System.out.println();

    // Удаление всех элементов из другого Set
    Set<User> usersToRemove = new HashSet<>();
    usersToRemove.add(userIvan);
    usersToRemove.add(userMaria);

    boolean removedAll = users.removeAll(usersToRemove);
    System.out.println("Элементы из другого Set удалены? " + removedAll);
    System.out.println("После удаления Ивана и Марии: " + users);

    // ========== ПЕРЕБОР ЭЛЕМЕНТОВ SET ==========
    System.out.println("\n=== ПЕРЕБОР ЭЛЕМЕНТОВ ===");

    // Улучшенный цикл for (for-each) - ОСНОВНОЙ СПОСОБ ПЕРЕБОРА, так как в Set нет индексов
    System.out.println("For-each (основной способ перебора Set):");
    for (User user : users) {
      System.out.println(user.getName() + " - " + user.getAge() + " лет - " + user.getEmail());
    }

    // ========== ОПЕРАЦИИ С ДВУМЯ SET ==========
    System.out.println("\n=== ОПЕРАЦИИ С ДВУМЯ SET ===");

    // Создаем два Set для демонстрации операций
    Set<User> set1 = new HashSet<>();
    set1.add(new User(1L, "Анна", 25, "anna@mail.com"));
    set1.add(new User(2L, "Иван", 30, "ivan@mail.com"));
    set1.add(new User(3L, "Мария", 22, "maria@mail.com"));

    Set<User> set2 = new HashSet<>();
    set2.add(new User(2L, "Иван", 30, "ivan@mail.com"));
    set2.add(new User(3L, "Мария", 22, "maria@mail.com"));
    set2.add(new User(4L, "Петр", 35, "petr@mail.com"));

    System.out.println("Set 1: " + set1);
    System.out.println("Set 2: " + set2);
    System.out.println();

    // ОБЪЕДИНЕНИЕ (Union) - добавляет все элементы из другого Set
    Set<User> union = new HashSet<>(set1);
    union.addAll(set2);
    System.out.println("Объединение set1 и set2: " + union);

    // ПЕРЕСЕЧЕНИЕ (Intersection) - оставляет только общие элементы
    Set<User> intersection = new HashSet<>(set1);
    intersection.retainAll(set2);
    System.out.println("Пересечение set1 и set2: " + intersection);

    // РАЗНОСТЬ (Difference) - удаляет элементы, которые есть в другом Set
    Set<User> difference = new HashSet<>(set1);
    difference.removeAll(set2);
    System.out.println("Разность set1 - set2: " + difference);

    // ========== ОЧИСТКА SET ==========
    System.out.println("\n=== ОЧИСТКА SET ===");

    // Удаление всех элементов
    users.clear();
    System.out.println("Размер после очистки: " + users.size());
    System.out.println("Set пустой? " + users.isEmpty());
  }
}