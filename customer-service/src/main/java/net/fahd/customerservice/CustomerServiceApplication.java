package net.fahd.customerservice;

import net.fahd.customerservice.entities.Customer;
import net.fahd.customerservice.repositories.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CustomerServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(CustomerServiceApplication.class, args);
	}

	@Bean
	CommandLineRunner start(CustomerRepository customerRepository){
		return args -> {
			customerRepository.save(Customer.builder().name("fahd").email("fahd@gmail.com").build());
			customerRepository.save(Customer.builder().name("mohammed").email("mohammed@gmail.com").build());
			customerRepository.save(Customer.builder().name("imane").email("imane@gmail.com").build());
		};
	}

}
