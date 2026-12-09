package cli.tests;

import cli.core.Task;
import cli.core.TaskStatus;

public class TaskTest {
    private static int failed = 0;
    private static int passed = 0;

    public static void main(String[] args) {
        testInvalidId();
        testValidId();
        testZeroId();
        testInvalidDescription();
        testNullDescription();
        testNullStatus();
        testValidDescription();
        testValidStatus();
        testTimestamps();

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
            final String expected = "id must not be negative";

            recordResult(
                expected.equals(e.getMessage()), 
                "Incorrect exception message. Expected: " + expected + ", Got: " + e.getMessage());
        }
    }

    public static void testValidId() {
        System.out.print("testValidId: ");

        try {
            final int testId = 1;

            var task = new Task(testId,"Valid id test.", TaskStatus.TO_DO);
            recordResult(task.id == 1, "id did not match.");
        } catch (Exception e) {
            System.out.println("Failed. Exception raised: " + e.getMessage());
            failed++;
        }
    }

    public static void testInvalidDescription() {
        System.out.print("testInvalidDescription: ");

        try {
            new Task(1, "", TaskStatus.TO_DO);
            
            System.out.println("Failed class did not throw exception.");
            failed++;
        } catch (Exception e) {
            final String expected = "description must not be empty";

            recordResult(
                expected.equals(e.getMessage()), 
                "Incorrect exception. Expected: " + expected + ", Got: " + e.getMessage());
        }
    }

    public static void testZeroId() {
        System.out.print("testZeroId: ");

        try {
            var task = new Task(0, "Zero id test", TaskStatus.TO_DO);
            recordResult(task.id == 0, "Expected id 0, got " + task.id);
        } catch (Exception e) {
            System.out.println("Failed. Exception raised: " + e.getMessage());
            failed++;
        }
    }

    public static void testNullDescription() {
        System.out.print("testNullDescription: ");

        try {
            new Task(1, null, TaskStatus.TO_DO);
            System.out.println("Failed. Class did not throw exception.");
            failed++;
        } catch (NullPointerException e) {
            System.out.println("Passed");
            passed++;
        } catch (Exception e) {
            System.out.println("Failed. Unexpected exception: " + e.getClass().getSimpleName());
            failed++;
        }
    }

    public static void testNullStatus() {
        System.out.print("testNullStatus: ");

        try {
            new Task(1, "Null status test", null);
            System.out.println("Failed. Class did not throw exception.");
            failed++;
        } catch (NullPointerException e) {
            final String expected = "status must not be null";
            recordResult(expected.equals(e.getMessage()), "Expected: " + expected + ", Actual: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Failed. Unexpected exception: " + e.getClass().getSimpleName());
            failed++;
        }
    }

    public static void testValidDescription() {
        System.out.print("testValidDescription: ");

        try {
            final String desc = "Valid description test";
            var task = new Task(1, desc, TaskStatus.TO_DO);
            recordResult(desc.equals(task.description()), "Expected: " + desc + ", Actual: " + task.description());
        } catch (Exception e) {
            System.out.println("Failed. Exception raised: " + e.getMessage());
            failed++;
        }
    }

    public static void testValidStatus() {
        System.out.print("testValidStatus: ");

        try {
            var task = new Task(1, "Valid status test", TaskStatus.IN_PROGRESS);
            recordResult(task.status() == TaskStatus.IN_PROGRESS, "Expected IN_PROGRESS, got " + task.status());
        } catch (Exception e) {
            System.out.println("Failed. Exception raised: " + e.getMessage());
            failed++;
        }
    }

    public static void testTimestamps() {
        System.out.print("testTimestamps: ");

        try {
            var task = new Task(1, "Timestamp test", TaskStatus.DONE);
            boolean ok = task.createdAt != null
                    && task.updatedAt() != null
                    && task.createdAt.equals(task.updatedAt());
            recordResult(ok, "Expected non-null equal createdAt and updatedAt");
        } catch (Exception e) {
            System.out.println("Failed. Exception raised: " + e.getMessage());
            failed++;
        }
    }

    private static void recordResult(boolean condition, String failureDetail) {
        if (condition) {
            System.out.println("Passed");
            passed++;
        } else {
            System.out.println("Failed. " + failureDetail);
            failed++;
        }
    }
}
