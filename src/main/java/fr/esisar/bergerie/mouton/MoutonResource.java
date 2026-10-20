package fr.esisar.bergerie.mouton;

import java.util.List;
import java.time.LocalDate;

import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;

import fr.esisar.bergerie.cloche.*;
import fr.esisar.bergerie.enclos.*;
import fr.esisar.bergerie.patous.*;

@Path("/moutons")
@Consumes(MediaType.APPLICATION_JSON)
public class MoutonResource{
	@Inject
	MoutonMapper moutonMapper;
	
	@GET
	public Response getAllMoutons() {
		List<Mouton> moutons = Mouton.listAll();
		
		List<MoutonResponseDTO> result = moutons.stream().map(moutonMapper :: toResponseDTO).toList();
		
		return Response.ok(result).build();
	}
	
	@GET
	@Path("/{id}")
	public Response getMouton(@PathParam("id") Long id) {
		Mouton mouton = Mouton.findById(id);
		if (mouton == null) {
			return Response.status(Status.NOT_FOUND).build();
		}
		
		return Response.ok(moutonMapper.toResponseDTO(mouton)).build();
	}
	
	@GET
	@Path("/nes-apres")
	public Response getMoutonsByYear(@QueryParam("date") LocalDate date) {
		List<Mouton> moutons = Mouton.listAll();

	    List<Mouton> filtered = moutons.stream()
	        .filter(m -> m.dateNaissance.isAfter(date))
	        .toList();

	    return Response.ok(filtered).build();
	}
	
	@POST
	@Transactional
	public Response createMouton(CreateMoutonDTO dto) {
		Mouton mouton = moutonMapper.toEntity(dto);
		mouton.persist();
		
		return Response.status(Status.CREATED).entity(moutonMapper.toResponseDTO(mouton)).build();
	}
	
	@PATCH
	@Path("/{id}")
	@Transactional
	public Response updateMouton(@PathParam("id") Long id, PatchMoutonDTO dto) {
		Mouton mouton = Mouton.findById(id);
		if(mouton == null) {
			return Response.status(Status.NOT_FOUND).build();
		}
		moutonMapper.patchEntity(dto, mouton);
		
		return Response.ok(moutonMapper.toResponseDTO(mouton)).build();
	}
	
	@DELETE
	@Transactional
	@Path("/{id}")
	public Response deleteMouton(Long id) {
		Mouton mouton = Mouton.findById(id);
		
		if (mouton == null) return Response.status(Status.NOT_FOUND).build();
		
		mouton.delete();
		
		return Response.noContent().build();
		
	}
	
	// CLOCHE -- Q3.1
	
	@Inject
	ClocheMapper clocheMapper;
	
	@GET
	@Path("/sans-cloche")
	public Response getMoutonsWithoutCloche() {
		List<Mouton> moutons = Mouton.list("cloche is null");
		
		List<MoutonResponseDTO> result = moutons.stream().map(moutonMapper :: toResponseDTO).toList();
	
		return Response.ok(result).build();
		
	}
	
	@GET
	@Path("/{moutonId}/cloche")
	public Response getClocheByMouton(@PathParam("moutonId") Long moutonId) {
		
		Mouton mouton = Mouton.findById(moutonId);
		if(mouton == null) return Response.status(Status.NOT_FOUND).build();
		if(mouton.cloche == null) return Response.status(Status.NOT_FOUND).build();
		
		return Response.ok(clocheMapper.toResponseDTO(mouton.cloche)).build();
	}
	
	@PUT
	@Path("/{moutonId}/cloche/{clocheId}")
	@Transactional
	public Response associateCloche(@PathParam("moutonId") Long moutonId, 
									@PathParam("clocheId") Long clocheId) {
		
		Mouton mouton = Mouton.findById(moutonId);
		Cloche cloche = Cloche.findById(clocheId);
		
		if(mouton == null || cloche == null) return Response.status(Status.NOT_FOUND).build();
		
		mouton.cloche = cloche;
		cloche.mouton = mouton;
		
		return Response.ok().build();
	}
	
