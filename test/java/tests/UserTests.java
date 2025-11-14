мpackage tests;

import io.restassured.http.ContentType;
import models.User;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class UserTests {

    @Test
    public void createUserTest() {
        User user = new User();
        user.setUsername("vlad123");
        user.setFirstName("Vlad");
        user.setLastName("T");
        user.setEmail("vlad@mail.com");
        user.setPassword("12345");
        user.setPhone("123456789");
        user.setUserStatus(1);

        User createdUser =
                given()
                        .contentType("application/json")
                        .body(user)
                        .when()
                        .post("/user")
                        .then()
                        .statusCode(200)
                        .extract().as(User.class);

        Assert.assertEquals(createdUser.getUsername(), "vlad123");
    }

}
