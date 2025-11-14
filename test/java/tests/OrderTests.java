package tests;

import io.restassured.http.ContentType;
import models.Order;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class OrderTests {

    @Test
    public void createOrderTest() {
        Order order = new Order();
        order.setId(5001L);
        order.setPetId(1001L);
        order.setQuantity(2);
        order.setShipDate("2025-11-14T22:00:00.000Z");
        order.setStatus("placed");
        order.setComplete(true);

        Order createdOrder = given()
                .contentType(ContentType.JSON)
                .body(order)
                .post("https://petstore.swagger.io/v2/store/order")
                .then()
                .statusCode(200)
                .extract()
                .as(Order.class);

        Assert.assertEquals(createdOrder.getId(), order.getId());
    }
}
