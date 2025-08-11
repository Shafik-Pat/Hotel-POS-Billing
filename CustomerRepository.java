package org.tronsoftech.Hotel.Billing.Web.App.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.tronsoftech.Hotel.Billing.Web.App.Model.Customer;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> {
//    Optional<Customer> findBycustomerName(String customerName);

    Optional<Customer> findBycontact(long contact);

    Customer findByCustomerId(Customer customer);

}
