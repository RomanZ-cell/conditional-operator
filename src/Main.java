public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1");
        byte clientOsI = 0;
        if (clientOsI != 1) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else {
            System.out.println("Установите версию приложения для Android по ссылке");
        }
        byte clientOsA = 1;
        if (clientOsA != 0) {
            System.out.println("Установите версию приложения для Android по ссылке");
        } else {
            System.out.println("Установите версию приложения для iOS по ссылке");
        }
        System.out.println("Задача 2");
        short clientDeviceYear = 2014;
        if (clientOsI != 1 && clientDeviceYear < 2015) {
            System.out.println("Установите облегченную версию приложения для iOS по ссылке");
        } else {
            System.out.println("Установите версию приложения для iOS по ссылке");
        }
        if (clientOsA != 0 && clientDeviceYear < 2015) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        } else {
            System.out.println("Установите версию приложения для Android по ссылке");
        }
        System.out.println("Задача 3");
        int year = 2021;
        if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
            System.out.println(year + " год является високосным");
        } else {
            System.out.println(year + " год не является високосным");
        }
        int year2 = 2024;
        if ((year2 % 4 == 0 && year2 % 100 != 0) || year2 % 400 == 0) {
            System.out.println(year2 + " год является високосным");
        } else {
            System.out.println(year2 + " год не является високосным");
        }
        System.out.println("Задача 4");
        int deliveryDistance = 22;
        int deliveryDays = 1;
        if (deliveryDistance > 20 && deliveryDistance <= 100) {
            deliveryDays++;
            System.out.println("Потребуется дней " + deliveryDays);
        } else {
            System.out.println("Доставки нет");
        }

        int deliveryDistance1 = 62;
        if (deliveryDistance1 > 60 && deliveryDistance1 <= 100) {
            deliveryDays++;
            System.out.println("Потребуется дней " + deliveryDays);
        } else {
            System.out.println("Доставки нет");
        }
        System.out.println("Задача 5");
        int monthNumber = 12;
        switch (monthNumber) {
            case 12:
            case 1:
            case 2:
                System.out.println("Сезон Зима");
                break;
            case 3:
            case 4:
            case 5:
                System.out.println("Сезон Весна");
                break;
            case 6:
            case 7:
            case 8:
                System.out.println("Сезон Лето");
                break;
            case 9:
            case 10:
            case 11:
                System.out.println("Сезон Осень");
                break;
            default:
                System.out.println("Такого сезона нет");


        }
    }}