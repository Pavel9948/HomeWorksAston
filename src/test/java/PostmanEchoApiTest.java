import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.LinkedHashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.*;

public class PostmanEchoApiTest {

    @BeforeAll
    static void setUp() {
        RestAssured.baseURI = "https://postman-echo.com";
    }

    @Test
    void getMethodTest() {
        Response response = given()
                .queryParam("name", "Pavel")
                .queryParam("age", "27")
                .when()
                .get("/get")
                .then()
                .statusCode(200)
                .extract()
                .response();

        JsonPath json = response.jsonPath();

        assertEquals("Pavel", json.getString("args.name"));
        assertEquals("27", json.getString("args.age"));

        String url = json.getString("url");
        assertNotNull(url);
        assertTrue(url.contains("/get"));
        assertTrue(url.contains("name=Pavel"));
        assertTrue(url.contains("age=27"));

        assertNotNull(json.get("headers"));
    }

    @Test
    void postMethodTest() {
        Map<String, Object> requestBody = new LinkedHashMap<>();
        requestBody.put("name", "Pavel");
        requestBody.put("job", "QA");

        Response response = given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post("/post")
                .then()
                .statusCode(200)
                .extract()
                .response();

        JsonPath json = response.jsonPath();

        assertTrue(json.getString("headers.content-type").contains("application/json"));
        assertTrue(json.getString("url").contains("/post"));

        assertEquals("Pavel", json.getString("json.name"));
        assertEquals("QA", json.getString("json.job"));
    }

    @Test
    void putMethodTest() {
        Map<String, Object> requestBody = new LinkedHashMap<>();
        requestBody.put("id", 101);
        requestBody.put("title", "updated title");

        Response response = given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .put("/put")
                .then()
                .statusCode(200)
                .extract()
                .response();

        JsonPath json = response.jsonPath();

        assertTrue(json.getString("headers.content-type").contains("application/json"));
        assertTrue(json.getString("url").contains("/put"));

        assertEquals(101, json.getInt("json.id"));
        assertEquals("updated title", json.getString("json.title"));
    }

    @Test
    void patchMethodTest() {
        Map<String, Object> requestBody = new LinkedHashMap<>();
        requestBody.put("status", "in progress");

        Response response = given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .patch("/patch")
                .then()
                .statusCode(200)
                .extract()
                .response();

        JsonPath json = response.jsonPath();

        assertTrue(json.getString("headers.content-type").contains("application/json"));
        assertTrue(json.getString("url").contains("/patch"));

        assertEquals("in progress", json.getString("json.status"));
    }

    @Test
    void deleteMethodTest() {
        Map<String, Object> requestBody = new LinkedHashMap<>();
        requestBody.put("id", 101);

        Response response = given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .delete("/delete")
                .then()
                .statusCode(200)
                .extract()
                .response();

        JsonPath json = response.jsonPath();

        assertTrue(json.getString("headers.content-type").contains("application/json"));
        assertTrue(json.getString("url").contains("/delete"));

        assertEquals(101, json.getInt("json.id"));
    }

    @Test
    void headersMethodTest() {
        Response response = given()
                .header("my-custom-header", "hello")
                .when()
                .get("/headers")
                .then()
                .statusCode(200)
                .extract()
                .response();

        JsonPath json = response.jsonPath();

        assertEquals("hello", json.getString("headers.my-custom-header"));
    }
}