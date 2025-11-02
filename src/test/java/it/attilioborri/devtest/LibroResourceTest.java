package it.attilioborri.devtest;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.Matchers.hasSize;

@QuarkusTest
class LibroResourceTest {

    @Test
    void testGetAllLibri() {
        // Verifica che ci siano 4 libri da import.sql
        given()
                .when().get("/libri")
                .then()
                .statusCode(200)
                .body("$", hasSize(4));
    }

    @Test
    void testGetLibroById() {
        given()
                .when().get("/libri/1")
                .then()
                .statusCode(200)
                .body("titolo", is("I Promessi Sposi"))
                .body("editore", is("Mondadori"))
                .body("autore.cognome", is("Manzoni"));
    }

    @Test
    void testCreateLibro() {
        given()
                .contentType("application/json")
                .body("{\"titolo\":\"Il Nome della Rosa\",\"editore\":\"Bompiani\",\"autore\":{\"id\":1}}")
                .when().post("/libri")
                .then()
                .statusCode(200)
                .body("titolo", is("Il Nome della Rosa"));
    }
}