package com.CellPhoneSalon.data;

import com.CellPhoneSalon.model.*;

import java.util.*;

public class DataStore {
    private static DataStore instance;

    // Хранилища данных
    private Map<Integer, User> users = new HashMap<>();
    private Map<Integer, Product> products = new HashMap<>();
    private Map<Integer, Order> orders = new HashMap<>();
    private Map<Integer, Transaction> transactions = new HashMap<>();
    private Map<Integer, Tariff> tariffs = new HashMap<>();
    private Map<Integer, Service> services = new HashMap<>();
    private Map<Integer, List<OrderItem>> orderItems = new HashMap<>();

    // Счётчики ID
    private int userIdCounter = 1;
    private int orderIdCounter = 1;
    private int transactionIdCounter = 1;

    private DataStore() {
        initTestData();
    }

    public static DataStore getInstance() {
        if (instance == null) {
            instance = new DataStore();
        }
        return instance;
    }

    // Геттеры для доступа к данным
    public Map<Integer, User> getUsers() { return users; }
    public Map<Integer, Product> getProducts() { return products; }
    public Map<Integer, Order> getOrders() { return orders; }
    public Map<Integer, Transaction> getTransactions() { return transactions; }
    public Map<Integer, Tariff> getTariffs() { return tariffs; }
    public Map<Integer, Service> getServices() { return services; }
    public Map<Integer, List<OrderItem>> getOrderItems() { return orderItems; }

    // Генерация ID
    public int getNextUserId() { return userIdCounter++; }
    public int getNextOrderId() { return orderIdCounter++; }
    public int getNextTransactionId() { return transactionIdCounter++; }

    private void initTestData() {
        // Товары
        products.put(1, new Product(1, "iPhone 14", "smartphone", 799.99, 10));
        products.put(2, new Product(2, "Samsung Galaxy S23", "smartphone", 699.99, 15));
        products.put(3, new Product(3, "Xiaomi Pad 6", "tablet", 349.99, 8));
        products.put(4, new Product(4, "Чехол кожаный", "accessory", 19.99, 50));
        products.put(5, new Product(5, "Наушники AirPods", "accessory", 149.99, 20));

        // Тарифы
        tariffs.put(1, new Tariff(1, "Стартовый", 300.0, 5, 200, 50, true));
        tariffs.put(2, new Tariff(2, "Премиум", 500.0, 20, 500, 100, true));
        tariffs.put(3, new Tariff(3, "Безлимитный", 800.0, -1, -1, -1, true));

        // Услуги
        services.put(1, new Service(1, "Антиспам", "security", "paid", 50.0, true));
        services.put(2, new Service(2, "Определитель номера", "calls", "paid", 30.0, true));
        services.put(3, new Service(3, "Подписка на кино", "subscriptions", "paid", 150.0, true));

        // Тестовый пользователь
        User testUser = new User(
                getNextUserId(),
                "Иван Петров",
                "+79991234567",
                "ivan@mail.ru",
                "1234",
                "1234 567890",
                "г. Москва, ул. Примерная, д. 1"
        );
        users.put(testUser.getId(), testUser);

        // Тестовые транзакции
        Date now = new Date();
        transactions.put(transactionIdCounter++, new Transaction(
                transactionIdCounter, testUser.getId(), "expense",
                500.0, "Тариф Премиум", "tariff", now
        ));
        transactions.put(transactionIdCounter++, new Transaction(
                transactionIdCounter, testUser.getId(), "expense",
                150.0, "Подписка на кино", "service", now
        ));
    }
}
