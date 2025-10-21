public class ErrorMessageTester {
    public static void main(String[] args) {
        //ErrorMessageTester.testDefaultConstructor();

        //ErrorMessageTester.testFullConstructor();

        //ErrorMessageTester.testToString();

        //ErrorMessageTester.testSetCode();

    }

    /*** TESTER HELPER METHODS ***/
    //Referencing back to UD0 with our CardTester

    /**
     * Tests the default constructor
     * Expects all DEFAULT constants
     */
    public static void testDefaultConstructor() {
        System.out.println("\n==============================================");
        System.out.println("TESTING Default Constructor:\n");

        ErrorMessage defaultTest = new ErrorMessage();

        System.out.println("Default constructor should build object with all DEFAULT_* values:");
        System.out.println(defaultTest);

        /**** Testing before toString() implemented ****/
        //System.out.println("Code: " + defaultTest.getCode());
        //System.out.println("Title: " + defaultTest.getTitle());
        //System.out.println("Details: " + defaultTest.getDetails());
        //System.out.println("Severity: " + defaultTest.getSeverity());
        //System.out.println("Retryable: " + defaultTest.getRetryable());
        //System.out.println("Origin: " + defaultTest.getOrigin());
    }

    /**
     * Tests the full constructor
     * Showing one valid case and two other (commented) invalid casses
     */
    public static void testFullConstructor() {
        System.out.println("\n==============================================");
        System.out.println("TESTING Full Constructor:\n");

        ErrorMessage fullTest = new ErrorMessage(400, "Bad Request", "Missing required field: email",
                "MEDIUM", true, "APIGateway");

        System.out.println("Full constructor should build 400/MEDIUM APIGateway error:");
        System.out.println(fullTest);

        /**** Testing before toString() implemented ****/
        /*System.out.println("code: " + fullTest.getCode() + ", title: " + fullTest.getTitle() +
                            ", details: " + fullTest.getDetails() + ", severity: " + fullTest.getSeverity() + 
                            ", retryable: " + fullTest.getRetryable() + ", origin: " + fullTest.getOrigin());*/

        //Invalid data tests
        //ErrorMessage badFullTest1 = new ErrorMessage(-1, null, "", "INVALID", true, null);
        //ErrorMessage badFullTest2 = new ErrorMessage(9999, "Title", null, null, false, "");
    }
    
    /**
     * Tests the toString() method
     */
    public static void testToString() {
        System.out.println("\n==============================================");
        System.out.println("TESTING toString():\n");

        ErrorMessage goodStringTest = new ErrorMessage(302, "Dog Redirected",
                "User was unexpectedly redirected to dog pictures instead of homework page.",
                "LOW", true, "PawProxy");
        System.out.println("Good test:\n" + goodStringTest);

        //Invalid data tests
        /*ErrorMessage badStringTest1 = new ErrorMessage(9999, "Title", "No details provided", "HIGH", false, "");
        System.out.println("Bad test:\n" + badStringTest1);*/

        /*ErrorMessage badStringTest2 = new ErrorMessage(200, null, null, "LOW", false, "ClientApp");
        System.out.println("Bad test:\n" + badStringTest2);*/
    }
    
    /**
     * Tests the setCode() method
     */
    public static void testSetCode() {
        System.out.println("\n==============================================");
        System.out.println("TESTING toString():\n");

        boolean scTest;
        ErrorMessage test = new ErrorMessage();

        scTest = test.setCode(707);
        System.out.println("Trying to set 707...\n" + test + "Setter returned " + scTest);

        scTest = test.setCode(1340);
        System.out.println("\nTrying to set 1340...\n" + test + "Setter returned " + scTest);

        //Invalid data tests
        scTest = test.setCode(12);
        System.out.println("\nTrying to set invalid value 12...\n" + test + "\nSetter returned " +
                            scTest + "\nRandom number was generated instead because of invalid value");
                            
        scTest = test.setCode(0);
        System.out.println("\nTrying to set invalid value 0...\n" + test + "\nSetter returned " +
                            scTest + "\nRandom number was generated instead because of invalid value");

        scTest = test.setCode(-404);
        System.out.println("\nTrying to set invalid value -404...\n" + test + "\nSetter returned " +
                            scTest + "\nRandom number was generated instead because of invalid value");
    }

}