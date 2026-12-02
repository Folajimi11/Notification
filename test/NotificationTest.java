import org.junit.jupiter.api.Test;

public class NotificationTest {

    @Test
    public void testThatICanSendMessageUsingSMS(){
        SMS message = new SMS("fuhad", "0902020202");
        message.addUser("0902020202");

    }

    
}
