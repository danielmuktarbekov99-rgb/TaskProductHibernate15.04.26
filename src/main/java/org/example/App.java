package org.example;

import config.HibernateConfig;
import entity.Product;
import service.ProductService;
import service.serviceimpl.ProductServiceImpl;

/**
 * Hello world!
 *
 */
public class App {
    public static void main( String[] args ) {
        ProductService productService = new ProductServiceImpl();
     // productService.saveProduct(new Product("Nitro",5,75));
   //     System.out.println(HibernateConfig.sessionFactory());
     // productService.deleteProduct(1L);
       // System.out.println(productService.getProductById(1L));
       // System.out.println(productService.getAllProducts());
       // productService.updateProduct(1L,new Product("ASU",3,50.0));
     //productService.deleteProduct(1L);
        System.out.println(productService.getProductsByPriceGreaterThan(10.0));
    }
}
