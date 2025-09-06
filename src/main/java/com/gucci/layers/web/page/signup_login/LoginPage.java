package com.gucci.layers.web.page.signup_login;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.gucci.layers.web.page.BasePage;
import com.gucci.layers.web.page.home.SignUpPage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;

public class LoginPage extends BasePage<LoginPage> {
    public SelenideElement enterAccountInformationHeader = $( "//b[text ()= 'Enter Account Information']");

    public SelenideElement signUpName = $(By.xpath("//input [@name='name']"));
    public SelenideElement signUpEmail = $(By.xpath("(//input [@name='email'])[2]"));
    public SelenideElement signUpButton = $(By.xpath("//button[@data-qa='signup-button']"));
    @Override

    public LoginPage waitForPageLoaded() {
        enterAccountInformationHeader.shouldHave(Condition.exactText("Login to your account"));
        return null;
    }
    @Step("input user name{0}")
    public LoginPage fillName(String name){
        elementManager.input(signUpName,name);
        return this;
    }
    @Step("input user name{0}")
    public LoginPage fillEmail(String email){
        elementManager.input(signUpEmail,email);
        return this;
    }
    @Step("click sign up button")
    public SignUpPage click (){
        elementManager.click(signUpButton);
        return Selenide.page(SignUpPage.class);
    }


}