	@DELETE
	@Path("/{moutonId}/cloche")
	@Transactional
	public Response removeCloche(@PathParam("moutonId") Long moutonId) {
		
		Mouton mouton = Mouton.findById(moutonId);
		if(mouton == null) return Response.status(Status.NOT_FOUND).build();
		if(mouton.cloche == null) return Response.noContent().build();
		
		Cloche cloche = mouton.cloche;
		
		mouton.cloche = null;
		cloche.mouton = null;
		
		return Response.noContent().build();
		
	}
	
	
	// Enclos -- Q3.2
	
	@Inject
	EnclosMapper enclosMapper;
	
	
	@GET
	@Path("/{moutonId}/enclos")
	public Response getEnclosByMouton(@PathParam("moutonId") Long moutonId) {
		Mouton mouton = Mouton.findById(moutonId);
		if(mouton == null) return Response.status(Status.NOT_FOUND).build();
		if(mouton.enclos == null) return Response.status(Status.NOT_FOUND).build();
		
		return Response.ok(enclosMapper.toResponseDTO(mouton.enclos)).build();
	}
	
	
	@PUT
	@Path("/{moutonId}/enclos/{enclosId}")
	@Transactional
	public Response associateEnclosMouton(@PathParam("moutonId") Long moutonId,
										@PathParam("enclosId") Long enclosId) {
		Mouton mouton = Mouton.findById(moutonId);
		Enclos enclos = Enclos.findById(enclosId);
		
		if(mouton == null || enclos == null) return Response.status(Status.NOT_FOUND).build();
		
		mouton.enclos = enclos;
		enclos.moutons.add(mouton);
		
		return Response.ok().build();
	}
	
	@DELETE
	@Path("/{moutonId}/enclos")
	@Transactional
	public Response removeMoutonFromEnclos(@PathParam("moutonId") Long moutonId) {
		Mouton mouton = Mouton.findById(moutonId);
		if(mouton == null) return Response.status(Status.NOT_FOUND).build();
		if(mouton.enclos == null) return Response.noContent().build();
		
		mouton.enclos = null;
		
		return Response.noContent().build();
	}
	
	
	@Inject
	PatouMapper patouMapper;
	
	
	@GET
	@Path("/{moutonId}/patous")
	public Response getPatousByMouton(@PathParam("moutonId") Long moutonId) {
		Mouton mouton = Mouton.findById(moutonId);
		if(mouton == null) return Response.status(Status.NOT_FOUND).build();
		
		List<PatouResponseDTO> result = mouton.patous.stream().map(patouMapper :: toResponseDTO).toList();
		
		return Response.ok(result).build();
	}
	
	
	@PUT
	@Path("/{moutonId}/patous/{patouId}")
	@Transactional
	public Response associatePatousMouton(@PathParam("moutonId") Long moutonId,
										@PathParam("patouId") Long patouId) {
		Mouton mouton = Mouton.findById(moutonId);
		Patou patou = Patou.findById(patouId);
		
		if(mouton == null || patou == null) return Response.status(Status.NOT_FOUND).build();
		
		if(!mouton.patous.contains(patou)) {
			mouton.patous.add(patou);
			patou.moutons.add(mouton);
		}
		
		return Response.ok().build();
	}
	
	@DELETE
	@Path("/{moutonId}/patous/{patouId}")
	@Transactional
	public Response removeMoutonFromEnclos(@PathParam("moutonId") Long moutonId,
										   @PathParam("patouId") Long patouId) {
		Mouton mouton = Mouton.findById(moutonId);
		Patou patou = Patou.findById(patouId);
		
		if(mouton == null || patou == null) return Response.status(Status.NOT_FOUND).build();
		
		mouton.patous.remove(patou);
		patou.moutons.remove(mouton);
		
		return Response.noContent().build();
	}
	
	
}