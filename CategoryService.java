package org.tronsoftech.Hotel.Billing.Web.App.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.tronsoftech.Hotel.Billing.Web.App.Model.Category;
import org.tronsoftech.Hotel.Billing.Web.App.Repository.CategoryRepository;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;

    @Value("${image.upload.folder}")
    String folderPath;

    public ResponseEntity<?> addNewCategory(String categoryName, MultipartFile image) throws IOException {

        try {
            Category category = new Category();
            if (!image.isEmpty()) {
                long timeMillis = System.currentTimeMillis();
                String targetPath = folderPath + timeMillis + ".jpg";

                Files.copy(image.getInputStream(), Paths.get(targetPath), StandardCopyOption.REPLACE_EXISTING);
                category.setCategoryImage(timeMillis + ".jpg");

            } else {
                category.setCategoryImage(null);
            }

            LocalDateTime now=LocalDateTime.now();
            category.setCategoryName(categoryName);
            category.setActive(true);
            category.setCreatedOn(now);
            category.setUpdatedOn(now);
            Category save=categoryRepository.save(category);
            return new ResponseEntity<>(save,HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Internal Server error", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public ResponseEntity<List<Category>> getAllCategories(){
       List<Category> categoryList=categoryRepository.findAll();
       return new ResponseEntity<>(categoryList,HttpStatus.OK);
    }
}