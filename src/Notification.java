public interface Notification {

    void removeUser(String number);
    void addUser(String number);
    void receiveMessage(String title, String messageBody);
//    void sendFeedback( String message);

}




