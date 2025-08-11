package org.tronsoftech.Hotel.Billing.Web.App.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.tronsoftech.Hotel.Billing.Web.App.Model.BillCart;

@Repository
public interface BillCartRepository extends JpaRepository<BillCart, Integer> {
}
