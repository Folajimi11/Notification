import java.util.ArrayList;
import java.util.List;

public class SMS implements Notification {

    private String messageBody;
    private String recieverName;
    private String phoneNumber;
//    private String feedbackMessage;
    private String title;
    private List<String> phoneNumbers = new ArrayList<>();

    public SMS(String recieverName, String phoneNumber) {
        this.recieverName = recieverName;
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void addUser(String phoneNumber){
        phoneNumbers.add(phoneNumber);
    }

    public void sendMessage(String title, String phoneNumber, String messageBody){
        for(int index = 0; index < phoneNumbers.size(); index++){
            if(phoneNumbers.get(index).equals(phoneNumber)){
                receiveMessage(title, messageBody);
            }
        }
    }

    @Override
    public void removeUser(String phoneNumber){
        phoneNumbers.remove(phoneNumber);
    }

    @Override
    public void receiveMessage(String title, String messageBody){
        System.out.println(recieverName + " recieved " + title);
        System.out.println(messageBody);

    }

//    @Override
//    public void sendFeedback(String message){
//        feedbackMessage = message;
//    }

}
