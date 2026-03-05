package org.example.apiexam.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "bocatas")
public class Bocata {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private double price;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "bread_id", nullable = false)
    private Bread bread;

    // Constructor necesario para el seeder
    public Bocata(Long id, String name, double price, Bread bread) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.bread = bread;
    }
}
