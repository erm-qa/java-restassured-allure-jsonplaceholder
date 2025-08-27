package com.jsonplaceholder.utils;

import io.restassured.response.Response;
import org.testng.Assert;

public class ResponseValidator {

    public static void validateStatusCode(Response response, int expectedStatusCode) {
        Assert.assertEquals(response.getStatusCode(), expectedStatusCode,
                "Неожиданный status code. Ответ: " + response.getBody().asString());
    }

    public static void validateResponseTime(Response response, long maxTime) {
        long responseTime = response.getTime();
        Assert.assertTrue(responseTime <= maxTime,
                "Слишком долгое время отклика: " + responseTime + "мс");
    }

    public static void validateContentTypeJson(Response response) {
        Assert.assertTrue(response.getContentType().contains("json"),
                "Content type должен был быть JSON, но был: " + response.getContentType());
    }
}