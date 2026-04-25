import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Application {

    public static void main(String[] args) {
        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        UserMessagePrinter printer = context.getBean(UserMessagePrinter.class);
        printer.printMessage("Настя");
    }

}
