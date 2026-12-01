package fr.esisar.bergerie.patous;

import java.util.ArrayList;
import java.util.List;

import fr.esisar.bergerie.mouton.Mouton;
import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;

@Entity
public class Patou extends PanacheEntity {

    @ManyToMany(mappedBy = "patous")
    public List<Mouton> moutons = new ArrayList<>();
}