package api.client;

import static io.restassured.RestAssured.given;

import io.restassured.response.Response;

public class UserClient {

  public Response getUsers() {
    return given()
//        .contentType("application/json")
        .when()
        .get("/users");
  }
}
