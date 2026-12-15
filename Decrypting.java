public class Decrypting{
    public static String Decrypting(String date, String message){
        if(date.equals("") || message.equals("")){
            return "Please enter a message and/or date";
        }else{
            String cleanedDate = date.replaceAll("//", "");
            StringBuilder decrypted = new StringBuilder();
            int dateIndex = 0;
            for(int i = 0; i < message.length(); i++){
                char chara = message.charAt(i);
                if(chara == ' '){
                    decrypted.append(' ');
                }else{
                    int shift = cleanedDate.charAt(dateIndex % cleanedDate.length()) - '0';
                    char orginalChar = (char) (chara - shift);
                    decrypted.append(orginalChar);
                    dateIndex++;
                }
            }
            return decrypted.toString();
        }
    }
}
