package qtriptest.APITests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.UUID;

public class testCase_API_04 {
    String email;
    String password;


    @Test(groups = {"API_Tests"})
    public void testcase01(){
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
        System.out.println(resp.asPrettyString());
        Assert.assertEquals(resp.getStatusCode(), 201);
        Assert.assertTrue(resp.jsonPath().getBoolean("success"));

        resp = http.when().post();
        System.out.println(resp.asPrettyString());
        Assert.assertEquals(resp.getStatusCode(), 400);
        Assert.assertFalse(resp.jsonPath().getBoolean("success"));
        Assert.assertEquals(resp.jsonPath().getString("message"),"Email already exists");

        }

    }

  

