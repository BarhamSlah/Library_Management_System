
import org.postgresql.Driver;

public class Main {
    public static void main(String[] args) {

        Driver driver = new Driver();

        System.out.println("PostgreSQL JDBC Driver is working!");
        System.out.println(driver.getClass().getName());
    }
}
