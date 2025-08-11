package org.tronsoftech.Hotel.Billing.Web.App.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.tronsoftech.Hotel.Billing.Web.App.Model.*;
import org.tronsoftech.Hotel.Billing.Web.App.Repository.BillCartRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class BillCartService {

    @Autowired
    private BillCartRepository billRepository;

    public ResponseEntity<?>  saveProdLIst(List<ProductsListDTO> list, BillDetails billDetails){
//        List<Product> prodList =new ArrayList<>();

        List<BillCart> cartList= new ArrayList<>();
        for(ProductsListDTO prodctdto : list){
            BillCart cart=new BillCart();
            cart.setBillDetailsId(billDetails);
            cart.setProductId(prodctdto.getProduct());
//            for(ProductsListDTO prodctdto1 : list){
////                prodList.add(prodctdto.getProduct());
//                cart.setProductId(prodctdto1.getProduct());
//            }
            cart.setQuantity(prodctdto.getQuantity());
            cartList.add(cart);

        }
        List<BillCart> saved= billRepository.saveAll(cartList);
        return new ResponseEntity<>(saved,HttpStatus.CREATED);
    }
}
