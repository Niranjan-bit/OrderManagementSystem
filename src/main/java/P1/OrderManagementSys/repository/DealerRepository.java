// responsible for Talking to the database

package P1.OrderManagementSys.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import P1.OrderManagementSys.entity.Dealer;

public interface DealerRepository extends JpaRepository<Dealer, Long>{

    
}
