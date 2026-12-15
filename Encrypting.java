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
                if(chara == ' '){
                    encrypted.append(' ');
                }else{
                    int shift = cleanedDate.charAt(dateIndex % cleanedDate.length()) - '0';
                    char orginalChar = (char) (chara + shift);
                    encrypted.append(orginalChar);
                    dateIndex++;
                }
            }
            return encrypted.toString();
        }
    }
}
