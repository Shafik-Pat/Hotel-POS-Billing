package org.tronsoftech.Hotel.Billing.Web.App.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.tronsoftech.Hotel.Billing.Web.App.Model.Category;
import org.tronsoftech.Hotel.Billing.Web.App.Service.CategoryService;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/category")
@CrossOrigin(origins = "http://localhost:5173")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @PostMapping("/addcategory")
    public ResponseEntity<?> addNewCategory(@RequestParam String categoryName, @RequestParam MultipartFile categoryImage) throws IOException {
        return categoryService.addNewCategory(categoryName,categoryImage);
    }

    @GetMapping("/allcategories")
    public ResponseEntity<List<Category>> allCategories(){
       return categoryService.getAllCategories();
    }
}
