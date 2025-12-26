//Разработать класс для хранение данных о животном в питомнике для бездомных животных (ShelterAnimal)
//Используя созданный класс, смоделировать работу приложения для хранения данных о животном в питомнике для бездомных животных.

package org.example;


import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


class ShelterAnimal {
    private int id;
    private String name;
    private String type; // вид: собака, кошка и т.д.
    private int age;
    private String arrivalDate;
    private String healthStatus;
    private boolean vaccinated;

    public ShelterAnimal(int id, String name, String type, int age,
                         String arrivalDate, String healthStatus, boolean vaccinated) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.age = age;
        this.arrivalDate = arrivalDate;
        this.healthStatus = healthStatus;
        this.vaccinated = vaccinated;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getType() { return type; }
    public int getAge() { return age; }
    public String getArrivalDate() { return arrivalDate; }
    public String getHealthStatus() { return healthStatus; }
    public boolean isVaccinated() { return vaccinated; }

    public void setName(String name) { this.name = name; }
    public void setType(String type) { this.type = type; }
    public void setAge(int age) { this.age = age; }
    public void setArrivalDate(String arrivalDate) { this.arrivalDate = arrivalDate; }
    public void setHealthStatus(String healthStatus) { this.healthStatus = healthStatus; }
    public void setVaccinated(boolean vaccinated) { this.vaccinated = vaccinated; }

    // Метод для вывода информации
    public void displayInfo() {
        System.out.println("ID: " + id);
        System.out.println("Кличка: " + name);
        System.out.println("Вид: " + type);
        System.out.println("Возраст (лет): " + age);
        System.out.println("Дата поступления: " + arrivalDate);
        System.out.println("Состояние здоровья: " + healthStatus);
        System.out.println("Привит: " + (vaccinated ? "Да" : "Нет"));
        System.out.println("-------------------");
    }
}


public class Main {
    private static ArrayList<ShelterAnimal> animals = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    private static int nextId = 1;

    public static void main(String[] args) {
        System.out.println("=== Система учета животных в приюте ===");

        // Добавим несколько тестовых животных
        animals.add(new ShelterAnimal(nextId++, "Барсик", "Кошка", 2, "2024-01-15", "Здоров", true));
        animals.add(new ShelterAnimal(nextId++, "Шарик", "Собака", 4, "2023-11-20", "Лечится", false));

        boolean running = true;

        while (running) {
            displayMenu();
            int choice = getIntInput("Выберите действие: ");

            switch (choice) {
                case 1:
                    addAnimal();
                    break;
                case 2:
                    viewAllAnimals();
                    break;
                case 3:
                    editAnimal();
                    break;
                case 4:
                    deleteAnimal();
                    break;
                case 5:
                    searchAnimal();
                    break;
                case 6:
                    viewStatistics();
                    break;
                case 0:
                    running = false;
                    System.out.println("Выход из программы...");
                    break;
                default:
                    System.out.println("Неверный выбор. Попробуйте снова.");
            }
        }
        scanner.close();
    }

    // Меню программы
    private static void displayMenu() {
        System.out.println("\n========== МЕНЮ ==========");
        System.out.println("1. Добавить новое животное");
        System.out.println("2. Просмотреть всех животных");
        System.out.println("3. Редактировать животное");
        System.out.println("4. Удалить животное");
        System.out.println("5. Найти животное");
        System.out.println("6. Статистика приюта");
        System.out.println("0. Выход");
        System.out.println("==========================");
    }
    private static void addAnimal() {
        System.out.println("\n--- Добавление нового животного ---");

        System.out.print("Кличка: ");
        String name = scanner.nextLine();

        System.out.print("Вид (собака/кошка/др.): ");
        String type = scanner.nextLine();

        System.out.print("Возраст (лет): ");
        int age = getIntInput("");

        System.out.print("Дата поступления (ГГГГ-ММ-ДД): ");
        String date = scanner.nextLine();

        System.out.print("Состояние здоровья: ");
        String health = scanner.nextLine();

        System.out.print("Привит? (да/нет): ");
        boolean vaccinated = scanner.nextLine().equalsIgnoreCase("да");

        ShelterAnimal newAnimal = new ShelterAnimal(nextId++, name, type, age, date, health, vaccinated);
        animals.add(newAnimal);

        System.out.println("Животное успешно добавлено! ID: " + (nextId-1));
    }

    // 2. Просмотр всех животных
    private static void viewAllAnimals() {
        System.out.println("\n--- Список всех животных ---");

        if (animals.isEmpty()) {
            System.out.println("В приюте нет животных.");
            return;
        }

        for (ShelterAnimal animal : animals) {
            animal.displayInfo();
        }
        System.out.println("Всего животных: " + animals.size());
    }

