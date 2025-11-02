package it.attilioborri.devtest;

import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/autori")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AutoreResource {

    @GET
    public List<Autore> getAllAutori() {
        return Autore.listAll();
    }

    @GET
    @Path("/{id}")
    public Autore getAutore(@PathParam("id") Long id) {
        return Autore.findById(id);
    }

    @POST
    @Transactional
    public Autore createAutore(Autore autore) {
        autore.persist();
        return autore;
    }

    @PUT
    @Path("/{id}")
    @Transactional
    public Autore updateAutore(@PathParam("id") Long id, Autore autoreAggiornato) {
        Autore autore = Autore.findById(id);
        if (autore != null) {
            autore.nome = autoreAggiornato.nome;
            autore.cognome = autoreAggiornato.cognome;
        }
        return autore;
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public void deleteAutore(@PathParam("id") Long id) {
        Autore.deleteById(id);
    }
}