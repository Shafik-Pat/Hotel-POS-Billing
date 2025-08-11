package org.tronsoftech.Hotel.Billing.Web.App.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.tronsoftech.Hotel.Billing.Web.App.Model.Customer;
import org.tronsoftech.Hotel.Billing.Web.App.Repository.CustomerRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    public ResponseEntity<?> addNewCustomer(Customer customer) {
//       Optional<Customer> byName=customerRepository.findBycustomerName(customer.getCustomerName());

        Optional<Customer> byContact = customerRepository.findBycontact(customer.getContact());

//       Optional<Customer> byAddress=customerRepository.findByaddress(customer.getAddress());

//       if (!byName.isPresent()){
//           return new ResponseEntity<>("Customer Is Not Available", HttpStatus.BAD_REQUEST);
//       }else {
//           return new ResponseEntity<>("Customer Is Available", HttpStatus.OK);

//       }
        if (byContact.isEmpty()) {
            customer.setCreatedOn(LocalDateTime.now());
            customerRepository.save(customer);
        }
        return new ResponseEntity<>("Customer Added Successfully", HttpStatus.OK);
    }

//    public ResponseEntity<?> searchCustomer(long contact){
//        Optional<Customer> customer=customerRepository.findBycontact(contact);
//        return new ResponseEntity<>(customer,HttpStatus.OK);
//    }

    public ResponseEntity<?> getAllCustomers(){
        List<Customer> customerList =customerRepository.findAll();
        return new ResponseEntity<>(customerList,HttpStatus.OK);
    }
}
