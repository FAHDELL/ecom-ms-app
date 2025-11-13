package net.fahd.billing_service;

import net.fahd.billing_service.entities.Bill;
import net.fahd.billing_service.entities.ProductItem;
import net.fahd.billing_service.repository.BillRepository;
import net.fahd.billing_service.repository.ProductItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.List;
import java.util.Random;

@SpringBootApplication
@EnableFeignClients
public class BillingServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(BillingServiceApplication.class, args);
	}

	@Bean
	CommandLineRunner start(BillRepository billRepository , ProductItemRepository productItemRepository){
		return args -> {
			List<Long> customerId = List.of(1L,2L,3L);
			List<Long> productId = List.of(1L,2L,3L);
			customerId.forEach(clientId->{
				Bill bill = new Bill();
				bill.setBillingDate(new Date());
				bill.setCustomerId(clientId);
				billRepository.save(bill);
				productId.forEach(productsId->{
					ProductItem productItem = new ProductItem();
					productItem.setPrice(1000*Math.random()*600);
					productItem.setQuantity(1+new Random().nextInt(20));
					productItem.setProductId(productsId);
					productItem.setBill(bill);
					productItemRepository.save(productItem);
				});
			});


		};
	}

}
