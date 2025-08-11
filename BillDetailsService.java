package org.tronsoftech.Hotel.Billing.Web.App.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.tronsoftech.Hotel.Billing.Web.App.Model.*;
import org.tronsoftech.Hotel.Billing.Web.App.Repository.BillDetailsRepository;
import org.tronsoftech.Hotel.Billing.Web.App.Repository.CustomerRepository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BillDetailsService {

    @Autowired
    private BillDetailsRepository billDetailsRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private BillCartService billcartserv;

    public ResponseEntity<?> addBillDetails(BillDetailsDTO billDetails){

        Optional<Customer> customerFound=customerRepository.findById(billDetails.getCustomer());

        if(customerFound.isEmpty()) {
            return new ResponseEntity<>("Customer with id " + billDetails.getCustomer() + " not found", HttpStatus.NOT_FOUND);
        }

        BillDetails billdet=new BillDetails();
        billdet.setTotalAmt(billDetails.getTotalAmt());
        billdet.setTaxAmt(billDetails.getTaxAmt());
        billdet.setDiscount(billDetails.getDiscount());
        billdet.setServiceCharge(billDetails.getServiceCharge());
        billdet.setPaymentMode(billDetails.getPaymentMode());
        billdet.setGeneratedOn(LocalDateTime.now());
        billdet.setCustomer(customerFound.get());

        BillDetails billsaved= billDetailsRepository.save(billdet);

        return billcartserv.saveProdLIst(billDetails.getProductList(),billsaved);

    }
}
