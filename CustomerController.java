package org.tronsoftech.Hotel.Billing.Web.App.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tronsoftech.Hotel.Billing.Web.App.Model.Customer;
import org.tronsoftech.Hotel.Billing.Web.App.Service.CustomerService;

@RestController
@RequestMapping("/api/customer")
@CrossOrigin(origins = "http://localhost:5173")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @PostMapping("/addcustomer")
    public ResponseEntity<?> addNewCustomer(@RequestBody Customer customer){
        return customerService.addNewCustomer(customer);
    }

//    @GetMapping("/search")
//    public ResponseEntity<?> searchCustomer(@RequestParam long contact){
//        return customerService.searchCustomer(contact);
//    }

    @GetMapping("/allcustomers")
    public ResponseEntity<?> getAllCustomers(){
        return customerService.getAllCustomers();
    }
}
