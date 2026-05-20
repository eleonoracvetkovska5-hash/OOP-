package variablesandmethods;

import org.junit.*;

public class JunitAnnotation {
//sekoj before clas mora d abide static
    @BeforeClass
    public static void beforeClass(){
        System.out.println("This executes before the first test case");
    }

    @Before
    public void before(){
        System.out.println("This executes before every test case");
    }

    @Test
    public void test1() {
        System.out.println("This is test method 1");
    }

    @Test
    public void test2() {
        System.out.println("This is test method 2");
    }

    @Test
    public void test3() {
        System.out.println("This is test method 3");
    }

    @After
    public void after(){
        System.out.println("This executes after every test case");
    }
    @AfterClass
    public static void afterClass(){
        System.out.println("This executes after the last test case");
    }
}

