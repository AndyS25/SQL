package ru.netology.web.test;

import org.junit.jupiter.api.*;
import ru.netology.web.page.LoginPage;
import ru.netology.web.data.DataHelper;
import ru.netology.web.data.SQLHelper;

import static ru.netology.web.data.SQLHelper.cleanDataBase;
import static ru.netology.web.data.SQLHelper.cleanAuthCodes;
import static com.codeborne.selenide.Selenide.open;

public class AuthTest {
    LoginPage loginPage;
    DataHelper.AuthInfo authInfo = DataHelper.getAuthTestData();

    @AfterAll
    static void tearDownAll() {
        cleanDataBase();
    }

    @AfterEach
    void tearDown() {
        cleanAuthCodes();
    }

    @BeforeEach
    void setUp() {
        loginPage = open("http://localhost:9999", LoginPage.class);
    }

    @Test
    void shouldSuccessfulLogin() {
        var verificationPage = loginPage.validLogin(authInfo);
        var verificationCode = SQLHelper.getVerificationCode();
        verificationPage.validVerify(verificationCode);
    }

    @Test
    void shouldErrorLoginUnknownUserOrIncorrectPassword() {
        var authInfo = DataHelper.generateRandomUser();

        loginPage.login(authInfo);
        loginPage.verifyErrorNotification("Ошибка! \nНеверно указан логин или пароль");
    }

    @Test
    void shouldErrorIncorrectVerificationCode() {
        var authInfo = DataHelper.getAuthTestData();
        var verificationPage = loginPage.validLogin(authInfo);
        var verificationCode = DataHelper.generateRandomVerificationCode();

        verificationPage.verify(verificationCode.getCode());
        verificationPage.verifyErrorNotification("Ошибка! \nНеверно указан код! Попробуйте ещё раз.");
    }
}

