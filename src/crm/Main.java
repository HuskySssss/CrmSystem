package crm;

import crm.model.*;
import crm.utils.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Шаг 1: Базовая модель CRM ===");
        System.out.println("\nContacts:");
        
        Contact ivan = new Contact(1, "Ivan Petrov", "ivan@example.com", "+7-900-123-45-67");
        Contact maria = new Contact(2, "Maria Smirnova", "maria@example.com", "+7-901-234-56-78");
        Contact dmitriy = new Contact(3, "Dmitri Orlov", "dmitri@example.com", "+7-902-345-67-89");
        
        System.out.println(ivan);
        System.out.println(maria);
        System.out.println(dmitriy);
        
        System.out.println("\nLeads:");
        
        Lead first = new Lead(1, 1, Status.NEW, "Email", "2025-01-15 10:00");
        Lead second = new Lead(2, 2, Status.IN_PROGRESS, "Phone", "2025-01-15 11:30");
        Lead third = new Lead(3, 3, Status.CLOSED, "Website", "2025-01-14 15:45");
        
        System.out.println(first);
        System.out.println(second);
        System.out.println(third);
        
        System.out.println("\nAvailable Statuses:");
        for(Status status : Status.values()) {
            System.out.println(status);
        }
        
        System.out.println("\nStatus Change Demo:");
        System.out.println("Original status: " + first.getStatus());
        first.setStatus(Status.IN_PROGRESS);
        System.out.println("Changed to: " + first.getStatus());


        System.out.println("\n=== Шаг 2: Работа со строками и валидация ===");
        System.out.println("\nName Formatting:");
        ContactValidator validator = new ContactValidator();
        NameFormatter nameFormatter = new NameFormatter();
        EmailUtils emailUtils = new EmailUtils();
        PhoneUtils phoneUtils = new PhoneUtils();
        DateUtils dateUtils = new DateUtils();
        String testNames ="  ivan petrov  ";
        System.out.println("Raw: " + testNames);
        System.out.println("Formatted: " + nameFormatter.formatName(testNames));
        System.out.println("Initials: " + nameFormatter.getInitials(testNames));
        System.out.println("2. ВАЛИДАЦИЯ И НОРМАЛИЗАЦИЯ EMAIL:");
        System.out.println("-".repeat(40));

        String[] testEmails = {
            "user@example.com",
            "user@example",
            "userexample.com",
            "USER@EXAMPLE.COM  ",
            "test.user+tag@domain.co.uk"
        };

        for (String email : testEmails) {
            boolean isValid = validator.isValidEmail(email);
            String normalized = emailUtils.normalizeEmail(email);
            String domain = emailUtils.extractDomain(email);
            
            System.out.printf("Email: \"%s\"%n", email);
            System.out.printf("  Валиден: %s%n", isValid);
            if (isValid) {
                System.out.printf("  Нормализованный: \"%s\"%n", normalized);
                System.out.printf("  Домен: \"%s\"%n", domain);
            } else {
                if (email.indexOf('@') == -1) {
                    System.out.println("  Причина: отсутствует символ @");
                } else if (!email.substring(email.indexOf('@') + 1).contains(".")) {
                    System.out.println("  Причина: нет точки после @");
                }
            }
            System.out.println();
        }

        // ============================================
        // 3. ДЕМОНСТРАЦИЯ ВАЛИДАЦИИ И ФОРМАТИРОВАНИЯ ТЕЛЕФОНОВ
        // ============================================
        System.out.println("3. ВАЛИДАЦИЯ И ФОРМАТИРОВАНИЕ ТЕЛЕФОНОВ:");
        System.out.println("-".repeat(40));

        String[] testPhones = {
            "+7-900-123-45-67",
            "8 (900) 123-45-67",
            "+7-900-12-34",
            "123",
            "abc-def-ghij",
            "79001234567",
            "+1-800-555-1234"
        };

        for (String phone : testPhones) {
            boolean isValid = validator.isValidPhone(phone);
            String normalized = phoneUtils.normalizePhone(phone);
            String formatted = phoneUtils.formatPhone(phone);
            
            System.out.printf("Телефон: \"%s\"%n", phone);
            System.out.printf("  Валиден: %s%n", isValid);
            System.out.printf("  Нормализованный: \"%s\"%n", normalized);
            System.out.printf("  Форматированный: \"%s\"%n", formatted);
            System.out.println();
        }

        // ============================================
        // 4. ДЕМОНСТРАЦИЯ ВАЛИДАЦИИ ИМЕН КОНТАКТОВ
        // ============================================
        System.out.println("4. ВАЛИДАЦИЯ ИМЕН КОНТАКТОВ:");
        System.out.println("-".repeat(40));

        String[] testContactNames = {
            "Ivan Petrov",
            "I",
            "Ivan@123",
            "Анна-Мария Сидорова",
            "John O'Connor",
            "A".repeat(51), // слишком длинное имя
            "A" // слишком короткое имя
        };

        for (String name : testContactNames) {
            boolean isValid = validator.isValidContactName(name);
            System.out.printf("Имя: \"%s\"%n", name);
            System.out.printf("  Валидно: %s%n", isValid);
            if (!isValid) {
                if (name.length() < 2) {
                    System.out.println("  Причина: слишком короткое (менее 2 символов)");
                } else if (name.length() > 50) {
                    System.out.printf("  Причина: слишком длинное (%d символов)%n", name.length());
                } else {
                    System.out.println("  Причина: содержит недопустимые символы");
                }
            }
            System.out.println();
        }

        // ============================================
        // 5. ДЕМОНСТРАЦИЯ ВАЛИДАЦИИ ДАТ
        // ============================================
        System.out.println("5. ВАЛИДАЦИЯ ДАТ И ВРЕМЕНИ:");
        System.out.println("-".repeat(40));

        String[] testDates = {
            "2025-01-15 10:00",
            "2025-01-15",
            "15.01.2025 10:00",
            "2025-13-01 10:00", // неверный месяц
            "2025-01-15 25:00"  // неверный час
        };

        for (String date : testDates) {
            boolean isValid = dateUtils.isValidDateTime(date);
            System.out.printf("Дата: \"%s\"%n", date);
            System.out.printf("  Валидна: %s%n", isValid);
            System.out.println();
        }

        // ============================================
        // 6. ДЕМОНСТРАЦИЯ РАБОТЫ ОБНОВЛЕННЫХ КЛАССОВ CONTACT И LEAD
        // ============================================
        System.out.println("6. РАБОТА С ОБНОВЛЕННЫМИ КЛАССАМИ CONTACT И LEAD:");
        System.out.println("-".repeat(40));

        try {
            // Создаем корректные контакты


            Contact contact2 = new Contact(2, "maria smirnova", "maria@example.com", "8 (901) 234-56-78");
            System.out.println("Контакт создан: " + contact2);
            System.out.println();

            // Пытаемся создать некорректный контакт
            System.out.println("Попытка создания некорректного контакта:");
            try {
                Contact invalidContact = new Contact(3, "I", "invalid-email", "123");
                System.out.println("Контакт создан: " + invalidContact);
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка при создании контакта: " + e.getMessage());
            }
            System.out.println();

            // Создаем лиды
            System.out.println("Создание лидов:");
            Lead lead1 = new Lead(1, 1, Status.NEW, "Email", "2025-01-15 10:00");
            System.out.println("Лид создан: " + lead1);
            System.out.println();

            // Пытаемся создать лид с некорректной датой
            System.out.println("Попытка создания лида с некорректной датой:");
            try {
                Lead invalidLead = new Lead(2, 2, Status.IN_PROGRESS, "Phone", "2025-01-15");
                System.out.println("Лид создан: " + invalidLead);
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка при создании лида: " + e.getMessage());
            }

        } catch (Exception e) {
            System.out.println("Неожиданная ошибка: " + e.getMessage());
            e.printStackTrace();
        }

        // ============================================
        // 7. ДОПОЛНИТЕЛЬНАЯ ДЕМОНСТРАЦИЯ
        // ============================================
        System.out.println("\n7. ДОПОЛНИТЕЛЬНАЯ ДЕМОНСТРАЦИЯ:");
        System.out.println("-".repeat(40));

        System.out.println("Текущая дата и время: " + dateUtils.getCurrentDateTime());
        
        // Демонстрация изменения данных через сеттеры
        System.out.println("\nДемонстрация сеттеров с валидацией:");
        Contact demoContact = new Contact(99, "Test User", "test@example.com", "+7-900-111-22-33");
        System.out.println("Исходный контакт: " + demoContact);
        
        try {
            demoContact.setEmail("invalid-email");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при установке email: " + e.getMessage());
        }
        
        try {
            demoContact.setName("A");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при установке имени: " + e.getMessage());
        }
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("=== ДЕМОНСТРАЦИЯ ЗАВЕРШЕНА ===");
        System.out.println("=".repeat(60));
    }
}