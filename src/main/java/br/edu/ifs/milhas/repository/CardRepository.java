package br.edu.ifs.milhas.repository;

import br.edu.ifs.milhas.entity.Card;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CardRepository extends JpaRepository<Card, Long> {
}
