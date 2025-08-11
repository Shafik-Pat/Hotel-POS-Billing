package org.tronsoftech.Hotel.Billing.Web.App.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tronsoftech.Hotel.Billing.Web.App.Model.BillDetails;
import org.tronsoftech.Hotel.Billing.Web.App.Model.BillDetailsDTO;
import org.tronsoftech.Hotel.Billing.Web.App.Model.ProductsListDTO;
import org.tronsoftech.Hotel.Billing.Web.App.Service.BillDetailsService;

import java.util.List;

@RestController
@RequestMapping("/api/billdetails")
@CrossOrigin(origins = "http://localhost:5173")
public class BillDetailsController {

    @Autowired
    private BillDetailsService billDetailsService;

    @PostMapping("/addbill")
    public ResponseEntity<?> addBillDetails(@RequestBody BillDetailsDTO billDetails){
        return billDetailsService.addBillDetails(billDetails);
    }
}
