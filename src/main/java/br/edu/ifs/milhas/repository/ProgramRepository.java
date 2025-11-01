package br.edu.ifs.milhas.repository;

import br.edu.ifs.milhas.entity.Program;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProgramRepository extends JpaRepository<Program, Long> {
}
