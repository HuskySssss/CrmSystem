package crm.utils;

/**
 * Класс для работы с email адресами
 */
public class EmailUtils{
    public String normalizeEmail(String email){
        if(email == null){
            return "";
        }
        String trimmed = email.trim();
        return trimmed.toLowerCase();
    }
    public String extractDomain(String email){
        if(email == null){
            return "";
        }
        int atIndex = email.indexOf('@');
        if(atIndex == -1){
            return "";
        }
        return email.substring(atIndex + 1);

    }
}