package ie.atu.lab2w3;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RequestMapping("/product")
@RestController
public class ProductController {

    @GetMapping("/hello")
    public String hello()
    {
        return "hello";
    }

    List<Product> myList = new ArrayList<>();
    @GetMapping("/getproduct")
    public Product getProduct()
    {
        Product myProduct = new Product("TV",499);
        return myProduct;
    }

    @PostMapping("/addProduct")
    public Product addProduct(@Valid @RequestBody Product myProduct)
    {
        myList.add(myProduct);
        return myProduct;
    }

    @GetMapping("/ProductCount")
    public int ProductCount(){
        return myList.size();

    }
}
