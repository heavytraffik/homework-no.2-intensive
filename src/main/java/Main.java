// src/main/java/Main.java
import dao.UserDAO;
import entity.User;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final UserDAO userDAO = new UserDAO();

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        boolean exit = false;

        while (!exit) {
            printMenu();

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Некорректный ввод");
                continue;
            }

            switch (choice) {
                case 1:
                    createUser(scanner);
                    break;
                case 2:
                    listUsers();
                    break;
                case 3:
                    readUser(scanner);
                    break;
                case 4:
                    updateUser(scanner);
                    break;
                case 5:
                    deleteUser(scanner);
                    break;
                case 0:
                    exit = true;
                    break;
                default:
                    System.out.println("Некорректный выбор");
            }

        }

        scanner.close();

        // закрываем фабрику при завершении программы
        util.HibernateUtil.getSessionFactory().close();

        System.out.println("Программа завершена");
    }

    private static void deleteUser(Scanner scanner) {
    }

    private static void updateUser(Scanner scanner) {
    }

    private static void readUser(Scanner scanner) {
    }

    private static void listUsers() {
    }

    private static void printMenu() {
        System.out.println("\nВыберите операцию:");
        System.out.println("1 - Создать пользователя");
        System.out.println("2 - Просмотреть всех пользователей");
        System.out.println("3 - Просмотреть пользователя по ID");
        System.out.println("4 - Обновить пользователя");
        System.out.println("5 - Удалить пользователя");
        System.out.println("0 - Выйти");
        System.out.print("Ваш выбор: ");
    }

    private static void createUser(Scanner scanner) {
        try {
            System.out.print("Введите имя: ");
            String name = scanner.nextLine();

            System.out.print("Введите email: ");
            String email = scanner.nextLine();

            System.out.print("Введите возраст: ");
            int age = Integer.parseInt(scanner.nextLine());

            User user = new User(name, email, age);
            userDAO.save(user);
            System.out.println("Пользователь сохранен: " + user);
        } catch (Exception e) {
            System.err.println("Ошибка при создании пользователя: " + e.getMessage());
        }
    }
}
