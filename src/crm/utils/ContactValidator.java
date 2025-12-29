package crm.utils;

public class ContactValidator{
    public boolean isValidEmail(String email){
        if(email == null || email.isEmpty()){
            return false;
        }
        int atIndex = email.indexOf('@');
        if(atIndex == -1){
            return false;
        }
        String afterAt = email.substring(atIndex + 1);
        if(!afterAt.contains(".")){
            return false;
        }
        if (afterAt.endsWith(".")) {
            return false;
        }
        if (atIndex == 0) {
            return false;
        }
        return true;
        
    }
    public boolean isValidPhone(String phone){
        if (phone == null || phone.isEmpty()) {
            return false;
        }
        String digitsOnly = phone.replaceAll("[^0-9]", "");
        if(digitsOnly.length() < 10 || digitsOnly.length() > 20){
            return false;
        }
        return phone.matches("^[0-9+\\-\\s()]+$");
    }
    public boolean isValidContactName(String name) {
        if (name == null) {
            return false;
        }  
        if(name.length() < 2 || name.length() > 50){
            return false;
        }
        return name.matches("^[A-Za-zА-Яа-я\\s\\-']+$");
    } 
}