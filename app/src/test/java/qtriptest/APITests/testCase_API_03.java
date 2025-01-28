package qtriptest.APITests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.http.Method;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.JSONObject;
import org.openqa.selenium.json.Json;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;

public class testCase_API_03 {
    String email;
    String password;
    String token;
    String userId;

    @Test(groups = {"API_Tests"})
    public void testcase03(){
        RestAssured.baseURI = "https://content-qtripdynamic-qa-backend.azurewebsites.net";
        RestAssured.basePath = "/api/v1/register";

        JSONObject jsonObj = new JSONObject();
        email = "crio"+ UUID.randomUUID().toString()+"@crio.do";
        password = "crio1191";
        jsonObj.put("email", email);
        jsonObj.put("password", password);
        jsonObj.put("confirmpassword", password);

        RequestSpecification http = RestAssured.given().header("Content-Type", "application/json").body(jsonObj.toString());
        Response resp = http.when().post();
        System.out.println("Resgistration == \n"+resp.asPrettyString());
        Assert.assertEquals(resp.getStatusCode(), 201);
        Assert.assertTrue(resp.jsonPath().getBoolean("success"));

        RestAssured.basePath = "/api/v1/login";
        jsonObj.put("email", email);
        jsonObj.put("password", password);
        http = RestAssured.given().header("Content-Type", "application/json").body(jsonObj.toString());
        resp = http.when().post();
        System.out.println("Login >>> \n"+resp.asPrettyString());
        System.out.println("TOKEN : \n"+resp.jsonPath().getString("data.token"));
        userId = resp.jsonPath().getString("data.id");
        token = resp.jsonPath().getString("data.token");
        Assert.assertEquals(resp.getStatusCode(), 201);

        RestAssured.basePath = "/api/v1/reservations/new";
     
        jsonObj.put("userId", userId);
        jsonObj.put("name", "criov1");
        jsonObj.put("date", "2025-09-09");
        jsonObj.put("person", "1");
        jsonObj.put("adventure", "2447910730");
        http = RestAssured.given().header("Content-Type", "application/json")
        .header("Authorization", "Bearer " + token).body(jsonObj.toString());
        resp = http.when().post();
        System.out.println("Reservations >>>> \n"+resp.asPrettyString());
        Assert.assertEquals(resp.getStatusCode(), 200);
        Assert.assertTrue(resp.jsonPath().getBoolean("success"));

        RestAssured.basePath = "/api/v1/reservations/";
        http = RestAssured.given().header("Authorization", "Bearer " + token).queryParam("id", userId);
        resp = http.request(Method.GET);
        System.out.println("Get Reservations >>> \n" +resp.prettyPrint());
        JsonPath jsonPath = new JsonPath(resp.getBody().asString());
        List<HashMap<String,String>> reservations = jsonPath.getList("$");
        Assert.assertEquals(reservations.size(), 1);
        Assert.assertEquals(resp.getStatusCode(), 200);

    }
}
