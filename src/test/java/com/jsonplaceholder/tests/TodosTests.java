package com.jsonplaceholder.tests;

import com.jsonplaceholder.api.JsonPlaceholderApiClient;
import com.jsonplaceholder.models.Todo;
import com.jsonplaceholder.utils.ResponseValidator;
import com.jsonplaceholder.utils.TestDataGenerator;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import org.testng.Assert;

@Feature("Задачи")
public class TodosTests {

    @Test
    @Story("Получить все задачи")
    @Severity(SeverityLevel.NORMAL)
    public void testGetAllTodos() {
        Response response = JsonPlaceholderApiClient.getAllTodos();

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateContentTypeJson(response);

        Todo[] todos = response.as(Todo[].class);
        Assert.assertTrue(todos.length > 0, "Задачи отсутствуют");
        Assert.assertNotNull(todos[0].getTitle(), "У задача не указан заголовок");
        Assert.assertNotNull(todos[0].getCompleted(), "Задача должна не имеет статус completed");
    }

    @Test
    @Story("Получить задачу по ID")
    @Severity(SeverityLevel.NORMAL)
    public void testGetTodoById() {
        Response response = JsonPlaceholderApiClient.getTodoById(1);

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateContentTypeJson(response);

        Todo todo = response.as(Todo.class);
        Assert.assertEquals(todo.getId().intValue(), 1);
        Assert.assertNotNull(todo.getTitle());
        Assert.assertNotNull(todo.getCompleted());
    }

    @Test
    @Story("Получить задачи пользователя")
    @Severity(SeverityLevel.NORMAL)
    public void testGetTodosByUserId() {
        Response response = JsonPlaceholderApiClient.getTodosByUserId(1);

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateContentTypeJson(response);

        Todo[] todos = response.as(Todo[].class);
        Assert.assertTrue(todos.length > 0, "Задачи отсутствуют");
        for (Todo todo : todos) {
            Assert.assertEquals(todo.getUserId().intValue(), 1);
        }
    }

    @Test
    @Story("Создать новую задачу")
    @Severity(SeverityLevel.NORMAL)
    public void testCreateTodo() {
        Todo newTodo = TestDataGenerator.createTestTodo(1);

        Response response = JsonPlaceholderApiClient.createTodo(newTodo);

        ResponseValidator.validateStatusCode(response, 201);
        ResponseValidator.validateContentTypeJson(response);

        Todo createdTodo = response.as(Todo.class);
        Assert.assertNotNull(createdTodo.getId());
        Assert.assertEquals(createdTodo.getUserId(), newTodo.getUserId());
        Assert.assertEquals(createdTodo.getTitle(), newTodo.getTitle());
        Assert.assertEquals(createdTodo.getCompleted(), newTodo.getCompleted());
    }

    @Test
    @Story("Получить несуществующую задачу")
    @Severity(SeverityLevel.MINOR)
    public void testGetNonExistentTodo() {
        Response response = JsonPlaceholderApiClient.getTodoById(9999);

        ResponseValidator.validateStatusCode(response, 404);
    }
}