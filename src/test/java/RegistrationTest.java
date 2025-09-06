import com.gucci.layers.web.page.home.HomePage;
import com.gucci.layers.web.page.selections.ProductsPage;
import com.gucci.utils.WaitManager;
import org.eclipse.core.internal.runtime.Product;
import org.junit.jupiter.api.Test;

public class RegistrationTest extends BaseWebTest {
    @Test
    public void registerNewUserTest(){
        var homePage = open("", HomePage.class)
                .waitForPageLoaded();
        homePage.getBrands().forEach(System.out::println);
        WaitManager.pauseInSeconds(5);
    }

}
