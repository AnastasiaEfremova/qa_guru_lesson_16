package tests.specs;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static io.restassured.RestAssured.with;
import static io.restassured.http.ContentType.JSON;
import static tests.helpers.CustomAllureListener.withCustomTemplates;

public class BaseSpecification {

    private static final String HEADER_NAME = "x-api-key";
    private static final String HEADER_VALUE = "reqres-free-v1";
    private static final String BASE_URI = "https://reqres.in";

    public static RequestSpecification requestSpecification = with()
            .filter(withCustomTemplates())
            .header(HEADER_NAME, HEADER_VALUE)
            .log().uri()
            .log().body()
            .log().headers()
            .contentType(JSON)
            .baseUri(BASE_URI);

    public static ResponseSpecification responseSpecification = new ResponseSpecBuilder()
            .log(LogDetail.STATUS)
            .log(LogDetail.BODY)
            .build();

}
