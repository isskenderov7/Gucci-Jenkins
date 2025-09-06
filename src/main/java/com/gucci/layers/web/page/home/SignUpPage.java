package com.gucci.layers.web.page.home;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import com.gucci.layers.web.page.BasePage;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;

public class SignUpPage extends BasePage<SignUpPage> {
    public SelenideElement enterAccountInformationHeader = $("//b[text ()= 'Enter Account Information']");
    public SelenideElement password = $(By.id("password"));
    public SelenideElement selectDays = $(By.id("days"));
    public SelenideElement selectMonths = $(By.id("months"));
    public SelenideElement selectYears = $(By.id("years"));
    public SelenideElement checkboxNewsletter = $(By.id("newsletter"));
    public SelenideElement checkboxOption = $(By.id("optin"));
    public SelenideElement firstNameInput = $(By.id("first_name"));
    public SelenideElement lastNameInput = $(By.id("Last_name"));
    public SelenideElement companyInput = $(By.id("company"));
    public SelenideElement address1Input = $(By.id("address1"));
    public SelenideElement address2Input = $(By.id("address2"));
    public SelenideElement countrySelect = $(By.id("country"));
    public SelenideElement state = $(By.id("state"));
    public SelenideElement city = $(By.id("city"));
    public SelenideElement zipcode = $(By.id("zipcode"));
    public SelenideElement mobile_number = $(By.id("mobile_number"));
    public SelenideElement createAccountButton = $("//button [@data-qa= 'create-account' ]");
    public SelenideElement name = $(By.id("name"));
    public SelenideElement email = $(By.id("email"));

    @Override
    public SignUpPage waitForPageLoaded() {
        enterAccountInformationHeader.shouldHave(Condition.exactText("Enter Account Information"));
        return null;
    }

    public SignUpPage fillPassword(String pas) {
        return this;
    }

//    public AccountCreatedPage signUpNewUser(User user) {
//        elementManager.click($x("//input[@value='" + user.getTitle() + "']"))
//                elementManager.verifyAttributeValue(name, "value", user.getName())
//                .verifyAttributeValue(email, "value", user.getEmail())
//                .input(password, user.getPassword());
//        selectDateOfBirthCalendar(String.valueOf(user.getDateOfBirth()));
//        elementManager.input(firstNameInput,user.getFirstName())
//                .input(lastNameInput,user.getLastName())
//                .input(companyInput,user.getCompany())
//                .input(address1Input,user.getAddress())
//                .input(address2Input,user.getAddress2())
//                .selectByText(countrySelect,user.getCountry().getCountry())
//                .input(state,user.getState())
//                .input(city,user.getCity())
//                .input(mobile_number,user.getMobileNumber())
//                .click(createAccountButton);
//        return Selenide.page(AccountCreatedPage.class);
//    }

    public SignUpPage selectDateOfBirthCalendar(String dateMonthYear) {
        String[] dateMonthYearParts = dateMonthYear.split(" ");
        String day = dateMonthYearParts[0];
        String month = dateMonthYearParts[1];
        String year = dateMonthYearParts[2];

        elementManager.selectByText(selectDays, day);
        elementManager.selectByText(selectMonths, month);
        elementManager.selectByText(selectYears, year);

        return this;
    }
}
