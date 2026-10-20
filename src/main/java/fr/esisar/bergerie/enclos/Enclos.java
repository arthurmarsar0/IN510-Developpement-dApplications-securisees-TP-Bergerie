package fr.esisar.bergerie.enclos;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;

import java.util.List;

import fr.esisar.bergerie.mouton.*;

@Entity
public class Enclos extends PanacheEntity {
	
	@OneToMany(mappedBy = "enclos")
	public List<Mouton> moutons;
}
