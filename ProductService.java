package org.tronsoftech.Hotel.Billing.Web.App.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.tronsoftech.Hotel.Billing.Web.App.Model.Category;
import org.tronsoftech.Hotel.Billing.Web.App.Model.Product;
import org.tronsoftech.Hotel.Billing.Web.App.Repository.CategoryRepository;
import org.tronsoftech.Hotel.Billing.Web.App.Repository.ProductRepository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository cateRepo;

    @Value("${image.upload.folder}")
    String folderPath;

    public ResponseEntity<?> addNewProduct(String productName, double productPrice, MultipartFile productImage, int category) {

        try {
            Optional<Category> cate = cateRepo.findById(category);


            Product product = new Product();
            if (!productImage.isEmpty()) {
                long timeMillis = System.currentTimeMillis();
                String targetPath = folderPath + timeMillis + ".jpg";
                Files.copy(productImage.getInputStream(), Paths.get(targetPath), StandardCopyOption.REPLACE_EXISTING);
                product.setProductImage(timeMillis + ".jpg");

            } else {
                product.setProductImage(null);
            }
            product.setProductName(productName);
            product.setProductPrice(productPrice);
            product.setCategory(cate.get());
            product.setActive(true);
            LocalDateTime now = LocalDateTime.now();
            product.setCreatedOn(now);
            product.setUpdatedOn(now);
            Product save = productRepository.save(product);
            return new ResponseEntity<>(save, HttpStatus.CREATED);
        } catch (IOException e) {
            return new ResponseEntity<>("Internal Server error" + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> productList = productRepository.findAll();
        return new ResponseEntity<>(productList, HttpStatus.OK);
    }


    public ResponseEntity<?> updateProduct(int id,String productName, double productPrice, MultipartFile productImage) throws IOException {
        try {
            Optional<Product> existing=productRepository.findById(id);
           Product existingProduct= existing.get();
//            Product product = new Product();
            if (!productImage.isEmpty()) {
//                String deletePath= folderPath + existingProduct.getProductImage();
//                Files.delete(Paths.get(deletePath));
                long timeMillis = System.currentTimeMillis();
                String targetPath = folderPath + timeMillis + ".jpg";
                Files.copy(productImage.getInputStream(), Paths.get(targetPath), StandardCopyOption.REPLACE_EXISTING);
                existingProduct.setProductImage(timeMillis + ".jpg");

            } else {
                existingProduct.setProductImage(existingProduct.getProductImage());
            }
            existingProduct.setProductName(productName);
            existingProduct.setProductPrice(productPrice);
            existingProduct.setUpdatedOn(LocalDateTime.now());
            Product update=productRepository.save(existingProduct);

            return new ResponseEntity<>(update, HttpStatus.OK);
        } catch (IOException e) {
            return new ResponseEntity<>("Internal Server error" + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public ResponseEntity<?> deleteProduct(int id){
        if (productRepository.existsById(id)){
            productRepository.deleteById(id);
        }else {
            return new ResponseEntity<>("Product Id Not Found",HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>("Product Deleted Successfully",HttpStatus.OK);
    }
}
