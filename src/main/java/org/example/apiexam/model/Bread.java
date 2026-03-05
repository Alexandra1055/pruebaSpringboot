package org.example.apiexam.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "breads")
public class Bread {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private boolean glutenFree;

    @OneToMany(mappedBy = "bread", cascade = CascadeType.ALL, orphanRemoval = false)
    private List<Bocata> bocatas = new ArrayList<>();

    public Bread(Long id, String name, boolean glutenFree) {
        this.id = id;
        this.name = name;
        this.glutenFree = glutenFree;
    }
}
