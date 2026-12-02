//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);

       String messageOption = """
               ---------------------------------
               
               1. Send message via SMS
               2. Send message via Email
               3. Push Notification
               
               ---------------------------------
               """;

        System.out.println(messageOption);
        System.out.print("Enter an option: ");
        int userOption = input.nextInt();

        switch (userOption){
            case 1 -> {
                System.out.println("Enter receivers name: ");
                String receiversName = input.next();

                System.out.println("Enter Phone-Number: ");
                String phoneNumber = input.next();

                System.out.println("Enter message Title");
                String title = input.next();

                System.out.println("Write message here: ");
                String messageText = input.next();

                SMS message = new SMS(receiversName, phoneNumber);
                message.addUser(phoneNumber);
                message.sendMessage(title, phoneNumber, messageText);

            }
            case 2 -> {
                System.out.println("Enter your Email: ");
                String email = input.next();

                System.out.println("Enter recipient Email: ");
                String receiverEmail = input.next();

                System.out.println("Enter message Title");
                String title = input.next();

                System.out.println("Write message here: ");
                String messageText = input.next();

                Email message = new Email(email, receiverEmail);
                message.addUser(receiverEmail);
                message.sendMessage(title, receiverEmail, messageText);

            }

            case 3 -> {
                System.out.println("push");
            }
        }
    }
}