package br.edu.ifs.milhas.repository;

import br.edu.ifs.milhas.entity.Purchase;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PurchaseRepository extends JpaRepository<Purchase, Long> {
}
