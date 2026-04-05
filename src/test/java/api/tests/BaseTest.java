package api.tests;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;

public class BaseTest {

  private static final String BASE_URL = "https://jsonplaceholder.typicode.com";

  @BeforeAll
  static void setUp() {
    RestAssured.baseURI = BASE_URL;
  }
}

