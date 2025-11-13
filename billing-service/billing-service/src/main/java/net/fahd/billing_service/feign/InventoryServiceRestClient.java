package net.fahd.billing_service.feign;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import net.fahd.billing_service.model.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "inventory-service")
public interface InventoryServiceRestClient {
    @GetMapping("/products/{id}")
    @CircuitBreaker(name = "inventory-service" , fallbackMethod = "getDefaultProduct")
    Product getProduct(@PathVariable Long id);

    default  Product getDefaultProduct(Long id , Exception e){
        e.printStackTrace();
        return new Product(id,"",0,0);
    }
}
