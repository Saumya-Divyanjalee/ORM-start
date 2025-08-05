import config.FactoryConfiguration;
import entity.Customer;
import org.hibernate.Session;
import org.hibernate.Transaction;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Session session = (Session) FactoryConfiguration.getInstance().getSession();
        Customer customer = new Customer();
        Transaction transaction = session.beginTransaction();
        session.save(customer);
        transaction.commit();



    }
}