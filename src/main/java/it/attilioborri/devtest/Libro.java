package it.attilioborri.devtest;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import java.util.List;

@Entity
public class Libro extends PanacheEntity {

    public String titolo;
    public String editore;

    @ManyToOne
    @JoinColumn(name = "autore_id")
    public Autore autore;

    // Costruttore vuoto (richiesto da JPA)
    public Libro() {
    }

    // Costruttore di utilità
    public Libro(String titolo, String editore, Autore autore) {
        this.titolo = titolo;
        this.editore = editore;
        this.autore = autore;
    }

    // Metodi di ricerca personalizzati
    public static List<Libro> findByTitolo(String titolo) {
        return list("titolo", titolo);
    }

    public static List<Libro> findByAutore(Autore autore) {
        return list("autore", autore);
    }

    public static List<Libro> findByEditore(String editore) {
        return list("editore", editore);
    }
}