import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

public class SearchTests {
    @Test
    void successfulSearchTest() {
        open("https://duckduckgo.com/");
        $("#searchbox_input").setValue("selenide").pressEnter();
        $(".pAgARfGNTRe_uaK72TAD").shouldHave(text("ru.selenide.org"));
    }
}
