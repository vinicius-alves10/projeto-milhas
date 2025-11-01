package br.edu.ifs.milhas.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "cards")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Card {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String brand; // Visa, MasterCard...

    private String numberMask; // **** **** **** 1234

    @ManyToOne
    private UserEntity owner;

    @ManyToOne
    private Program program;
}
