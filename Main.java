import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashSet;

public class Main {
    public static JButton getLastMessage = new JButton();
    public static HashSet lastMessages = new HashSet();
    public static JFrame frame = new JFrame();
    public static JTextArea message = new JTextArea();
    public static JTextArea date = new JTextArea();
    public static JScrollPane messageScroll = new JScrollPane(message);
    public static JScrollPane dateScroll = new JScrollPane(date);
    public static JButton encrypt = new JButton("Encrypt");
    public static JButton decrypt = new JButton("Decrypt");
    /**
     * A date shift cipher that takes user input and the encrypts/decrypts it using a date
     *
     * @param args the command line arguments
     * @return void
     */
    public static void main(String[] args) {
        frame.setSize(600, 400);
        
        //Setting bounds
        messageScroll.setBounds(20, 20, 560, 200);
        dateScroll.setBounds(20, 240, 560, 60);
        encrypt.setBounds(20, 320, 180, 60);
        decrypt.setBounds(400, 320, 180, 60);
        getLastMessage.setBounds(210, 320, 180, 60);
        
        //modifying things
        message.setOpaque(false);
        date.setOpaque(false);
        message.setForeground(Color.BLACK);
        date.setForeground(Color.BLACK);
        encrypt.setBackground(Color.WHITE);
        getLastMessage.setText("Get previous");
        getLastMessage.setBackground(Color.WHITE);
        decrypt.setBackground(Color.WHITE);
        message.setLineWrap(true);
        date.setLineWrap(true);
        message.setWrapStyleWord(true);
        date.setWrapStyleWord(true);
        
        //inserting starting text
        message.setText("Hello user, this is a date shift ciper program, it encrypts and decrypts messages using an inputed date. Please inset your message here");
        date.setText("Please enter your date here in day, month year format");
        
        //setting up the action liseners
        encrypt.addActionListener(new ActionListener(){
           public void actionPerformed(ActionEvent e){
               String encrypted = Encrypting.Encrypting(date.getText(), message.getText());
               message.setText(encrypted);
               lastMessages.add(encrypted);
           }
        });
        decrypt.addActionListener(new ActionListener(){
           public void actionPerformed(ActionEvent e){
                String decrypted = Decrypting.Decrypting(date.getText(), message.getText());
                message.setText(decrypted);
                lastMessages.add(decrypted);
           }
        });
            getLastMessage.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                message.setText(String.join(", ", lastMessages));
           }
        });
        
        //adding everything to the frame
        frame.add(encrypt);
        frame.add(decrypt);
        frame.add(dateScroll);
        frame.add(messageScroll);
        frame.add(getLastMessage);
        
        frame.setLayout(null);
        frame.setVisible(true);
    }
}
