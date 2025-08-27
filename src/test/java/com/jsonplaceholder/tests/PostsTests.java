package com.jsonplaceholder.tests;

import com.jsonplaceholder.api.JsonPlaceholderApiClient;
import com.jsonplaceholder.models.Post;
import com.jsonplaceholder.utils.ResponseValidator;
import com.jsonplaceholder.utils.TestDataGenerator;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import org.testng.Assert;

@Feature("Публикации")
public class PostsTests {

    @Test
    @Story("Получить все публикации")
    @Severity(SeverityLevel.CRITICAL)
    public void testGetAllPosts() {
        Response response = JsonPlaceholderApiClient.getAllPosts();

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateContentTypeJson(response);

        Post[] posts = response.as(Post[].class);
        Assert.assertTrue(posts.length > 0, "Публикации отсутствуют");
        Assert.assertNotNull(posts[0].getTitle(), "У публикации не указан заголовок");
        Assert.assertNotNull(posts[0].getBody(), "У публикации нет описания");
    }

    @Test
    @Story("Получить публикацию по ID")
    @Severity(SeverityLevel.CRITICAL)
    public void testGetPostById() {
        Response response = JsonPlaceholderApiClient.getPostById(1);

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateContentTypeJson(response);

        Post post = response.as(Post.class);
        Assert.assertEquals(post.getId().intValue(), 1);
        Assert.assertNotNull(post.getTitle());
        Assert.assertNotNull(post.getBody());
    }

    @Test
    @Story("Получить публикацию по user ID")
    @Severity(SeverityLevel.NORMAL)
    public void testGetPostsByUserId() {
        Response response = JsonPlaceholderApiClient.getPostsByUserId(1);

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateContentTypeJson(response);

        Post[] posts = response.as(Post[].class);
        Assert.assertTrue(posts.length > 0, "У пользователя нет публикаций");
        for (Post post : posts) {
            Assert.assertEquals(post.getUserId().intValue(), 1);
        }
    }

    @Test
    @Story("Создать публикацию")
    @Severity(SeverityLevel.CRITICAL)
    public void testCreatePost() {
        Post newPost = TestDataGenerator.createTestPost(1);

        Response response = JsonPlaceholderApiClient.createPost(newPost);

        ResponseValidator.validateStatusCode(response, 201);
        ResponseValidator.validateContentTypeJson(response);

        Post createdPost = response.as(Post.class);
        Assert.assertNotNull(createdPost.getId());
        Assert.assertEquals(createdPost.getUserId(), newPost.getUserId());
        Assert.assertEquals(createdPost.getTitle(), newPost.getTitle());
        Assert.assertEquals(createdPost.getBody(), newPost.getBody());
    }

    @Test
    @Story("Обновить публикацию через put")
    @Severity(SeverityLevel.NORMAL)
    public void testUpdatePost() {
        Post updatedPost = TestDataGenerator.createTestPost(1);
        updatedPost.setId(1);
        updatedPost.setTitle("Обновленый заголовок");
        updatedPost.setBody("Обновленый текст описания");

        Response response = JsonPlaceholderApiClient.updatePost(1, updatedPost);

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateContentTypeJson(response);

        Post resultPost = response.as(Post.class);
        Assert.assertEquals(resultPost.getId().intValue(), 1);
        Assert.assertEquals(resultPost.getTitle(), "Обновленый заголовок");
        Assert.assertEquals(resultPost.getBody(), "Обновленый текст описания");
    }

    @Test
    @Story("Обновить публикацию через patch")
    @Severity(SeverityLevel.NORMAL)
    public void testPatchPost() {
        String patchData = "{\"title\": \"Обновленый заголовок\"}";

        Response response = JsonPlaceholderApiClient.patchPost(1, patchData);

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateContentTypeJson(response);

        Post resultPost = response.as(Post.class);
        Assert.assertEquals(resultPost.getId().intValue(), 1);
        Assert.assertEquals(resultPost.getTitle(), "Обновленый заголовок");
    }

    @Test
    @Story("Удалить публикацию")
    @Severity(SeverityLevel.CRITICAL)
    public void testDeletePost() {
        Response response = JsonPlaceholderApiClient.deletePost(1);

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateContentTypeJson(response);
    }

    @Test
    @Story("Получить несуществующую публикацию")
    @Severity(SeverityLevel.MINOR)
    public void testGetNonExistentPost() {
        Response response = JsonPlaceholderApiClient.getPostById(9999);

        ResponseValidator.validateStatusCode(response, 404);
    }
}