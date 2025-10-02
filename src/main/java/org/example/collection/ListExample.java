package org.example.collection;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import org.example.model.User;

public class ListExample extends CollectionExample {

  @Override
  public void showExample() {
    System.out.println("\n======== Примеры использования List ========\n");
    // Почему мы пишем слева List, а справа ArrayList?
    // List - это родитель, ArrayList - наследник.
    // Мы используем родительский тип слева, чтобы можно было легко поменять
    // реализацию списка (например, на LinkedList) без изменения остального кода.
    List<User> users = new ArrayList<>();

    // ========== ДОБАВЛЕНИЕ ЭЛЕМЕНТОВ В СПИСОК ==========
    System.out.println("=== ДОБАВЛЕНИЕ ЭЛЕМЕНТОВ ===");

    // Добавление элементов в конец по одному
    User userAnna = new User(1L, "Анна", 25, "anna@mail.com");
    users.add(userAnna);
    users.add(new User(2L, "Иван", 30, "ivan@mail.com"));
    users.add(new User(3L, "Мария", 22, "maria@mail.com"));
    users.add(new User(4L, "Петр", 35, "petr@mail.com"));
    users.add(new User(5L, "Ольга", 28, "olga@mail.com"));

    // Добавление элемента по индексу
    // (индексы начинаются с 0, поэтому элемент с индексом 1 будет вторым)
    users.add(1, new User(6L, "Сергей", 27, "sergey@mail.com"));

    System.out.println("После добавления по одному: " + users);

    List<User> additionalUsers = new ArrayList<>();
    additionalUsers.add(new User(8L, "Елена", 29, "elena@mail.com"));
    additionalUsers.add(new User(9L, "Алексей", 31, "alex@mail.com"));

    // Добавление всех элементов из другого списка
    users.addAll(additionalUsers);
    System.out.println("\nПосле добавления всех из другого списка: " + users);

    // ========== ПОЛУЧЕНИЕ ЭЛЕМЕНТОВ ИЗ СПИСКА ==========
    System.out.println("\n=== ПОЛУЧЕНИЕ ЭЛЕМЕНТОВ ===");

    // Получение элемента по индексу
    User selectedUser = users.get(3);
    System.out.println("Пользователь с индексом 3: " + selectedUser);

    // Получение индекса элемента
    int index = users.indexOf(selectedUser);
    System.out.println("Индекс пользователя: " + index);

    // ========== ПРОВЕРКА СОДЕРЖИМОГО СПИСКА ==========
    System.out.println("\n=== ПРОВЕРКА СОДЕРЖИМОГО ===");

    // Проверка наличия элемента
    boolean containsAnna = users.contains(userAnna);
    System.out.println("Содержит элемент Анна? " + containsAnna);

    // Проверка пустоты списка
    boolean isEmpty = users.isEmpty();
    System.out.println("Список пустой? " + isEmpty);

    // Размер списка
    int size = users.size();
    System.out.println("Размер списка: " + size);

    // ========== ИЗМЕНЕНИЕ ЭЛЕМЕНТОВ ==========
    System.out.println("\n=== ИЗМЕНЕНИЕ ЭЛЕМЕНТОВ ===");

    // Замена элемента по индексу 2 на другой элемент
    System.out.println("До замены users.get(2) = " + users.get(2));
    users.set(2, new User(7L, "Дмитрий", 32, "dmitry@mail.com"));
    System.out.println("После замены users.get(2) = " + users.get(2));

    // ========== УДАЛЕНИЕ ЭЛЕМЕНТОВ ==========
    System.out.println("\n=== УДАЛЕНИЕ ЭЛЕМЕНТОВ ===");

    // Удаление по индексу
    User removedUser = users.remove(2);
    System.out.println("Удаленный пользователь: " + removedUser);

    // Удаление по объекту
    boolean removed = users.remove(userAnna);
    System.out.println("Пользователь Анна удален? " + removed);
    System.out.println("После удаления: " + users);

    // ========== ПЕРЕБОР ЭЛЕМЕНТОВ СПИСКА ==========
    System.out.println("\n=== ПЕРЕБОР ЭЛЕМЕНТОВ ===");

    // Обычный цикл for
    System.out.println("Обычный цикл for:");
    for (int i = 0; i < users.size(); i++) {
      System.out.println("Индекс " + i + ": " + users.get(i).getName());
    }

    // Улучшенный цикл for (for-each)
    System.out.println("\nFor-each:");
    for (User user : users) {
      System.out.println(user.getName() + " - " + user.getAge() + " лет");
    }

    // ========== СОРТИРОВКА ==========
    System.out.println("\n=== СОРТИРОВКА ===");

    // Сортировка по возрасту
    users.sort(Comparator.comparing(User::getAge));
    System.out.println("Отсортировано по возрасту: " + users);

    // Сортировка по имени
    users.sort(Comparator.comparing(User::getName));
    System.out.println("Отсортировано по имени: " + users);

    // ========== РАБОТА С ПОДСПИСКАМИ ==========
    System.out.println("\n=== РАБОТА С ПОДСПИСКАМИ ===");

    // Получение подсписка с индекса 1 включительно до индекса 3 не включительно
    List<User> subList = users.subList(1, 3);
    System.out.println("Подсписок [1; 3): " + subList);

    // ========== ОЧИСТКА СПИСКА ==========
    System.out.println("\n=== ОЧИСТКА СПИСКА ===");

    // Удаление всех элементов
    users.clear();
    System.out.println("Размер после очистки: " + users.size());
    System.out.println("Список пустой: " + users.isEmpty());
  }
}
