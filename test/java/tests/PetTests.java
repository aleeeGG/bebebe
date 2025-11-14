package tests;

import io.restassured.http.ContentType;
import models.Pet;
import models.Category;
import models.Tag;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

import static io.restassured.RestAssured.given;

public class PetTests {

    @Test
    public void createPetTest() {
        Pet pet = new Pet();
        pet.setId(1001L);
        Category cat = new Category();
        cat.setId(1L);
        cat.setName("Dogs");
        pet.setCategory(cat);
        pet.setName("Sharik");
        pet.setPhotoUrls(List.of("url1", "url2"));
        Tag tag = new Tag();
        tag.setId(1L);
        tag.setName("tag1");
        pet.setTags(List.of(tag));
        pet.setStatus("available");

        Pet createdPet = given()
                .contentType(ContentType.JSON)
                .body(pet)
                .post("https://petstore.swagger.io/v2/pet")
                .then()
                .statusCode(200)
                .extract()
                .as(Pet.class);

        Assert.assertEquals(createdPet.getName(), pet.getName());
    }
}
