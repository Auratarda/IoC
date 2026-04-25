import org.springframework.stereotype.Service;

@Service
public class UserMessageService {
    public String createMessage(String name) {
        return "Привет, " + name + ", добро пожаловать!";
    }
}
