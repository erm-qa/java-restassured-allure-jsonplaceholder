package com.jsonplaceholder.utils;

import com.jsonplaceholder.models.*;

public class TestDataGenerator {

    public static Post createTestPost(Integer userId) {
        Post post = new Post();
        post.setUserId(userId);
        post.setTitle("Публикация" + System.currentTimeMillis());
        post.setBody("Тестовая публикация для тестирования API.");
        return post;
    }

    public static Comment createTestComment(Integer postId) {
        Comment comment = new Comment();
        comment.setPostId(postId);
        comment.setName("Пользователь");
        comment.setEmail("testuser@example.com");
        comment.setBody("Тестовый комментарий для тестирования API.");
        return comment;
    }

    public static Album createTestAlbum(Integer userId) {
        Album album = new Album();
        album.setUserId(userId);
        album.setTitle("Альбом" + System.currentTimeMillis());
        return album;
    }

    public static Photo createTestPhoto(Integer albumId) {
        Photo photo = new Photo();
        photo.setAlbumId(albumId);
        photo.setTitle("Фотография" + System.currentTimeMillis());
        photo.setUrl("https://via.placeholder.com/600/92c952");
        photo.setThumbnailUrl("https://via.placeholder.com/150/92c952");
        return photo;
    }

    public static Todo createTestTodo(Integer userId) {
        Todo todo = new Todo();
        todo.setUserId(userId);
        todo.setTitle("Задача" + System.currentTimeMillis());
        todo.setCompleted(false);
        return todo;
    }

    public static User createTestUser() {
        User user = new User();
        user.setName("Пользователь");
        user.setUsername("testuser");
        user.setEmail("testuser@example.com");
        user.setPhone("1-770-736-8031 x56442");
        user.setWebsite("testuser.org");

        User.Address address = new User.Address();
        address.setStreet("Улица");
        address.setSuite("Кв. 123");
        address.setCity("Город");
        address.setZipcode("12345-6789");

        User.Address.Geo geo = new User.Address.Geo();
        geo.setLat("-37.3159");
        geo.setLng("81.1496");
        address.setGeo(geo);

        user.setAddress(address);

        User.Company company = new User.Company();
        company.setName("Тестовая компания");
        company.setCatchPhrase("Да пребудет с тобой Сила!");
        company.setBs("Единство. Мудрость. Прогресс.");

        user.setCompany(company);

        return user;
    }
}