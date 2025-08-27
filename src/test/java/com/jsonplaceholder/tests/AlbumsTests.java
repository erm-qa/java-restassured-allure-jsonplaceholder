package com.jsonplaceholder.tests;

import com.jsonplaceholder.api.JsonPlaceholderApiClient;
import com.jsonplaceholder.models.Album;
import com.jsonplaceholder.utils.ResponseValidator;
import com.jsonplaceholder.utils.TestDataGenerator;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import org.testng.Assert;

@Feature("Альбомы")
public class AlbumsTests {

    @Test
    @Story("Получить все альбомы")
    @Severity(SeverityLevel.NORMAL)
    public void testGetAllAlbums() {
        Response response = JsonPlaceholderApiClient.getAllAlbums();

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateContentTypeJson(response);

        Album[] albums = response.as(Album[].class);
        Assert.assertTrue(albums.length > 0, "Альбомы отсутствуют");
        Assert.assertNotNull(albums[0].getTitle(), "У альбома не указан заголовок(название)");
    }

    @Test
    @Story("Получить альбом по ID")
    @Severity(SeverityLevel.NORMAL)
    public void testGetAlbumById() {
        Response response = JsonPlaceholderApiClient.getAlbumById(1);

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateContentTypeJson(response);

        Album album = response.as(Album.class);
        Assert.assertEquals(album.getId().intValue(), 1);
        Assert.assertNotNull(album.getTitle());
    }

    @Test
    @Story("Получить альбом по user ID")
    @Severity(SeverityLevel.NORMAL)
    public void testGetAlbumsByUserId() {
        Response response = JsonPlaceholderApiClient.getAlbumsByUserId(1);

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateContentTypeJson(response);

        Album[] albums = response.as(Album[].class);
        Assert.assertTrue(albums.length > 0, "Альбомы отсутствуют");
        for (Album album : albums) {
            Assert.assertEquals(album.getUserId().intValue(), 1);
        }
    }

    @Test
    @Story("Создать новый альбом")
    @Severity(SeverityLevel.NORMAL)
    public void testCreateAlbum() {
        Album newAlbum = TestDataGenerator.createTestAlbum(1);

        Response response = JsonPlaceholderApiClient.createAlbum(newAlbum);

        ResponseValidator.validateStatusCode(response, 201);
        ResponseValidator.validateContentTypeJson(response);

        Album createdAlbum = response.as(Album.class);
        Assert.assertNotNull(createdAlbum.getId());
        Assert.assertEquals(createdAlbum.getUserId(), newAlbum.getUserId());
        Assert.assertEquals(createdAlbum.getTitle(), newAlbum.getTitle());
    }

    @Test
    @Story("Получить несуществующий альбом")
    @Severity(SeverityLevel.MINOR)
    public void testGetNonExistentAlbum() {
        Response response = JsonPlaceholderApiClient.getAlbumById(9999);

        ResponseValidator.validateStatusCode(response, 404);
    }
}