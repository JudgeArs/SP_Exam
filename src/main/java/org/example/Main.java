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
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");

        for (int i = 1; i <= 5; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            System.out.println("i = " + i);
        }
    }
}
