package repository.repositoryimpl;

import config.HibernateConfig;
import entity.Product;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import repository.ProductRepository;

import java.util.List;

public class ProductRepositoryImpl implements ProductRepository {
    SessionFactory sessionFactory = HibernateConfig.sessionFactory();

    @Override
    public void saveProduct(Product product) {
        Session session = sessionFactory.openSession();
        session.beginTransaction();
        session.persist(product);
        session.getTransaction().commit();
        session.close();
    }

    @Override
    public Product getProductById(Long id) {
        Session session = sessionFactory.openSession();
        session.beginTransaction();
        Product product = session.find(Product.class, id);
        session.getTransaction().commit();
        session.close();
        return product;
    }

    @Override
    public List<Product> getAllProducts() {
        Session session = sessionFactory.openSession();
        session.beginTransaction();
        List<Product> products = session.createQuery("select p from Product p", Product.class).getResultList();
        session.getTransaction().commit();
        session.close();
        return products;
    }

    @Override
    public void updateProduct(Long id, Product product) {
        Session session = sessionFactory.openSession();
        session.beginTransaction();
        Product product1 = session.get(Product.class, id);
        product1.setName(product.getName());
        product1.setDuration(product.getDuration());
        product1.setPrice(product.getPrice());
        session.persist(product1);
        session.getTransaction().commit();
        session.close();

    }

    @Override
    public void deleteProduct(Long id) {
        Session session = sessionFactory.openSession();
        session.beginTransaction();
        Product product1 = session.get(Product.class, id);
        session.remove(product1);
        session.getTransaction().commit();
        session.close();

    }

    @Override
    public List<Product> getProductsByCategory(String category) {
        return null;
    }

    @Override
    public List<Product> getProductsByPriceGreaterThan(double price) {
        Session session = sessionFactory.openSession();
        session.beginTransaction();
        List<Product> products = session.createQuery("from Product p where p.price > :priceValue", Product.class)
                .setParameter("priceValue", price)
                .getResultList();

        session.getTransaction().commit();

        return products;
    }
}
