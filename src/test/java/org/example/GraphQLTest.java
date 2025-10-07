package org.example;


import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

/**
 * Unit test for simple App.
 */
public class GraphQLTest {
    @Test
    public void queryAutomation()
    {
        Response res  = given()
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .body("{\"query\":\"query{\\n  \\n  location(locationId : 24991)\\n    {\\n    name\\n    dimension\\n  }\\n    \\n  }\\n  \\n \\n  \",\"variables\":null}")
                .log().all()
                .when()
                .post("https://rahulshettyacademy.com/gq/graphql")
                .then()
                .log().all()
                .statusCode(200)
                .and()
                .log().all()
                .extract().response();
        JsonPath jsonPath = res.jsonPath();
        Assert.assertEquals(jsonPath.getString("data.location.name"), "India");
    }

    @Test
    public void mutationAutomation()
    {
        Response res  = given()
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .body("{\"query\":\"  mutation{\\n  \\n  createCharacter(character : {name: \\\"Ranjita\\\", type : \\\"mammal\\\", status : \\\"working\\\", species : \\\"human\\\", gender: \\\"female\\\", image : \\\"none\\\", originId: 24988, locationId : 24988 })\\n    {\\n    id\\n  }\\n  \\n  createLocation(location:{name:\\\"India\\\", type:\\\"geo\\\", dimension:\\\"233,455\\\"})\\n  {\\n    id\\n  }\\n  \\n}\\n \\n  \",\"variables\":null}")
                .log().all()
                .when()
                .post("https://rahulshettyacademy.com/gq/graphql")
                .then()
                .log().all()
                .statusCode(200)
                .and()
                .log().all()
                .extract().response();
        JsonPath jsonPath = res.jsonPath();
        Assert.assertNotNull(jsonPath.getString("data.createCharacter.id"));
        Assert.assertNotNull(jsonPath.getString("data.createLocation.id"));
    }

}
