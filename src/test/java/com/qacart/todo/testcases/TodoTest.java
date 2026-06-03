package com.qacart.todo.testcases;

import com.qacart.todo.apis.TodoApi;
import com.qacart.todo.models.Error;
import com.qacart.todo.models.Todo;
import com.qacart.todo.steps.TodoSteps;
import com.qacart.todo.steps.UserSteps;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static com.qacart.todo.data.ErrorMessages.IS_COMPLETED_IS_REQUIRED;
import static com.qacart.todo.steps.TodoSteps.generateTodo;
import static com.qacart.todo.steps.TodoSteps.generateTodoIfIsCompletedIsMissing;
import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
@Feature("TODO Tests")
public class TodoTest {
    @Story("Should Be Able To Add TODO")
    @Test (description = "Should Be Able To Add TODO")
    public void shouldBeAbleToAddTodo(){
        Todo todo = generateTodo();
        String token= UserSteps.getUserToken();
        Response response= TodoApi.addTodo(todo,token);
        Todo returnedTodo =response.body().as(Todo.class);
             assertThat(response.statusCode(),equalTo(201));
             assertThat(returnedTodo.getItem(),equalTo(todo.getItem()));
             assertThat(returnedTodo.getCompleted(),equalTo(todo.getCompleted()));
    }
    @Story("Should Not Be Able To Add TODO If Is Completed Is Missing")
    @Test (description = "Should Not Be Able To Add TODO If Is Completed Is Missing")
    public void shouldBeNotAbleToAddTodoIfIsCompletedIsMissing(){
        Todo todo = generateTodoIfIsCompletedIsMissing();
        String token= UserSteps.getUserToken();
        Response response= TodoApi.addTodo(todo,token);
        Error returnedError =response.body().as(Error.class);
        assertThat(response.statusCode(),equalTo(400));
        assertThat(returnedError.getMessage(),equalTo(IS_COMPLETED_IS_REQUIRED));
    }

    @Story("Should Not Be Able To Add TODO If Is Completed Is Missing")
    @Test (description = "Should Be Able To Get A TODO By ID")
    public void shouldBeAbleToGetATodoByID(){
        String token= UserSteps.getUserToken();
        Todo todo=TodoSteps.generateTodo();
        String todoId = TodoSteps.getTodoId(todo,token);
        Response response = TodoApi.getTodo(todoId,token);
        Todo returnedTodo =response.body().as(Todo.class);
        assertThat(response.statusCode(),equalTo(200));
        assertThat(returnedTodo.getItem(), equalTo(todo.getItem()));
        assertThat(returnedTodo.getCompleted(), equalTo(false));
    }
    @Story("Should Be Able To Delete A TODO By ID")
    @Test (description = "Should Be Able To Delete A TODO By ID")
    public void shouldBeAbleToDeleteATodoByID(){
        String token= UserSteps.getUserToken();
        Todo todo=TodoSteps.generateTodo();
        String todoId = TodoSteps.getTodoId(todo,token);
        Response response = TodoApi.deleteTodo(todoId,token);
        Todo returnedTodo =response.body().as(Todo.class);
        assertThat(response.statusCode(),equalTo(200));
        assertThat(returnedTodo.getItem(), equalTo(todo.getItem()));
        assertThat(returnedTodo.getCompleted(), equalTo(false));
    }
}
