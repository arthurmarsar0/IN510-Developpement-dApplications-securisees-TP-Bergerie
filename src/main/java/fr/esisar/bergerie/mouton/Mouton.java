package fr.esisar.bergerie.mouton;

import java.time.LocalDate;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.ManyToMany;

import java.util.ArrayList;
import java.util.List;

import fr.esisar.bergerie.cloche.*;
import fr.esisar.bergerie.enclos.*;
import fr.esisar.bergerie.patous.*;

@Entity
public class Mouton extends PanacheEntity {

    @Column(nullable = false, unique = true)
    public String nom;

    @Column(nullable = false)
    public LocalDate dateNaissance;
    
    @OneToOne
    public Cloche cloche;
    
    @ManyToOne
    public Enclos enclos;
    
    @ManyToMany
    public List<Patou> patous = new ArrayList<>();
}