package KLHU.Productionlab;
import org.hibernate.cfg.Configuration;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class App {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure()
                .addAnnotatedClass(FSADProduction.class)
                .buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        FSADProduction p1 = new FSADProduction();
        p1.setProductname("Smartphone");
        p1.setDescription("128GB, Black");
        p1.setPrice(45999.99);
        p1.setQuantity(3);

        FSADProduction p2 = new FSADProduction();
        p2.setProductname("Wireless Mouse");
        p2.setDescription("Ergonomic, 2.4GHz");
        p2.setPrice(899.50);
        p2.setQuantity(10);

        FSADProduction p3 = new FSADProduction();
        p3.setProductname("Mechanical Keyboard");
        p3.setDescription("RGB Backlit");
        p3.setPrice(3499.00);
        p3.setQuantity(4);

        session.persist(p1);
        session.persist(p2);
        session.persist(p3);

        tx.commit();

        System.out.println("Product records saved successfully!");

        session.close();
        factory.close();
    }
}