    // 3. Редактирование животного
    private static void editAnimal() {
        if (animals.isEmpty()) {
            System.out.println("В приюте нет животных для редактирования.");
            return;
        }

        int id = getIntInput("Введите ID животного для редактирования: ");
        ShelterAnimal animal = findAnimalById(id);

        if (animal == null) {
            System.out.println("Животное с ID " + id + " не найдено.");
            return;
        }

        System.out.println("\nТекущая информация о животном:");
        animal.displayInfo();

        System.out.println("Что вы хотите изменить?");
        System.out.println("1. Кличка");
        System.out.println("2. Вид");
        System.out.println("3. Возраст");
        System.out.println("4. Дата поступления");
        System.out.println("5. Состояние здоровья");
        System.out.println("6. Статус прививки");
        System.out.println("0. Отмена");

        int choice = getIntInput("Выберите поле: ");

        switch (choice) {
            case 1:
                System.out.print("Новая кличка: ");
                animal.setName(scanner.nextLine());
                break;
            case 2:
                System.out.print("Новый вид: ");
                animal.setType(scanner.nextLine());
                break;
            case 3:
                System.out.print("Новый возраст: ");
                animal.setAge(getIntInput(""));
                break;
            case 4:
                System.out.print("Новая дата поступления: ");
                animal.setArrivalDate(scanner.nextLine());
                break;
            case 5:
                System.out.print("Новое состояние здоровья: ");
                animal.setHealthStatus(scanner.nextLine());
                break;
            case 6:
                System.out.print("Привит? (да/нет): ");
                animal.setVaccinated(scanner.nextLine().equalsIgnoreCase("да"));
                break;
            case 0:
                System.out.println("Редактирование отменено.");
                return;
            default:
                System.out.println("Неверный выбор.");
                return;
        }

        System.out.println("Информация успешно обновлена!");
    }

    // 4. Удаление животного
    private static void deleteAnimal() {
        if (animals.isEmpty()) {
            System.out.println("В приюте нет животных для удаления.");
            return;
        }

        int id = getIntInput("Введите ID животного для удаления: ");

        for (int i = 0; i < animals.size(); i++) {
            if (animals.get(i).getId() == id) {
                animals.remove(i);
                System.out.println("Животное с ID " + id + " удалено.");
                return;
            }
        }

        System.out.println("Животное с ID " + id + " не найдено.");
    }

    // 5. Поиск животного
    private static void searchAnimal() {
        System.out.println("\n--- Поиск животного ---");
        System.out.println("1. Поиск по кличке");
        System.out.println("2. Поиск по виду");
        System.out.println("3. Поиск по ID");

        int choice = getIntInput("Выберите тип поиска: ");
        scanner.nextLine(); // очистка буфера

        boolean found = false;

        switch (choice) {
            case 1:
                System.out.print("Введите кличку: ");
                String name = scanner.nextLine();
                System.out.println("\nРезультаты поиска:");
                for (ShelterAnimal animal : animals) {
                    if (animal.getName().toLowerCase().contains(name.toLowerCase())) {
                        animal.displayInfo();
                        found = true;
                    }
                }
                break;

            case 2:
                System.out.print("Введите вид: ");
                String type = scanner.nextLine();
                System.out.println("\nРезультаты поиска:");
                for (ShelterAnimal animal : animals) {
                    if (animal.getType().equalsIgnoreCase(type)) {
                        animal.displayInfo();
                        found = true;
                    }
                }
                break;

            case 3:
                int id = getIntInput("Введите ID: ");
                ShelterAnimal animal = findAnimalById(id);
                if (animal != null) {
                    animal.displayInfo();
                    found = true;
                }
                break;

            default:
                System.out.println("Неверный выбор.");
                return;
        }

        if (!found) {
            System.out.println("Животные не найдены.");
        }
    }

    // 6. Просмотр статистики
    private static void viewStatistics() {
        System.out.println("\n--- Статистика приюта ---");

        if (animals.isEmpty()) {
            System.out.println("В приюте нет животных.");
            return;
        }

        System.out.println("Всего животных: " + animals.size());

        // Подсчет по видам
        int dogs = 0, cats = 0, others = 0;
        int vaccinated = 0;

        for (ShelterAnimal animal : animals) {
            if (animal.getType().equalsIgnoreCase("собака")) dogs++;
            else if (animal.getType().equalsIgnoreCase("кошка")) cats++;
            else others++;

            if (animal.isVaccinated()) vaccinated++;
        }

        System.out.println("\nРаспределение по видам:");
        System.out.println("- Собаки: " + dogs);
        System.out.println("- Кошки: " + cats);
        System.out.println("- Другие: " + others);

        System.out.println("\nПривитых животных: " + vaccinated + " (" +
                (animals.size() > 0 ? (vaccinated * 100 / animals.size()) : 0) + "%)");
    }

    // Вспомогательные методы
    private static ShelterAnimal findAnimalById(int id) {
        for (ShelterAnimal animal : animals) {
            if (animal.getId() == id) {
                return animal;
            }
        }
        return null;
    }

    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Пожалуйста, введите число: ");
            scanner.next();
        }
        int result = scanner.nextInt();
        scanner.nextLine(); // очистка буфера
        return result;
    }
}