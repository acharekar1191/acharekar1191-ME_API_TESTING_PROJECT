package qtriptest.APITests;
import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.path.json.JsonPath;
import io.restassured.response.ResponseBody;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.RestAssured;

import java.io.File;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;


public class testCase_API_02 {

    @Test(groups = {"API_Tests"})
    public void testcase02(){
        RestAssured.baseURI = "https://content-qtripdynamic-qa-backend.azurewebsites.net";
        RestAssured.basePath = "/api/v1/cities";

        RequestSpecification http = RestAssured.given().queryParam("q", "beng");
        Response resp = http.request(Method.GET);
        JsonPath jsonPath = new JsonPath(resp.getBody().asString());
        Assert.assertEquals(resp.getStatusCode(), 200);
        //$ takes the list from the root node
        List<HashMap<String,String>> cities = jsonPath.getList("$");
        Assert.assertEquals(cities.size(), 1);
        Assert.assertTrue(cities.get(0).get("description").contains("100+ Places"));
    }

}
