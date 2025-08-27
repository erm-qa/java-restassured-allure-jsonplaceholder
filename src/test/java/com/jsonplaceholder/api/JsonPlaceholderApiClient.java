package com.jsonplaceholder.api;

import com.jsonplaceholder.utils.TestConfig;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class JsonPlaceholderApiClient {

    static {
        RestAssured.baseURI = TestConfig.getBaseUrl();
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    private static RequestSpecification getRequest() {
        return given()
                .filter(new AllureRestAssured())
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON);
    }

    // Posts endpoints
    public static Response getAllPosts() {
        return getRequest().when().get("/posts");
    }

    public static Response getPostById(Integer id) {
        return getRequest().pathParam("id", id).when().get("/posts/{id}");
    }

    public static Response getPostsByUserId(Integer userId) {
        return getRequest().queryParam("userId", userId).when().get("/posts");
    }

    public static Response createPost(Object post) {
        return getRequest().body(post).when().post("/posts");
    }

    public static Response updatePost(Integer id, Object post) {
        return getRequest().pathParam("id", id).body(post).when().put("/posts/{id}");
    }

    public static Response patchPost(Integer id, Object post) {
        return getRequest().pathParam("id", id).body(post).when().patch("/posts/{id}");
    }

    public static Response deletePost(Integer id) {
        return getRequest().pathParam("id", id).when().delete("/posts/{id}");
    }

    // Comments endpoints
    public static Response getCommentsByPostId(Integer postId) {
        return getRequest().pathParam("postId", postId).when().get("/posts/{postId}/comments");
    }

    public static Response getAllComments() {
        return getRequest().when().get("/comments");
    }

    public static Response getCommentById(Integer id) {
        return getRequest().pathParam("id", id).when().get("/comments/{id}");
    }

    // Albums endpoints
    public static Response getAllAlbums() {
        return getRequest().when().get("/albums");
    }

    public static Response getAlbumById(Integer id) {
        return getRequest().pathParam("id", id).when().get("/albums/{id}");
    }

    public static Response getAlbumsByUserId(Integer userId) {
        return getRequest().queryParam("userId", userId).when().get("/albums");
    }

    public static Response createAlbum(Object album) {
        return getRequest().body(album).when().post("/albums");
    }

    // Photos endpoints
    public static Response getAllPhotos() {
        return getRequest().when().get("/photos");
    }

    public static Response getPhotoById(Integer id) {
        return getRequest().pathParam("id", id).when().get("/photos/{id}");
    }

    public static Response getPhotosByAlbumId(Integer albumId) {
        return getRequest().queryParam("albumId", albumId).when().get("/photos");
    }

    // Todos endpoints
    public static Response getAllTodos() {
        return getRequest().when().get("/todos");
    }

    public static Response getTodoById(Integer id) {
        return getRequest().pathParam("id", id).when().get("/todos/{id}");
    }

    public static Response getTodosByUserId(Integer userId) {
        return getRequest().queryParam("userId", userId).when().get("/todos");
    }

    public static Response createTodo(Object todo) {
        return getRequest().body(todo).when().post("/todos");
    }

    // Users endpoints
    public static Response getAllUsers() {
        return getRequest().when().get("/users");
    }

    public static Response getUserById(Integer id) {
        return getRequest().pathParam("id", id).when().get("/users/{id}");
    }

    public static Response createUser(Object user) {
        return getRequest().body(user).when().post("/users");
    }

    public static Response updateUser(Integer id, Object user) {
        return getRequest().pathParam("id", id).body(user).when().put("/users/{id}");
    }

    public static Response deleteUser(Integer id) {
        return getRequest().pathParam("id", id).when().delete("/users/{id}");
    }
}