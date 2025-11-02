package it.attilioborri.devtest;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import java.util.List;

@Entity
public class Autore extends PanacheEntity {
    public String nome;
    public String cognome;

    public Autore(){}

    public Autore(String nome, String cognome){
        this.nome = nome;
        this.cognome = cognome;
    }

    public static List<Autore> findByCognome(String cognome){
        return Autore.list("cognome", cognome);
    }

    public static Autore findByNomeAndCognome(String nome, String cognome) {
        return find("nome = ?1 and cognome = ?2", nome, cognome).firstResult();
    }
}
