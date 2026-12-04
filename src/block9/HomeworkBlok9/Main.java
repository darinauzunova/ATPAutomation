package block9.HomeworkBlok9;

import block8.Homework8.model.TestCase;
import block8.Homework8.model.TestStatus;

public class Main {
    public static void main(String[] args) {

        TestCase test1 = new TestCase(1, "Login");
        TestCase test2 = new TestCase(2, "Logout");
        TestCase test3 = new TestCase(3, "Registration");
        TestCase test4 = new TestCase(4, "Checkout");
        TestCase test5 = new TestCase(5, "Search");

        test1.setStatus(TestStatus.PASSED);
        test2.setStatus(TestStatus.FAILED);
        test3.setStatus(TestStatus.SKIPPED);
        test4.setStatus(TestStatus.PASSED);
        test5.setStatus(TestStatus.FAILED);

        TestSuite suite = new TestSuite();

        suite.add(test1);
        suite.add(test2);
        suite.add(test3);
        suite.add(test4);
        suite.add(test5);

        System.out.println("Total tests: " + suite.size());

        System.out.println("Found: " +
                suite.findByTitle("Login").describe());

        System.out.println("Not found: " +
                suite.findByTitle("Payment"));

        System.out.println("Status count: " +
                suite.countByStatus());

        System.out.println("Passed titles: " +
                suite.titlesOf(TestStatus.PASSED));

        Result<Integer> result = Result.ok(suite.size());

        System.out.println("Value: " + result.getValue());
        System.out.println("Message: " + result.getMessage());
    }
}
