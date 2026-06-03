package com.qacart.todo.testcases;

import com.qacart.todo.apis.UserApi;
import com.qacart.todo.data.ErrorMessages;
import com.qacart.todo.models.Error;
import com.qacart.todo.models.User;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static com.qacart.todo.steps.UserSteps.generateUser;
import static com.qacart.todo.steps.UserSteps.getRegisteredUser;
import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.not;
@Feature("User Tests")
public class UserTest {

    @Story("Should Be Able To Register")
    @Test (description = "Should Be Able To Register")
    public void shouldBeAbleToRegister(){

        User user = generateUser();
        Response response = UserApi.register(user);
        User returneduser=response.body().as(User.class);
                assertThat(response.statusCode(),equalTo(201));
                assertThat(returneduser.getFirstName(),equalTo(user.getFirstName()));
    }
    @Story("Should Not Be Able To Register With Same Email")
    @Test (description = "Should Not Be Able To Register With Same Email")
    public void shouldNotBeAbleToRegisterWithSameEmail(){
        User user = getRegisteredUser();
        Response response = UserApi.register(user);
        Error returnedError =response.body().as(Error.class);
        assertThat(response.statusCode(),equalTo(400));
        assertThat(returnedError.getMessage(),equalTo(ErrorMessages.EMAIL_IS_ALREADY_REGISTERED));
    }
    @Story("Should Be Able To Login")
    @Test (description = "Should Be Able To Login")
    public void ShouldBeAbleToLogin(){
        User user=getRegisteredUser();
        User LoginData=new User(user.getEmail(),user.getPassword());
        Response response=UserApi.login(LoginData);
        User returneduser=response.body().as(User.class);
        assertThat(response.statusCode(),equalTo(200));
                assertThat(returneduser.getFirstName(),equalTo(user.getFirstName()));
                assertThat(returneduser.getAccessToken(),not(equalTo(null)));

    }
    @Story("Should Not Be Able To Login If The Password Is Not Correct")
    @Test (description = "Should Not Be Able To Login If The Password Is Not Correct")
    public void ShouldBeNotAbleToLoginIfThePasswordIsNotCorrect(){
        User user=getRegisteredUser();
        User LoginData=new User(user.getEmail(),"wrongPassword");
        Response response=UserApi.login(LoginData);
        Error returnedError =response.body().as(Error.class);
        assertThat(response.statusCode(),equalTo(401));
              assertThat(returnedError.getMessage(),equalTo(ErrorMessages.EMAIL_OR_PASSWORD_IS_WRONG));

    }
}
