
package com.klef.fsad.exam;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Date;
import java.util.Optional;

@Configuration
public class ClientDemo {

    @Bean
    CommandLineRunner runner(ProductRepository repo) {
        return args -> {

            // INSERT NEW PRODUCT
            Product p = new Product(
                    "Laptop",
                    "Dell Gaming Laptop",
                    "AVAILABLE",
                    new Date(),
                    75000
            );

            repo.save(p);
            System.out.println("Product Inserted Successfully");

            // UPDATE PRODUCT BASED ON ID
            Long updateId = p.getId();

            Optional<Product> opt = repo.findById(updateId);

            if(opt.isPresent()) {
                Product prod = opt.get();
                prod.setName("Dell Gaming Laptop Updated");
                prod.setStatus("OUT_OF_STOCK");

                repo.save(prod);

                System.out.println("Product Updated Successfully");
            } else {
                System.out.println("Product Not Found");
            }

        };
    }
}
