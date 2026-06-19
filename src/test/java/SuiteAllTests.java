import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({
        LoginTest.class,
        RegistrationTest.class,
        LogoutTest.class,
        CalculatorTest.class,
        RecordCrudTest.class
})
public class SuiteAllTests {
}