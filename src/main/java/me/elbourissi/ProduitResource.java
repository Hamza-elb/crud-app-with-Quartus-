package me.elbourissi;

import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/produits")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProduitResource {

    @POST
    @Transactional
    public Response create(Produit produit) {
	produit.persist();
	return Response.status(Response.Status.CREATED).entity(produit).build();
    }

    // READ All
    @GET
    public List<Produit> getAll() {
	return Produit.listAll();
    }

    // READ by ID
    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") Long id) {
	Produit produit = Produit.findById(id);
	if (produit != null) {
	    return Response.ok(produit).build();
	}
	return Response.status(Response.Status.NOT_FOUND).build();
    }

    // UPDATE
    @PUT
    @Path("/{id}")
    @Transactional
    public Response update(@PathParam("id") Long id, Produit produit) {
	Produit entity = Produit.findById(id);
	if (entity != null) {
	    entity.nom = produit.nom;
	    entity.prix = produit.prix;
	    entity.stock = produit.stock;
	    return Response.ok(entity).build();
	}
	return Response.status(Response.Status.NOT_FOUND).build();
    }

    // DELETE
    @DELETE
    @Path("/{id}")
    @Transactional
    public Response delete(@PathParam("id") Long id) {
	if (Produit.deleteById(id)) {
	    return Response.status(Response.Status.NO_CONTENT).build();
	}
	return Response.status(Response.Status.NOT_FOUND).build();
    }

    // Bonus: Méthode pour initialiser la base de données
    @POST
    @Path("/init")
    @Transactional
    public Response init() {
	// Supprime tous les produits existants
	Produit.deleteAll();

	// Ajoute quelques produits
	Produit p1 = new Produit();
	p1.nom = "Ordinateur Portable";
	p1.prix = 1200.50;
	p1.stock = 5;
	p1.persist();

	Produit p2 = new Produit();
	p2.nom = "Souris Sans Fil";
	p2.prix = 25.99;
	p2.stock = 50;
	p2.persist();

	return Response.ok("Base de données initialisée").build();
    }
}
