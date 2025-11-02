package it.attilioborri.devtest;

import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/libri")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class LibroResource {

    @GET
    public List<Libro> getAllLibri() {
        return Libro.listAll();
    }

    @GET
    @Path("/{id}")
    public Libro getLibro(@PathParam("id") Long id) {
        return Libro.findById(id);
    }

    @POST
    @Transactional
    public Libro createLibro(Libro libro) {
        libro.persist();
        return libro;
    }

    @PUT
    @Path("/{id}")
    @Transactional
    public Libro updateLibro(@PathParam("id") Long id, Libro libroAggiornato) {
        Libro libro = Libro.findById(id);
        if (libro != null) {
            libro.titolo = libroAggiornato.titolo;
            libro.editore = libroAggiornato.editore;
            libro.autore = libroAggiornato.autore;
        }
        return libro;
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public void deleteLibro(@PathParam("id") Long id) {
        Libro.deleteById(id);
    }
}