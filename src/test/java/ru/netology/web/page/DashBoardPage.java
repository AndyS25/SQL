package ru.netology.web.page;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Condition.visible;


public class DashBoardPage {
    private final SelenideElement heading = $("[data-test-id='dashboard']");

    public DashBoardPage() {
        heading.shouldHave(Condition.text("Личный кабинет")).shouldBe(visible);
    }
}