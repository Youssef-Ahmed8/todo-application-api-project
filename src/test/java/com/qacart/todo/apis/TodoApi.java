package com.qacart.todo.apis;

import com.qacart.todo.models.Todo;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static com.qacart.todo.base.Specs.getRequestSpec;
import static com.qacart.todo.data.Route.TODO_ROUTE;
import static io.restassured.RestAssured.given;

public class TodoApi {
    public static Response addTodo(Todo todo,String token){
        return given().spec(getRequestSpec()).
                body(todo).auth().oauth2(token)
                .when().post(TODO_ROUTE)
                .then().log().all().extract().response();
    }
    public static Response getTodo(String taskId,String token){
        return given().spec(getRequestSpec()).
                auth().oauth2(token)
                .when()
                .get(TODO_ROUTE + taskId)
                .then().log().all().extract().response();
    }
    public static Response deleteTodo(String taskId,String token){
        return given().spec(getRequestSpec()).
                auth().oauth2(token)
                .when().delete( TODO_ROUTE+taskId)
                .then().log().all().extract().response();
    }
}
