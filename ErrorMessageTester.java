public class ErrorMessageTester {
    public static void main(String[] args) {
        //ErrorMessageTester.testDefaultConstructor();

        ErrorMessageTester.testFullConstructor();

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
        System.out.println("Built: " + defaultTest);

        //Without toString()
        System.out.println("Code: " + defaultTest.getCode());
        System.out.println("Title: " + defaultTest.getTitle());
        System.out.println("Details: " + defaultTest.getDetails());
        System.out.println("Severity: " + defaultTest.getSeverity());
        System.out.println("Retryable: " + defaultTest.getRetryable());
        System.out.println("Origin: " + defaultTest.getOrigin());
    }

    /**
     * Tests the default constructor
     * Expects all DEFAULT constants
     */
    public static void testFullConstructor() {
        System.out.println("\n==============================================");
        System.out.println("TESTING Full Constructor:\n");

        //ErrorMessage fullTest = new ErrorMessage(400, "Bad Request", "Missing required field: email",
                                                //"MEDIUM", true, "APIGateway");

        //Without toString()
        //System.out.println("Full constructor should build 400/MEDIUM APIGateway error:");
        //System.out.println("Built: " + fullTest);
        //System.out.println("code: " + fullTest.getCode() + ", title: " + fullTest.getTitle() + 
                           //", details: " + fullTest.getDetails() + ", severity: " + fullTest.getSeverity() + 
                           //", retryable: " + fullTest.getRetryable() + ", origin: " + fullTest.getOrigin());

        //Invalid data tests
        ErrorMessage badFullTest1 = new ErrorMessage(-1, null, "", "INVALID", true, null);
        //ErrorMessage badFullTest2 = new ErrorMessage(9999, "Title", null, null, false, "");


    }
    

}