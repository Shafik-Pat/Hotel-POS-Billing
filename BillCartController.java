//package org.tronsoftech.Hotel.Billing.Web.App.Controller;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import org.tronsoftech.Hotel.Billing.Web.App.Model.BillDetails;
//import org.tronsoftech.Hotel.Billing.Web.App.Model.Product;
//import org.tronsoftech.Hotel.Billing.Web.App.Model.ProductsListDTO;
//import org.tronsoftech.Hotel.Billing.Web.App.Service.BillCartService;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/bill")
//public class BillCartController {
//
//    @Autowired
//    private BillCartService billService;
//
//    @PostMapping("/cart")
//    public ResponseEntity<?> saveCart(@RequestBody List<ProductsListDTO> list, BillDetails billDetails){
//        return billService.saveProdLIst(list,billDetails);
//    }
//}
