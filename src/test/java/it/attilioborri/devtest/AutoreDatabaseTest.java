package it.attilioborri.devtest;

import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@QuarkusTest
class AutoreDatabaseTest {

    @Inject
    EntityManager em;


    @Test
    @Transactional
    void testCreateAndPersistAutore() {
        Libro.deleteAll();
        Autore.deleteAll();

        Autore eco = new Autore("Umberto", "Eco");
        eco.persist();

        Autore trovato = Autore.findById(eco.id);
        assertNotNull(trovato);
        assertEquals("Umberto", trovato.nome);
    }

    @Test
    void testAutoriFromImportSql() {
        // Verifica che i dati da import.sql siano stati caricati
        List<Autore> autori = Autore.listAll();
        assertEquals(3, autori.size());

        Autore manzoni = Autore.findById(1L);
        assertNotNull(manzoni);
        assertEquals("Alessandro", manzoni.nome);
        assertEquals("Manzoni", manzoni.cognome);
    }

    @Test
    void testLibriFromImportSql() {
        List<Libro> libri = Libro.listAll();
        assertEquals(4, libri.size());

        Libro promessiSposi = Libro.findById(1L);
        assertNotNull(promessiSposi);
        assertEquals("I Promessi Sposi", promessiSposi.titolo);
        assertEquals("Mondadori", promessiSposi.editore);
        assertEquals("Manzoni", promessiSposi.autore.cognome);
    }


}