package com.jsonplaceholder.tests;

import com.jsonplaceholder.api.JsonPlaceholderApiClient;
import com.jsonplaceholder.models.User;
import com.jsonplaceholder.utils.ResponseValidator;
import com.jsonplaceholder.utils.TestDataGenerator;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import org.testng.Assert;

@Feature("Пользователи")
public class UsersTests {

    @Test
    @Story("Получить всех пользователей")
    @Severity(SeverityLevel.CRITICAL)
    public void testGetAllUsers() {
        Response response = JsonPlaceholderApiClient.getAllUsers();

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateContentTypeJson(response);

        User[] users = response.as(User[].class);
        Assert.assertTrue(users.length > 0, "Пользователи отсутствуют");
        Assert.assertNotNull(users[0].getName(), "Отсутствует имя пльзователя");
        Assert.assertNotNull(users[0].getEmail(), "Отсутствует email пльзователя");
    }

    @Test
    @Story("Получить пользователя по ID")
    @Severity(SeverityLevel.CRITICAL)
    public void testGetUserById() {
        Response response = JsonPlaceholderApiClient.getUserById(1);

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateContentTypeJson(response);

        User user = response.as(User.class);
        Assert.assertEquals(user.getId().intValue(), 1);
        Assert.assertNotNull(user.getName());
        Assert.assertNotNull(user.getEmail());
        Assert.assertNotNull(user.getAddress());
        Assert.assertNotNull(user.getCompany());
    }

    @Test
    @Story("Создать нового пользователя")
    @Severity(SeverityLevel.NORMAL)
    public void testCreateUser() {
        User newUser = TestDataGenerator.createTestUser();

        Response response = JsonPlaceholderApiClient.createUser(newUser);

        ResponseValidator.validateStatusCode(response, 201);
        ResponseValidator.validateContentTypeJson(response);

        User createdUser = response.as(User.class);
        Assert.assertNotNull(createdUser.getId());
        Assert.assertEquals(createdUser.getName(), newUser.getName());
        Assert.assertEquals(createdUser.getEmail(), newUser.getEmail());
    }

    @Test
    @Story("Обновить пользователя")
    @Severity(SeverityLevel.NORMAL)
    public void testUpdateUser() {
        User updatedUser = TestDataGenerator.createTestUser();
        updatedUser.setId(1);
        updatedUser.setName("Новое имя");
        updatedUser.setEmail("updated@example.com");

        Response response = JsonPlaceholderApiClient.updateUser(1, updatedUser);

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateContentTypeJson(response);

        User resultUser = response.as(User.class);
        Assert.assertEquals(resultUser.getId().intValue(), 1);
        Assert.assertEquals(resultUser.getName(), "Новое имя");
        Assert.assertEquals(resultUser.getEmail(), "updated@example.com");
    }

    @Test
    @Story("Удалить пользователя")
    @Severity(SeverityLevel.CRITICAL)
    public void testDeleteUser() {
        Response response = JsonPlaceholderApiClient.deleteUser(1);

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateContentTypeJson(response);
    }

    @Test
    @Story("Получить несуществующего пользователя")
    @Severity(SeverityLevel.MINOR)
    public void testGetNonExistentUser() {
        Response response = JsonPlaceholderApiClient.getUserById(9999);

        ResponseValidator.validateStatusCode(response, 404);
    }
}