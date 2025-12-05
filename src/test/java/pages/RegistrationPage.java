package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Selenide.executeJavaScript;

public class RegistrationPage {
    private SelenideElement
            userNameInput = $("#userName"),
            EmailInput = $("#userEmail"),
            currentAddressInput = $("#currentAddress"),
            permanentAddressInput = $("#permanentAddress")


    ;

    public RegistrationPage openPage(){
        open("/text-box");
        executeJavaScript("$('#fixedban').remove()");
        executeJavaScript("$('footer').remove()");
        return this;
    }
    public RegistrationPage setUserName(String value){
        userNameInput.setValue(value);
        return this;
    }
    public RegistrationPage setEmail(String value){
        EmailInput.setValue(value);
        return this;
    }
    public RegistrationPage setCurrentAddress(String value){
        currentAddressInput.setValue(value);
        return this;
    }
    public RegistrationPage setPermanentAddress(String value){
        permanentAddressInput.setValue(value);
        return this;
    }
    public RegistrationPage setSubmit() {
        $("#submit").click();
        return this;
    }
    //Метод для проверки:
    public RegistrationPage checkResult(String key, String value){
        $("#output").$(byText(key)).parent().shouldHave(text(value));
        return this;
    }

}
