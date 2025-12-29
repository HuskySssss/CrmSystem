package crm;  // ← ОСТАВИТЬ эту строку

// Импортируем классы из подпакета
import crm.model.Contact;
import crm.model.Lead;
import crm.model.Status;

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
    }
}