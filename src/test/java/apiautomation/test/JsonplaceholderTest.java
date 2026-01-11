package apiautomation.test;

import apiautomation.model.UserRequestDto;
import apiautomation.model.UserResponseDto;
import apiautomation.service.UserService;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasSize;
import static org.junit.jupiter.api.Assertions.*;


@Execution(ExecutionMode.CONCURRENT)
public class JsonplaceholderTest {

    private final UserService usersService = new UserService();

    @Test
    @DisplayName("When requesting users, Response should return status code 200")
    public void shouldReturnStatusCode200ForGetUsers() {
        // Given
        int expectedStatusCode = 200;

        // When and Then
        usersService.getUsers()
                .then()
                    .log().ifValidationFails()
                .assertThat()
                        .statusCode(expectedStatusCode);
    }

    @Test
    @DisplayName("When requesting users, Response should have Content-Type: application/json; charset=utf-8")
    public void shouldContainContentTypeHeaderWithExpectedValue() {
        // Given
        String contentType = "Content-Type";
        String expected = "application/json; charset=utf-8";

        // When and Then
        usersService.getUsers()
                .then()
                    .log().ifValidationFails()
                .assertThat()
                    .header(contentType, equalTo(expected));
    }

    @Test
    @DisplayName("When requesting users, Response should contain 10 user objects")
    public void shouldReturnArrayOfTenUsers() {
        // Given
        String rootArrayPath = "";
        int expectedSize = 10;

        // When and Then
        usersService.getUsers()
                .then()
                    .log().ifValidationFails()
                .assertThat()
                    .body(rootArrayPath, hasSize(expectedSize));
    }

    @Test
    @DisplayName("GET request: returns user by id")
    public void shouldGetUserById() {
        // Given
        int expectedUserId = 3;

        // When
        UserResponseDto actual = usersService.getUserById(expectedUserId);

        // Then
        assertAll(
                () -> assertEquals(expectedUserId, actual.id()),
                () -> assertNotNull(actual.name()),
                () -> assertNotNull(actual.username()),
                () -> assertNotNull(actual.email())
        );
    }

    @Test
    @DisplayName("POST request: returns created user with id > 0")
    public void shouldCreateUser() {
        // Given
        String name = "John";
        String userName = "Doe";
        String email = "john-doe@gmail.com";
        UserRequestDto userToCreate = new UserRequestDto(
                name,
                userName,
                email,
                null,
                null,
                null,
                null
        );

        // When
        UserResponseDto actual = usersService.createUser(userToCreate);

        // Then
        assertAll(
                () -> assertTrue(actual.id() > 0, "id should be > 0"),
                () -> assertEquals(name, actual.name()),
                () -> assertEquals(userName, actual.username()),
                () -> assertEquals(email, actual.email())
        );
    }

    @Test
    @DisplayName("PUT request: returns updated user fields")
    public void shouldUpdateUser() {
        // Given
        int userId = 3;
        String name = "John_Updated";
        String userName = "Doe_Updated";
        String email = "john-doe@gmail.com_Updated";
        UserRequestDto userToUpdate = new UserRequestDto(
                name,
                userName,
                email,
                null,
                null,
                null,
                null
        );

        // When
        UserResponseDto actual = usersService.updateUserById(userId, userToUpdate);

        // Then
        assertAll(
                () -> assertEquals(userId, actual.id()),
                () -> assertEquals(name, actual.name()),
                () -> assertEquals(userName, actual.username()),
                () -> assertEquals(email, actual.email())
        );
    }

    @Test
    @DisplayName("DELETE request: returns success status code")
    public void shouldDeleteUser() {
        // Given
        int userId = 3;
        int expectedStatusCode = 200;

        // When
        Response actual = usersService.deleteUserById(userId);

        // Then
        assertEquals(expectedStatusCode, actual.statusCode());
    }
}
