package ie.atu.lab2w3;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Product {
    @NotBlank
    private String productName;
    @Positive
    private double price;


    public Product(String productName, double price) {
        this.productName = productName;
        this.price = price;
    }
}
