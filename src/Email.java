import java.util.ArrayList;
import java.util.List;

public class Email implements Notification{

    private String Email;
    private String receiverEmail;
    private String messageBody;
    private String feedbackMessage;
    private String title;
    private List<String> Emails = new ArrayList<>();


    public Email(String Email, String receiverEmail){
        this.Email = Email;
        this.receiverEmail = receiverEmail;
    }

    @Override
    public void addUser(String Email){
        Emails.add(Email);
    }

    @Override
    public void removeUser(String Email) {
        Emails.remove(Email);
    }

    public void sendMessage(String title, String Email, String messageBody) {
        for(int index = 0; index < Emails.size(); index++){
            if(Emails.get(index).equals(Email)){
                receiveMessage(title, messageBody);
            }
        }
    }

    @Override
    public void receiveMessage(String title, String messageBody){
        System.out.println("New Message");
        System.out.println(receiverEmail + " recieved " + title);
        System.out.println(messageBody);
    }

//    @Override
//    public void sendFeedback(String message) {
//        feedbackMessage = message;
//    }


}
