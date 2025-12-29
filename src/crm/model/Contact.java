package crm.model;

import crm.utils.*;

public class Contact {
    private int id;
    private String name;
    private String email;
    private String phone;

    private static final ContactValidator validator = new ContactValidator();
    private static final NameFormatter nameFormatter = new NameFormatter();
    private static final EmailUtils emailUtils = new EmailUtils();
    private static final PhoneUtils phoneUtils = new PhoneUtils();

    public Contact(int id, String name, String email, String phone){
        if(!validator.isValidContactName(name)){
            throw new IllegalArgumentException("Некорректное имя: " + name);
        }
        if(!validator.isValidEmail(email)){
            throw new IllegalArgumentException("Некорректный email: " + email);
        }
        if (!validator.isValidPhone(phone)) {
            throw new IllegalArgumentException("Некорректный телефон: " + phone);
        }
        this.id = id;
        this.name = nameFormatter.formatName(name);
        this.email = emailUtils.normalizeEmail(email);
        this.phone = phone;
    }

    public void setId(int id){
        this.id = id;
    }
    public void setName(String name){
        if(!validator.isValidContactName(name)){
            throw new IllegalArgumentException("Некорректное имя: " + name);
        }
        this.name = nameFormatter.formatName(name);
    }
    public void setEmail(String email){
        if(!validator.isValidEmail(email)){
            throw new IllegalArgumentException("Некорректный email: " + email);
        }
        this.email = emailUtils.normalizeEmail(email);;
    }
    public void setPhone(String phone){
        if (!validator.isValidPhone(phone)) {
            throw new IllegalArgumentException("Некорректный телефон: " + phone);
        }
        this.phone = phone;
    }
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getEmail(){
        return email;
    }
    public String getPhone(){
        return phone;
    }
    
    @Override
    public String toString() {
        return String.format("Contact{id=%d, name='%s', email='%s', phone='%s'}",
                id, name, email, phoneUtils.formatPhone(phone));
    }
}
