import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

class InvalidAgeException2 extends Exception {
    public InvalidAgeException2(String message) {
        super(message);
    }
}

public class AgeCheckLoggin {
    private static final Logger logger = Logger.getLogger("AgeLogger");

    public static void checkAge(int age) throws InvalidAgeException2 {
        if (age < 18) {
            throw new InvalidAgeException2("Age must be at least 18.");
        }
        else{
            System.out.println("You are above 18");
        }
    }

    public static void main(String[] args) {
        try {
            FileHandler fh = new FileHandler("age_errors.log", true);
            fh.setFormatter(new SimpleFormatter());
            logger.addHandler(fh);

            checkAge(16);
        } catch (InvalidAgeException2 e) {
            logger.severe(e.getMessage());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

