package org.example.collection;

import java.util.HashMap;
import java.util.Map;
import org.example.model.User;

public class MapExample extends CollectionExample {

  @Override
  public void showExample() {
    System.out.println("\n======== Примеры использования Map ========\n");

    // Map (словарь) - это коллекция, которая хранит данные в виде пар "ключ-значение".
    // HashMap - самая популярная реализация Map, которая использует хэш-таблицу.
    // Мы пишем слева Map, а справа HashMap, потому что:
    // Map - это родитель, HashMap - наследник. Это позволяет легко поменять реализацию
    Map<Long, User> usersMap = new HashMap<>();

    // ========== ДОБАВЛЕНИЕ ЭЛЕМЕНТОВ В MAP ==========
    System.out.println("=== ДОБАВЛЕНИЕ ЭЛЕМЕНТОВ ===");

    // Создаем пользователей
    User userAnna = new User(1L, "Анна", 25, "anna@mail.com");
    User userIvan = new User(2L, "Иван", 30, "ivan@mail.com");
    User userMaria = new User(3L, "Мария", 22, "maria@mail.com");
    User userPetr = new User(4L, "Петр", 35, "petr@mail.com");
    User userOlga = new User(5L, "Ольга", 28, "olga@mail.com");

    // Добавление элементов - put(ключ, значение)
    // В качестве ключа используем ID пользователя, в качестве значения - самого пользователя
    usersMap.put(userAnna.getId(), userAnna);
    usersMap.put(userIvan.getId(), userIvan);
    usersMap.put(userMaria.getId(), userMaria);
    usersMap.put(userPetr.getId(), userPetr);
    usersMap.put(userOlga.getId(), userOlga);

    System.out.println("После добавления пользователей: " + usersMap);
    System.out.println("Размер Map: " + usersMap.size());
    System.out.println();

    // Попытка добавить элемент с существующим ключом - ЗАМЕНИТ старое значение!
    User annaUpdated = new User(1L, "Анна Иванова", 26, "anna_new@mail.com");
    User previousValue = usersMap.put(annaUpdated.getId(), annaUpdated);
    System.out.println("Предыдущее значение для ключа 1: " + previousValue);
    System.out.println("Текущее значение для ключа 1: " + usersMap.get(1L));
    System.out.println();

    // Добавление только если ключ отсутствует - putIfAbsent()
    User newUser = new User(6L, "Сергей", 27, "sergey@mail.com");
    User absentResult = usersMap.putIfAbsent(6L, newUser);
    System.out.println("Результат putIfAbsent для нового ключа 6: " + absentResult);

    User duplicateResult = usersMap.putIfAbsent(1L,
        new User(1L, "Дубликат", 0, "duplicate@mail.com"));
    System.out.println("Результат putIfAbsent для существующего ключа 1: " + duplicateResult);
    System.out.println("Значение для ключа 1 осталось прежним: " + usersMap.get(1L));
    System.out.println();

    // Добавление всех элементов из другой Map
    Map<Long, User> additionalUsers = new HashMap<>();
    additionalUsers.put(7L, new User(7L, "Елена", 29, "elena@mail.com"));
    additionalUsers.put(8L, new User(8L, "Алексей", 31, "alex@mail.com"));

    usersMap.putAll(additionalUsers);
    System.out.println("После добавления всех из другой Map: " + usersMap);

    // ========== ПОЛУЧЕНИЕ ЭЛЕМЕНТОВ ИЗ MAP ==========
    System.out.println("\n=== ПОЛУЧЕНИЕ ЭЛЕМЕНТОВ ===");

    // Получение значения по ключу
    User userById = usersMap.get(2L);
    System.out.println("Пользователь с ID 2: " + userById);

    // Получение значения по несуществующему ключу
    User unknownUser = usersMap.get(999L);
    System.out.println("Пользователь с ID 999: " + unknownUser);

    // Получение значения из Map, либо, если его нет, значения по умолчанию
    User defaultUser = usersMap.getOrDefault(999L,
        new User(0L, "Неизвестный", 0, "unknown@mail.com"));
    System.out.println("Пользователь с ID 999 (или по умолчанию): " + defaultUser);

    // ========== ПРОВЕРКА СОДЕРЖИМОГО MAP ==========
    System.out.println("\n=== ПРОВЕРКА СОДЕРЖИМОГО ===");

    // Проверка наличия ключа
    boolean containsKey = usersMap.containsKey(3L);
    System.out.println("Содержит ключ 3? " + containsKey);

    // Проверка наличия значения
    boolean containsValue = usersMap.containsValue(userMaria);
    System.out.println("Содержит пользователя Мария? " + containsValue);

    // Проверка пустоты Map
    boolean isEmpty = usersMap.isEmpty();
    System.out.println("Map пустая? " + isEmpty);

    // ========== УДАЛЕНИЕ ЭЛЕМЕНТОВ ИЗ MAP ==========
    System.out.println("\n=== УДАЛЕНИЕ ЭЛЕМЕНТОВ ===");

    // Удаление по ключу
    User removedUser = usersMap.remove(4L);
    System.out.println("Удаленный пользователь с ID 4: " + removedUser);
    System.out.println("Размер после удаления: " + usersMap.size());

    // Попытка удалить несуществующий ключ
    User removedUnknown = usersMap.remove(999L);
    System.out.println("Результат удаления несуществующего ключа 999: " + removedUnknown);

    // ========== ПЕРЕБОР ЭЛЕМЕНТОВ MAP ==========
    System.out.println("\n=== ПЕРЕБОР ЭЛЕМЕНТОВ ===");

    // Перебор всех ключей
    System.out.println("Все ключи (ID пользователей):");
    for (Long key : usersMap.keySet()) {
      System.out.println("Ключ: " + key);
    }

    // Перебор всех значений
    System.out.println("\nВсе значения (пользователи):");
    for (User user : usersMap.values()) {
      System.out.println(user.getName() + " - " + user.getAge() + " лет");
    }

    // Перебор всех пар "ключ-значение" - ОСНОВНОЙ СПОСОБ ПЕРЕБОРА
    System.out.println("\nВсе пары ключ-значение (основной способ перебора Map):");
    for (Map.Entry<Long, User> entry : usersMap.entrySet()) {
      System.out.println("ID: " + entry.getKey() + " -> " + entry.getValue().getName());
    }

    // ========== ОБНОВЛЕНИЕ ЭЛЕМЕНТОВ В MAP ==========
    System.out.println("\n=== ОБНОВЛЕНИЕ ЭЛЕМЕНТОВ ===");

    // Замена значения по ключу
    User ivanUpdated = new User(2L, "Иван Петров", 31, "ivan_new@mail.com");
    usersMap.replace(2L, ivanUpdated);
    System.out.println("После замены пользователя с ID 2: " + usersMap.get(2L));

    // ========== ОЧИСТКА MAP ==========
    System.out.println("\n=== ОЧИСТКА MAP ===");

    // Удаление всех элементов
    usersMap.clear();
    System.out.println("Размер после очистки: " + usersMap.size());
    System.out.println("Map пустая? " + usersMap.isEmpty());
  }
}