package qtriptest.APITests;
import io.restassured.http.ContentType;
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
import java.util.UUID;



public class testCase_API_01 {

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

        RestAssured.basePath = "/api/v1/login";
        jsonObj.put("email", email);
        jsonObj.put("password", password);
        http = RestAssured.given().header("Content-Type", "application/json").body(jsonObj.toString());
        resp = http.when().post();
        System.out.println(resp.asPrettyString());
        System.out.println("TOKEN : \n"+resp.jsonPath().getString("data.token"));
        Assert.assertEquals(resp.getStatusCode(), 201);
        Assert.assertTrue(resp.jsonPath().getBoolean("success"));
        Assert.assertNotNull(resp.jsonPath().getString("data.token"));
        Assert.assertNotNull(resp.jsonPath().getString("data.id"));

    }
    
   
}
