package crm.utils;

/**
 * Класс для работы с номерами телефонов
 */
public class PhoneUtils{
     public String normalizePhone(String phone) {
        if (phone == null) {
            return "";
        }
        return phone.replaceAll("[^0-9+]", "");
     }
     public String formatPhone(String phone){
        if (phone == null || phone.isEmpty()) {
            return "";
        }
        String normalized = normalizePhone(phone);
        if (normalized.startsWith("7") && normalized.length() == 11){
            return String.format("+7-%s-%s-%s-%s",
                normalized.substring(1, 4),
                normalized.substring(4, 7),
                normalized.substring(7, 9),
                normalized.substring(9));
        } else if (normalized.startsWith("8") && normalized.length() == 11) {
            // Формат: +7-900-123-45-67
            return String.format("+7-%s-%s-%s-%s",
                normalized.substring(1, 4),
                normalized.substring(4, 7),
                normalized.substring(7, 9),
                normalized.substring(9));
        } else if (normalized.startsWith("+7") && normalized.length() == 12) {
            // Формат: +7-900-123-45-67
            return String.format("+7-%s-%s-%s-%s",
                normalized.substring(2, 5),
                normalized.substring(5, 8),
                normalized.substring(8, 10),
                normalized.substring(10));
        }
        
        // Для других форматов возвращаем как есть
        return phone;
            
        }
}