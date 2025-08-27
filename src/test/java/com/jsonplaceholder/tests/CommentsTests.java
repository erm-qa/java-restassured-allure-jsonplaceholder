package com.jsonplaceholder.tests;

import com.jsonplaceholder.api.JsonPlaceholderApiClient;
import com.jsonplaceholder.models.Comment;
import com.jsonplaceholder.utils.ResponseValidator;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import org.testng.Assert;

@Feature("Комментарии")
public class CommentsTests {

    @Test
    @Story("Получить все комментарии")
    @Description("Test retrieving all comments")
    @Severity(SeverityLevel.NORMAL)
    public void testGetAllComments() {
        Response response = JsonPlaceholderApiClient.getAllComments();

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateContentTypeJson(response);

        Comment[] comments = response.as(Comment[].class);
        Assert.assertTrue(comments.length > 0, "Комментарии отсутствуют");
        Assert.assertNotNull(comments[0].getName(), "В комментарии не указано имя");
        Assert.assertNotNull(comments[0].getEmail(), "В комментарии не указан email");
    }

    @Test
    @Story("Получить комментарий по ID")
    @Severity(SeverityLevel.NORMAL)
    public void testGetCommentById() {
        Response response = JsonPlaceholderApiClient.getCommentById(1);

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateContentTypeJson(response);

        Comment comment = response.as(Comment.class);
        Assert.assertEquals(comment.getId().intValue(), 1);
        Assert.assertNotNull(comment.getName());
        Assert.assertNotNull(comment.getEmail());
        Assert.assertNotNull(comment.getBody());
    }

    @Test
    @Story("Получить комментарии по post ID")
    @Severity(SeverityLevel.NORMAL)
    public void testGetCommentsByPostId() {
        Response response = JsonPlaceholderApiClient.getCommentsByPostId(1);

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateContentTypeJson(response);

        Comment[] comments = response.as(Comment[].class);
        Assert.assertTrue(comments.length > 0, "Комментарии отсутствуют");
        for (Comment comment : comments) {
            Assert.assertEquals(comment.getPostId().intValue(), 1);
        }
    }

    @Test
    @Story("Получить несуществующий комментарий")
    @Severity(SeverityLevel.MINOR)
    public void testGetNonExistentComment() {
        Response response = JsonPlaceholderApiClient.getCommentById(9999);

        ResponseValidator.validateStatusCode(response, 404);
    }
}