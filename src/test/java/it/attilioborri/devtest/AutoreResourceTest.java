package it.attilioborri.devtest;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.Matchers.hasSize;

@QuarkusTest
class AutoreResourceTest {

    @Test
    void testGetAllAutori() {
        // Verifica che ci siano 3 autori da import.sql
        given()
                .when().get("/autori")
                .then()
                .statusCode(200)
                .body("$", hasSize(3));
    }

    @Test
    void testGetAutoreById() {
        given()
                .when().get("/autori/1")
                .then()
                .statusCode(200)
                .body("nome", is("Alessandro"))
                .body("cognome", is("Manzoni"));
    }

    @Test
    void testCreateAutore() {
        given()
                .contentType("application/json")
                .body("{\"nome\":\"Umberto\",\"cognome\":\"Eco\"}")
                .when().post("/autori")
                .then()
                .statusCode(200)
                .body("nome", is("Umberto"))
                .body("cognome", is("Eco"));
    }

    @Test
    void testUpdateAutore() {
        given()
                .contentType("application/json")
                .body("{\"nome\":\"Alessandro\",\"cognome\":\"Manzoni Modificato\"}")
                .when().put("/autori/1")
                .then()
                .statusCode(200)
                .body("cognome", is("Manzoni Modificato"));
    }

    @Test
    void testDeleteAutore() {
        given()
                .when().delete("/autori/1")
                .then()
                .statusCode(204);
    }
}