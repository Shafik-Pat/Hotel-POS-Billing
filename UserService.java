package org.tronsoftech.Hotel.Billing.Web.App.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.tronsoftech.Hotel.Billing.Web.App.Model.LogInDTO;
import org.tronsoftech.Hotel.Billing.Web.App.Model.User;
import org.tronsoftech.Hotel.Billing.Web.App.Repository.UserRepository;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public ResponseEntity<?> userRegister(User user){
        Optional<User> byEmail=userRepository.findByUserEmail(user.getUserEmail());

        Optional<User> byContact=userRepository.findByUserContact(user.getUserContact());

        Optional<User> byUserName=userRepository.findByUserName(user.getUserName());

        if (byEmail.isPresent()){
            return new ResponseEntity<>("Email Already Exists", HttpStatus.BAD_REQUEST);
        }

        if (byContact.isPresent()){
            return new ResponseEntity<>("Contact Already Exists", HttpStatus.BAD_REQUEST);
        }

        if (byUserName.isPresent()){
            return new ResponseEntity<>("UserName Already Exists", HttpStatus.BAD_REQUEST);
        }

        user.setCreatedOn(LocalDateTime.now());
        user.setUpdatedOn(LocalDateTime.now());
        userRepository.save(user);
        return new ResponseEntity<>("User Registered Successful", HttpStatus.OK);
    }

    public ResponseEntity<?> userLogin(LogInDTO logInDTO){
       Optional<User> byUserName=userRepository.findByUserName(logInDTO.getUserName());
       if (!byUserName.isPresent()){
               return new ResponseEntity<>("UserName Not Found", HttpStatus.BAD_REQUEST);
           }
      User user=byUserName.get();
       if (!user.getPassword().equalsIgnoreCase(logInDTO.getPassword())){
           return new ResponseEntity<>("Incorrect Password", HttpStatus.BAD_REQUEST);
       }
        return new ResponseEntity<>("LogIn Successful", HttpStatus.OK);
    }
}
