package org.tronsoftech.Hotel.Billing.Web.App.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.tronsoftech.Hotel.Billing.Web.App.Model.Category;
import org.tronsoftech.Hotel.Billing.Web.App.Model.Product;
import org.tronsoftech.Hotel.Billing.Web.App.Service.ProductService;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/product")
@CrossOrigin(origins = "http://localhost:5173")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping("/addproduct")
    public ResponseEntity<?> addNewProduct(@RequestParam String productName,@RequestParam double productPrice, @RequestParam MultipartFile productImage, @RequestParam int category){
        return productService.addNewProduct(productName,productPrice,productImage,category);
    }

    @GetMapping("/allproduct")
    public ResponseEntity<List<Product>> getAllProducts(){
        return productService.getAllProducts();
    }

    @PutMapping("/updateproduct/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable(value = "id")int id, @RequestParam String productName,@RequestParam double productPrice, @RequestParam MultipartFile productImage) throws IOException {
        return productService.updateProduct(id,productName,productPrice,productImage);
    }

    @DeleteMapping("/deleteproduct/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable(value = "id")int id){
     return productService.deleteProduct(id);
    }

}
