package api.tests;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.instanceOf;

import api.client.UserClient;
import org.junit.jupiter.api.Test;

public class UserApiTests extends BaseTest {

  private static final String EXPECTED_CONTENT_TYPE = "application/json; charset=utf-8";
  UserClient userClient = new UserClient();

  @Test
  public void verifyStatusCode() {
    userClient.getUsers()
        .then()
        .assertThat()
        .statusCode(200);
  }

  @Test
  public void verifyHeader() {
    userClient.getUsers()
        .then()
        .assertThat()
        .header("Content-Type", EXPECTED_CONTENT_TYPE);
  }

  @Test
  public void verifyBody() {
    userClient.getUsers()
        .then()
        .assertThat()
        .body("$", hasSize(10))
        .body("$", instanceOf(java.util.List.class));
  }
}