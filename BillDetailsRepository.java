package org.tronsoftech.Hotel.Billing.Web.App.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.tronsoftech.Hotel.Billing.Web.App.Model.BillDetails;
import org.tronsoftech.Hotel.Billing.Web.App.Model.Customer;

import java.util.Optional;

@Repository
public interface BillDetailsRepository extends JpaRepository<BillDetails, Integer> {


}
