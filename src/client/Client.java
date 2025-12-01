package client;

import controller.BookController;
import controller.ReaderController;


import java.util.Scanner;

public class Client {

    private static BookController bookController;
    private static ReaderController readerController;
    private static Scanner scanner;

    public static void main(String[] args) {

        try {
            // Создаём объекты контроллеров для взаимодействия с приложением
            bookController = new BookController();
            readerController = new ReaderController();
            scanner = new Scanner(System.in);
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

        while (true) {
            System.out.println("Выберите желаемую операцию:");
            System.out.println("1 - операции с книгами");
            System.out.println("2 - операции с читателями");
            System.out.println("0 - выход");

            String input = scanner.nextLine();

            switch (input) {
                case "1":
                    productOperations();
                    break;
                case "2":
                    customerOperations();
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Некорректный ввод!");
                    break;
            }
        }
    }

    public static void productOperations() {
        while (true) {
            try {
                System.out.println("Выберите желаемую операцию с книгами:");
                System.out.println("1 - сохранить книгу");
                System.out.println("2 - получить все книги");
                System.out.println("3 - получить книгу по идентификатору");
                System.out.println("4 - изменить книгу");
                System.out.println("5 - удалить книгу по идентификатору");
                System.out.println("6 - удалить книгу по названию");
                System.out.println("7 - восстановить книгу по идентификатору");
                System.out.println("8 - получить количество книг");
                System.out.println("9 - получить суммарную стоимость всех книг");
                System.out.println("10 - получить среднюю стоимость книги");
                System.out.println("0 - выход");

                String input = scanner.nextLine();

                switch (input) {
                    case "1":
                        System.out.println("Введите название книги");
                        String title = scanner.nextLine();
                        System.out.println("Введите цену книги");
                        double price = Double.parseDouble(scanner.nextLine());
                        System.out.println(bookController.save(title, price));
                        break;
                    case "2":
                        bookController.getAll().forEach(System.out::println);
                        break;
                    case "3":
                        System.out.println("Введите идентификатор книги");
                        Long id = Long.parseLong(scanner.nextLine());
                        System.out.println(bookController.getById(id));
                        break;
                    case "4":
                        System.out.println("Введите идентификатор книги");
                        id = Long.parseLong(scanner.nextLine());
                        System.out.println("Введите новую цену книги");
                        price = Double.parseDouble(scanner.nextLine());
                        bookController.update(id, price);
                        break;
                    case "5":
                        System.out.println("Введите идентификатор кгиги");
                        id = Long.parseLong(scanner.nextLine());
                        bookController.deleteById(id);
                        break;
                    case "6":
                        System.out.println("Введите название книги");
                        title = scanner.nextLine();
                        bookController.deleteByTitle(title);
                        break;
                    case "7":
                        System.out.println("Введите идентификатор книги");
                        id = Long.parseLong(scanner.nextLine());
                        bookController.restoreById(id);
                        break;
                    case "8":
                        System.out.println("Количество книг - " + bookController.getBooksNumber());
                        break;
                    case "9":
                        System.out.println("Суммарная стоимость книг - " +
                                bookController.getBooksTotalCost());
                        break;
                    case "10":
                        System.out.println("Средняя стоимость книг - " +
                                bookController.getBooksAveragePrice());
                        break;
                    case "0":
                        return;
                    default:
                        System.out.println("Некорректный ввод!");
                        break;
                }
            } catch (Exception e) {
                System.err.println(e.getMessage());
            }
        }
    }

    public static void customerOperations() {
        while (true) {
            try {
                System.out.println("Выберите желаемую операцию с читателями:");
                System.out.println("1 - сохранить читателя");
                System.out.println("2 - получить всех читателей");
                System.out.println("3 - получить читателя по идентификатору");
                System.out.println("4 - изменить читателя");
                System.out.println("5 - удалить читателя по идентификатору");
                System.out.println("6 - удалить читателя по имени");
                System.out.println("7 - восстановить читателя по идентификатору");
                System.out.println("8 - получить количество читателей");
                System.out.println("9 - получить стоимость книг читателя");
                System.out.println("10 - получить среднюю стоимость книги");
                System.out.println("11 - добавить книгу в список");
                System.out.println("12 - удалить книгу из списка читателя");
                System.out.println("13 - очистить список читателя");
                System.out.println("0 - выход");

                String input = scanner.nextLine();

                switch (input) {
                    case "1":
                        System.out.println("Введите имя читателя");
                        String name = scanner.nextLine();
                        System.out.println(readerController.save(name));
                        break;
                    case "2":
                        readerController.getAll().forEach(System.out::println);
                        break;
                    case "3":
                        System.out.println("Введите идентификатор");
                        Long id = Long.parseLong(scanner.nextLine());
                        System.out.println(readerController.getById(id));
                        break;
                    case "4":
                        System.out.println("Введите идентификатор");
                        id = Long.parseLong(scanner.nextLine());
                        System.out.println("Введите новое имя читателя");
                        name = scanner.nextLine();
                        readerController.update(id, name);
                        break;
                    case "5":
                        System.out.println("Введите идентификатор");
                        id = Long.parseLong(scanner.nextLine());
                        readerController.deleteById(id);
                        break;
                    case "6":
                        System.out.println("Введите имя читателя");
                        name = scanner.nextLine();
                        readerController.deleteByName(name);
                        break;
                    case "7":
                        System.out.println("Введите идентификатор");
                        id = Long.parseLong(scanner.nextLine());
                        readerController.restoreById(id);
                        break;
                    case "8":
                        System.out.println("Количество читателей - " + readerController.getCustomersNumber());
                        break;
                    case "9":
                        System.out.println("Введите идентификатор");
                        id = Long.parseLong(scanner.nextLine());
                        System.out.println("Стоимость списка книг читателя - " +
                                readerController.getReadersCartTotalCost(id));
                        break;
                    case "10":
                        System.out.println("Введите идентификатор");
                        id = Long.parseLong(scanner.nextLine());
                        System.out.println("Средняя цена книги в списке читателя - " +
                                readerController.getReadersCartAveragePrice(id));
                        break;
                    case "11":
                        System.out.println("Введите идентификатор читателя");
                        Long customerId = Long.parseLong(scanner.nextLine());
                        System.out.println("Введите идентификатор читателя");
                        Long productId = Long.parseLong(scanner.nextLine());
                        readerController.addBookToReadersCart(customerId, productId);
                        break;
                    case "12":
                        System.out.println("Введите идентификатор читателя");
                        customerId = Long.parseLong(scanner.nextLine());
                        System.out.println("Введите идентификатор книги");
                        productId = Long.parseLong(scanner.nextLine());
                        readerController.removeBookFromReadersCart(customerId, productId);
                        break;
                    case "13":
                        System.out.println("Введите идентификатор читателя");
                        id = Long.parseLong(scanner.nextLine());
                        readerController.clearReadersCart(id);
                        break;
                    case "0":
                        return;
                    default:
                        System.out.println("Некорректный ввод!");
                        break;
                }
            } catch (Exception e) {
                System.err.println(e.getMessage());
            }
        }
    }
}
