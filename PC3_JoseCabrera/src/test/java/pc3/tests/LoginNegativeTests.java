package pc3.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pc3.utils.TestData;

public class LoginNegativeTests extends BaseTest {
    @Test(description = "Escenario de no exito: usuario bloqueado no puede iniciar sesion")
    public void lockedOutUserShowsError() {
        loginPage.login(TestData.LOCKED_OUT_USER, TestData.PASSWORD);

        Assert.assertEquals(loginPage.errorMessage(), TestData.LOCKED_OUT_ERROR);
    }
}
