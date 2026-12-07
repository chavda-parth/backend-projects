package cli.tests;

import cli.core.Task;
import cli.core.TaskStatus;

public class TaskTest {
    private static int failed = 0;
    private static int passed = 0;

    public static void main(String[] args) {
        testInvalidId();
        testValidId();


        int totalTests = failed + passed;
        System.out.println(totalTests + " tests executed.");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }

    public static void testInvalidId() {
        System.out.print("testInvalidId: ");

        try {
            new Task(-1 , "Invalid Id Test", TaskStatus.TO_DO);

            System.out.println("Failed. Class did not throw Exception.");
            failed++;
        } catch (Exception e) {
            if ("id must not be negative".equals(e.getMessage())) {
                System.out.println("Passed");
                passed++;
            } else {
                failed++;
            }
        }
    }

    public static void testValidId() {
        System.out.print("testValidId: ");

        try {
            final int testId = 1;

            var task = new Task(testId,"Valid id test.", TaskStatus.TO_DO);

            if (task.id == 1) {
                System.out.println("Passed");
                passed++;
            } else {
                System.out.println("Failed");
                failed++;
            }
        } catch (Exception e) {
            System.out.println("Failed");
            failed++;
        }
    }
}
