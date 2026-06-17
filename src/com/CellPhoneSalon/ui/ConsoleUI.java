package com.CellPhoneSalon.ui;

import com.CellPhoneSalon.model.User;
import com.CellPhoneSalon.model.Product;
import com.CellPhoneSalon.model.Order;
import com.CellPhoneSalon.service.*;
import java.util.*;

public class ConsoleUI {
    private AuthService authService = new AuthService();
    private CatalogService catalogService = new CatalogService();
    private OrderService orderService = new OrderService();
    private FinanceService financeService = new FinanceService();
    private User currentUser = null;
    private Scanner scanner = new Scanner(System.in);

    public void start() {
        while (true) {
            printMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (choice) {
                    case 1: login(); break;
                    case 2: register(); break;
                    case 3: showCatalog(); break;
                    case 4: if (currentUser != null) searchProducts();
                    else System.out.println("Войдите в аккаунт для поиска"); break;
                    case 5: if (currentUser != null) orderSimCard();
                    else System.out.println("Войдите в аккаунт"); break;
                    case 6: if (currentUser != null) showExpenses();
                    else System.out.println("Войдите в аккаунт"); break;
                    case 7: if (currentUser != null) { currentUser = null; System.out.println("Вы вышли"); }
                    else System.out.println("Вы не авторизованы"); break;
                    case 0: System.out.println("До свидания!"); return;
                    default: System.out.println("Неверный выбор");
                }
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private void printMenu() {
        System.out.println("\n=== САЛОН СОТОВОЙ СВЯЗИ ===");
        System.out.println("1. Вход");
        System.out.println("2. Регистрация");
        if (currentUser != null) {
            System.out.println("3. Каталог товаров");
            System.out.println("4. Поиск товаров");
            System.out.println("5. Заказать SIM-карту");
            System.out.println("6. Расходы за месяц");
            System.out.println("7. Выйти из аккаунта");
            System.out.println("   (Текущий пользователь: " + currentUser.getFullName() + ")");
        } else {
            System.out.println("3. Каталог товаров (только просмотр)");
        }
        System.out.println("0. Выход из приложения");
        System.out.print("Ваш выбор: ");
    }

    private void login() throws Exception {
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Пароль: ");
        String password = scanner.nextLine();
        currentUser = authService.login(email, password);
        System.out.println("Добро пожаловать, " + currentUser.getFullName() + "!");
    }

    private void register() throws Exception {
        System.out.print("ФИО: ");
        String name = scanner.nextLine();
        System.out.print("Телефон: ");
        String phone = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Пароль: ");
        String password = scanner.nextLine();
        User user = authService.register(name, phone, email, password);
        System.out.println("Регистрация успешна! Ваш ID: " + user.getId());
    }

    private void showCatalog() {
        System.out.println("\n--- КАТАЛОГ ТОВАРОВ ---");
        List<Product> products = catalogService.getAllProducts();
        for (Product p : products) {
            System.out.println(p.getId() + ". " + p.getName() +
                    " (" + p.getCategory() + ") - " + p.getPrice() + " руб.");
        }
    }

    private void searchProducts() {
        System.out.print("Введите слово для поиска: ");
        String query = scanner.nextLine();
        List<Product> products = catalogService.searchProducts(query);
        if (products.isEmpty()) {
            System.out.println("Ничего не найдено");
        } else {
            for (Product p : products) {
                System.out.println("  " + p.getName() + " - " + p.getPrice() + " руб.");
            }
        }
    }

    private void orderSimCard() throws Exception {
        System.out.println("\n--- ОФОРМЛЕНИЕ SIM-КАРТЫ ---");
        System.out.print("Паспортные данные (формат: 1234 567890): ");
        String passport = scanner.nextLine();
        System.out.print("Адрес доставки: ");
        String address = scanner.nextLine();
        System.out.print("Время доставки (например, 14:00-16:00): ");
        String deliveryTime = scanner.nextLine();
        System.out.print("ID тарифа (оставьте пустым для стандартного): ");
        String tariffInput = scanner.nextLine();
        Integer tariffId = tariffInput.isEmpty() ? null : Integer.parseInt(tariffInput);

        Order order = orderService.createSimOrder(
                currentUser.getId(), passport, address, deliveryTime, tariffId
        );
        System.out.println("\nЗаказ #" + order.getId() + " успешно оформлен!");
        System.out.println("Статус: " + order.getStatus());
        System.out.println("Стоимость доставки: " + order.getDeliveryCost() + " руб.");
    }

    private void showExpenses() throws Exception {
        System.out.print("Введите месяц (ГГГГ-ММ): ");
        String month = scanner.nextLine();
        Map<String, Object> stats = financeService.getMonthlyStats(currentUser.getId(), month);

        System.out.println("\nРасходы за " + month + ":");
        System.out.println("  Итого: " + stats.get("total") + " руб.");
        System.out.println("  Тарифы: " + stats.get("tariff") + " руб.");
        System.out.println("  Услуги: " + stats.get("service") + " руб.");
        System.out.println("  Товары: " + stats.get("product") + " руб.");
        System.out.println("  Прочее: " + stats.get("other") + " руб.");
    }
}