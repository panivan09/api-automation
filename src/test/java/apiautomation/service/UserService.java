package apiautomation.service;


import apiautomation.model.UserRequestDto;
import apiautomation.model.UserResponseDto;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserService {

    private static final String USERS_ENDPOINT = "https://jsonplaceholder.typicode.com/users";
    private static final String CONTENT_TYPE = "application/json; charset=utf-8";

    public UserService() {
    }

    public Response getUsers() {
        return given()
                .when()
                    .get(USERS_ENDPOINT);
    }

    public UserResponseDto getUserById(int id) {
        return given()
                    .pathParam("id", id)
                .when()
                    .get(USERS_ENDPOINT + "/{id}")
                .then()
                    .log().ifValidationFails()
                    .extract()
                .as(UserResponseDto.class);
    }

    public UserResponseDto createUser(UserRequestDto user) {
        return given()
                    .contentType(CONTENT_TYPE)
                    .body(user)
                .when()
                    .post(USERS_ENDPOINT)
                .then()
                    .log().ifValidationFails()
                    .extract()
                .as(UserResponseDto.class);
    }

    public UserResponseDto updateUserById(int id, UserRequestDto user) {
        return given()
                    .contentType(CONTENT_TYPE)
                    .pathParam("id", id)
                    .body(user)
                .when()
                    .put(USERS_ENDPOINT + "/{id}")
                .then()
                    .log().ifValidationFails()
                    .extract()
                .as(UserResponseDto.class);
    }

    public Response deleteUserById(int id) {
        return given()
                    .pathParam("id", id)
                .when()
                    .delete(USERS_ENDPOINT + "/{id}");
    }
}
