package crm.model;
import crm.utils.*;
public class Lead {
    private int id;
    private int contactId;
    private Status status;
    private String source;
    private String createdAt;

    private static final DateUtils dateUtils = new DateUtils();
    public Lead(int id, int contactId, Status status, String source, String createdAt) {
        if(!dateUtils.isValidDateTime(createdAt)){
            throw new IllegalArgumentException("Некорректный формат даты: " + createdAt + ". Ожидается: YYYY-MM-DD HH:mm");
        }
        this.id = id;
        this.contactId = contactId;
        this.status = status;
        this.source = source;
        this.createdAt = createdAt;
    }
    public void setId(int id){
        this.id = id;
    }
    public void setContactId(int contactId){
        this.contactId = contactId;
    }
    public void setStatus(Status status){
        this.status = status;
    }
    public void setSource(String source){
        this.source = source;
    }
    public void setCreatedAt(String createdAt){
        if(!dateUtils.isValidDateTime(createdAt)){
            throw new IllegalArgumentException("Некорректный формат даты: " + createdAt + ". Ожидается: YYYY-MM-DD HH:mm");
        }
        this.createdAt = createdAt;
    }
    public int getId(){
        return id;
    }
    public int getContactId(){
        return contactId;
    }
    public Status getStatus(){
        return status;
    }
    public String getSource(){
        return source;
    }
    public String getCreatedAt(){
        return createdAt;
    }
    
    @Override
    public String toString() {
        return String.format("Lead[id=%d, contactId=%d, status='%s', source='%s', createdAt='%s']",
                id, contactId, status, source, createdAt);
    }
}