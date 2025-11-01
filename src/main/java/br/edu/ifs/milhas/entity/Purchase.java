package br.edu.ifs.milhas.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "purchases")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Purchase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String description;

    private Double amount;

    private Long pointsGenerated;

    private LocalDateTime purchaseDate;

    @ManyToOne
    private UserEntity user;

    @ManyToOne
    private Card card;
}
