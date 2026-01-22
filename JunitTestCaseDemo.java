package junitdemos;

import static org.junit.Assert.assertEquals;
import org.junit.After;
import org.junit.Before;
import org.junit.BeforeClass;

/*
 * JUnit?

Efficiency: It automates the testing process, making sure your code works as expected after every change.

Prevents Bugs: It catches regressions, bugs, and issues early in the development process.

Ensures Code Quality: Writing tests leads to more maintainable and cleaner code.

Quick Feedback: With JUnit, tests run fast and give quick feedback during development.

Supports Agile Development: JUnit fits well with Agile practices like Test-Driven Development (TDD) and Continuous Integration (CI).

Easy to Integrate: It integrates with other tools like IDEs, build systems, and CI tools.
 */
/*
 * JUnit Lifecycle Order (VERY IMPORTANT)
@BeforeAll   → runs once
@BeforeEach → runs before every test
@Test       → actual test case
@AfterEach  → runs after every test
@AfterAll   → runs once

 */
/*
 * JUnit Method	Real-Life Meaning
@BeforeAll	Start banking system
@BeforeEach	Open new transaction
@Test	Perform banking operation
@AfterEach	Close transaction
@AfterAll	Shut down banking system

 */
public class JunitTestCaseDemo {
//BankServiceTest class
	   BankService bankService;


	    // Runs ONCE before all test methods
	    @BeforeClass
	    public static void beforeAllTests() {
	        System.out.println("=== Starting BankService Test Suite ===");
	    }


	    // Runs BEFORE EACH test method
	    @Before
	    public void setUp() {
	        bankService = new BankService();
	        System.out.println("Setup: BankService object created");
	    }

	    //1ST TEST CASE
	    @org.junit.Test
	    public void testDeposit() {
	        double result = bankService.deposit(1000, 500);
	        assertEquals(1500, result);
	    }

	    // Runs AFTER EACH test method
	    @After
	    public void tearDown() {
	        System.out.println("Cleanup after test execution");
	    }

	    // Runs ONCE after all test methods
	    @After
	    void afterAllTests() {
	        System.out.println("=== BankService Test Suite Completed ===");
	    }

}
