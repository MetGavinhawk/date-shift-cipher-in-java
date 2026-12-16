public class Encrypting{
    public static String Encrypting(String date, String message){
        if(date.equals("") || message.equals("")){
            return "Please enter a message and/or date";
        }else{
            String cleanedDate = date.replaceAll("//", "");
            StringBuilder encrypted = new StringBuilder();
            int dateIndex = 0;
            for(int i = 0; i < message.length(); i++){
                char chara = message.charAt(i);
                if(!Character.isLetter(chara)){
                    encrypted.append(chara);
                }else{
                    int shift = cleanedDate.charAt(dateIndex % cleanedDate.length()) - '0';
                    char base = Character.isUpperCase(chara) ? 'A' : 'a';
                    char orginalChar = (char) ((chara - base + shift ) % 26 + base);
                    encrypted.append(orginalChar);
                    dateIndex++;
                }
            }
            return encrypted.toString();
        }
    }
}
