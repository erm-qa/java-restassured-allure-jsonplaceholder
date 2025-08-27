package com.jsonplaceholder.tests;

import com.jsonplaceholder.api.JsonPlaceholderApiClient;
import com.jsonplaceholder.models.Photo;
import com.jsonplaceholder.utils.ResponseValidator;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import org.testng.Assert;

@Feature("Фотографии")
public class PhotosTests {

    @Test
    @Story("Получить все фотографии")
    @Severity(SeverityLevel.NORMAL)
    public void testGetAllPhotos() {
        Response response = JsonPlaceholderApiClient.getAllPhotos();

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateContentTypeJson(response);

        Photo[] photos = response.as(Photo[].class);
        Assert.assertTrue(photos.length > 0, "Фотографии отсутствуют");
        Assert.assertNotNull(photos[0].getTitle(), "У фотографии не указан заголовок");
        Assert.assertNotNull(photos[0].getUrl(), "У фотографии не указан URL");
    }

    @Test
    @Story("Получить фотографию по ID")
    @Severity(SeverityLevel.NORMAL)
    public void testGetPhotoById() {
        Response response = JsonPlaceholderApiClient.getPhotoById(1);

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateContentTypeJson(response);

        Photo photo = response.as(Photo.class);
        Assert.assertEquals(photo.getId().intValue(), 1);
        Assert.assertNotNull(photo.getTitle());
        Assert.assertNotNull(photo.getUrl());
        Assert.assertNotNull(photo.getThumbnailUrl());
    }

    @Test
    @Story("Получить фотографии по album ID")
    @Description("Test retrieving photos by album ID")
    @Severity(SeverityLevel.NORMAL)
    public void testGetPhotosByAlbumId() {
        Response response = JsonPlaceholderApiClient.getPhotosByAlbumId(1);

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateContentTypeJson(response);

        Photo[] photos = response.as(Photo[].class);
        Assert.assertTrue(photos.length > 0, "Фотографии отсутствуют");
        for (Photo photo : photos) {
            Assert.assertEquals(photo.getAlbumId().intValue(), 1);
        }
    }

    @Test
    @Story("Получить несуществующую фотографию")
    @Severity(SeverityLevel.MINOR)
    public void testGetNonExistentPhoto() {
        Response response = JsonPlaceholderApiClient.getPhotoById(9999);

        ResponseValidator.validateStatusCode(response, 404);
    }
}