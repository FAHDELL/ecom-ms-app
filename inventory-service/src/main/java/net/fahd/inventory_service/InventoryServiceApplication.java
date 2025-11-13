package net.fahd.inventory_service;

import lombok.Builder;
import net.fahd.inventory_service.entities.Product;
import net.fahd.inventory_service.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class InventoryServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(InventoryServiceApplication.class, args);
	}

	@Bean
	CommandLineRunner start(ProductRepository productRepository){
		return  args -> {
			productRepository.save(Product.builder().name("Compture").price(3400).quantity(12).build());
			productRepository.save(Product.builder().name("Printer").price(2500).quantity(10).build());
			productRepository.save(Product.builder().name("SmartPhone").price(11000).quantity(6).build());
		};
	}

}
