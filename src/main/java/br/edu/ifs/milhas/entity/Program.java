package br.edu.ifs.milhas.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "programs")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Program {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name; // Smiles, Latam Pass...

    private Long balance = 0L;
}
