package config;

import entity.Product;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.cfg.Environment;

import java.util.Properties;

public class HibernateConfig {

    public static SessionFactory sessionFactory(){
        Properties prop = new Properties();
        prop.put(Environment.JAKARTA_JDBC_DRIVER,"org.postgresql.Driver");
        prop.put(Environment.JAKARTA_JDBC_URL,"jdbc:postgresql://localhost:5432/postgres");
        prop.put(Environment.JAKARTA_JDBC_USER,"postgres");
        prop.put(Environment.JAKARTA_JDBC_PASSWORD,"1234");
        prop.put(Environment.DIALECT,"org.hibernate.dialect.PostgreSQLDialect");
        prop.put(Environment.HBM2DDL_AUTO,"update");
        prop.put(Environment.SHOW_SQL,"true");

        Configuration config = new Configuration();
        config.addProperties(prop);
        config.addAnnotatedClass(Product.class);
        return config.buildSessionFactory();






    }

}
