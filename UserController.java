package org.tronsoftech.Hotel.Billing.Web.App.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tronsoftech.Hotel.Billing.Web.App.Model.LogInDTO;
import org.tronsoftech.Hotel.Billing.Web.App.Model.User;
import org.tronsoftech.Hotel.Billing.Web.App.Service.UserService;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<?> userRegister(@RequestBody User user){
        return userService.userRegister(user);
    }

    @PostMapping("/login")
    public ResponseEntity<?> userLogin(@RequestBody LogInDTO logInDTO){
        return userService.userLogin(logInDTO);
    }
}
