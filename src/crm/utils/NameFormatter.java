package crm.utils;

public class NameFormatter{
    public String formatName(String name){
        if (name == null || name.trim().isEmpty()) {
            return name;
        }
        String trimmed = name.trim().replaceAll("\\s+", " ");

        String[] words = trimmed.split("\\s");
        StringBuilder result = new StringBuilder();

        for(String word : words){
            String formattedWord = word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();
            result.append(formattedWord).append(" ");
        }
        return result.toString().trim();
    }
    public String getInitials(String name){
        if (name == null || name.trim().isEmpty()) {
            return "";
        }
        String formattedName = formatName(name);
        String[] words = formattedName.split("\\s");
        StringBuilder initials = new StringBuilder();
        
        for(String word : words){
            if(!word.isEmpty()){
                initials.append(word.substring(0, 1).toUpperCase()).append(".");
            }
        }
        return initials.toString();
    }
}