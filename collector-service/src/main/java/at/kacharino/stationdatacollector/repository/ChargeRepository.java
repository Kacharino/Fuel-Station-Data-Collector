package at.kacharino.stationdatacollector.repository;

import at.kacharino.stationdatacollector.entity.Charge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChargeRepository extends JpaRepository<Charge, Long> {
    List<Charge> findByCustomerId(int customerId);
}