public class ErrorMessageTester {
    public static void main(String[] args) {

        /*** CONSTRUCTORS ***/
        //ErrorMessageTester.testDefaultConstructor();

        //ErrorMessageTester.testFullConstructor();

        //ErrorMessageTester.testCopyConstructor();

        /*** MUTATORS ***/
        ErrorMessageTester.testSetCode();

        //ErrorMessageTester.testSetTitle();

        //ErrorMessageTester.testSetSeverity();

        //ErrorMessageTester.testSetRetryable();

        //ErrorMessageTester.testSetOrigin();

        /*** ACCESSORS ***/
        //ErrorMessageTester.testGetCode();

        //ErrorMessageTester.testGetDetails();

        //rrorMessageTester.testGetSeverity();

        //ErrorMessageTester.testGetRetryable();

        //ErrorMessageTester.testGetOrigin();

        /*** REQUIRED METHODS ***/
        //ErrorMessageTester.testToString();

        //ErrorMessageTester.testEquals();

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
                "MEDIUM", true, "UserError");

        System.out.println("Full constructor should build 400/MEDIUM UserError error:");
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
     * Tests the copy constructor
     */
    public static void testCopyConstructor() {
        System.out.println("\n==============================================");
        System.out.println("TESTING Copy Constructor:\n");

        //valid data
        ErrorMessage original = new ErrorMessage(418, "I'm a Teapot", "Short and stout.", "LOW", true, "UserError");

        ErrorMessage copy = new ErrorMessage(original);

        System.out.println("Original at the time of copy:");
        System.out.println(original);
        System.out.println("Copy built from original:");
        System.out.println(copy);
        System.out.println("Do they look the same?\n");

        //mutate the original AFTER copying
        original.setAll(500, "Internal Server Error", "Something broke on the server side.", "HIGH", false,
                        "NetworkError");
                        
        System.out.println("Changed ORIGINAL after copying:");
        System.out.println(original);
        
        System.out.println("Did COPY change too? (It should NOT have changed):");
        System.out.println(copy);

        //Invalid data set
        //ErrorMessage badCopy = new ErrorMessage((ErrorMessage) null);
    }
    
    /**
     * Tests the toString() method
     */
    public static void testToString() {
        System.out.println("\n==============================================");
        System.out.println("TESTING toString():\n");

        ErrorMessage goodStringTest = new ErrorMessage(302, "Dog Redirected",
                "User was unexpectedly redirected to dog pictures instead of homework page.",
                "LOW", true, "FileError");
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
        System.out.println("TESTING setCode():\n");

        boolean scTest;
        ErrorMessage test = new ErrorMessage();

        scTest = test.setCode(707);
        System.out.println("Trying to set 707...\n" + test + "\nSetter returned " + scTest);

        scTest = test.setCode(1340);
        System.out.println("\n\nTrying to set 1340...\n" + test + "\nSetter returned " + scTest);

        //Invalid data tests
        scTest = test.setCode(12);
        System.out.println("\n\nTrying to set invalid value 12...\n" + test + "\nSetter returned " + scTest);

        scTest = test.setCode(0);
        System.out.println("\n\nTrying to set invalid value 0...\n" + test + "\nSetter returned " + scTest);

        scTest = test.setCode(-404);
        System.out.println("\n\nTrying to set invalid value -404...\n" + test + "\nSetter returned " + scTest);
    }
    
    /**
     * Tests the setTitle() method
     * The method definition of this tester can also be used to test setDetails() since they both behave the same
     */
    public static void testSetTitle() {
        System.out.println("\n==============================================");
        System.out.println("TESTING setTitle():\n");

        boolean stTest;
        ErrorMessage test = new ErrorMessage();

        stTest = test.setTitle("Null Pointer Exception");
        System.out.println(
                "Trying to set valid title \"Null Pointer Exception\"...\n" + test + "\nSetter returned " + stTest);

        //Invalid data tests
                stTest = test.setTitle("");
        System.out.println(
                "\n\nTrying to set invalid title \"\"...\n" + test + "\nSetter returned " + stTest);

        stTest = test.setTitle(null);
        System.out.println("\n\nTrying to set invalid title null...\n" + test + "\nSetter returned " + stTest);
    }

    /**
     * Tests the setSeverity() method
     */
    public static void testSetSeverity() {
        System.out.println("\n==============================================");
        System.out.println("TESTING setSeverity():\n");

        boolean ssTest;
        ErrorMessage test = new ErrorMessage();

        ssTest = test.setSeverity("HIGH");
        System.out.println("Trying to set valid severity (HIGH)...\n" + test + "\nSetter returned " + ssTest);

        ssTest = test.setSeverity("MEDIUM");
        System.out.println("\n\nTrying to set valid severity (MEDIUM)...\n" + test + "\nSetter returned " + ssTest);

        ssTest = test.setSeverity("LOW");
        System.out.println("\n\nTrying to set valid severity (LOW)...\n" + test + "\nSetter returned " + ssTest);

        //Invalid data tests
        ssTest = test.setSeverity("EXTREME");
        System.out.println("\n\nTrying to set invalid severity (EXTREME)...\n" + test + "\nSetter returned " + ssTest);

        ssTest = test.setSeverity("Medium");
        System.out.println("\n\nTrying to set invalid severity (Medium)...\n" + test + "\nSetter returned " + ssTest);

        ssTest = test.setSeverity("low");
        System.out.println("\n\nTrying to set invalid severity (low)...\n" + test + "\nSetter returned " + ssTest);

        ssTest = test.setSeverity("");
        System.out.println("\n\nTrying to set invalid severity (\"\")...\n" + test + "\nSetter returned " + ssTest);

        ssTest = test.setSeverity(null);
        System.out.println("\n\nTrying to set invalid severity (null)...\n" + test + "\nSetter returned " + ssTest);
    }

    /**
     * Tests setRetryable() method
     */
    public static void testSetRetryable() {
        System.out.println("\n==============================================");
        System.out.println("TESTING setRetryable():\n");

        boolean srTest;
        ErrorMessage test = new ErrorMessage();

        srTest = test.setRetryable(true);
        System.out.println("setRetryable(true): should set to true...\n" + test + "\nSetter returned " + srTest);

        srTest = test.setRetryable(false);
        System.out.println("\n\nsetRetryable(false): should set to false...\n" + test + "\nSetter returned " + srTest);
    }
    
    /**
     * Tests the setOrigin() method
     */
    public static void testSetOrigin() {
        System.out.println("\n==============================================");
        System.out.println("TESTING setSeverity():\n");

        boolean soTest;
        ErrorMessage test = new ErrorMessage();

        soTest = test.setOrigin("UserError");
        System.out.println("Trying to set valid origin (UserError)...\n" + test + "\nSetter returned " + soTest);

        soTest = test.setOrigin("FileError");
        System.out.println("\n\nTrying to set valid origin (FileError)...\n" + test + "\nSetter returned " + soTest);

        soTest = test.setOrigin("NetworkError");
        System.out.println("\n\nTrying to set valid origin (NetworkError)...\n" + test + "\nSetter returned " + soTest);

        //Invalid data tests
        soTest = test.setOrigin("networkerror");
        System.out
                .println("\n\nTrying to set invalid origin (networkerror)...\n" + test + "\nSetter returned " + soTest);

        soTest = test.setOrigin("APIGateway");
        System.out.println("\n\nTrying to set invalid origin (APIGateway)...\n" + test + "\nSetter returned " + soTest);

        soTest = test.setOrigin("");
        System.out.println("\n\nTrying to set invalid origin (\"\")...\n" + test + "\nSetter returned " + soTest);

        soTest = test.setOrigin(null);
        System.out.println("\n\nTrying to set invalid origin (null)...\n" + test + "\nSetter returned " + soTest);
    }

    /**
     * Tests the getCode() method
     */
    public static void testGetCode() {
        System.out.println("\n==============================================");
        System.out.println("TESTING getCode():\n");

        ErrorMessage gcTest = new ErrorMessage();

        System.out.println("getCode should be default value " + ErrorMessage.DEFAULT_CODE + ": " + gcTest.getCode());

		gcTest.setAll(707, "Network Timeout", "The request took too long to complete.", "MEDIUM", true, "NetworkError"); 
        System.out.println("Changed value of ErrorMessage getCode should be 707: " + gcTest.getCode());
        
        //Invalid data tests
        gcTest.setAll(12, "Network Timeout", "The request took too long to complete.", "LOW", true, "HumanError"); 
        System.out.println("\n\nTrying to get invalid value 12... Getter returned: " + gcTest.getCode());

        gcTest.setAll(0, "Network Timeout", "The request took too long to complete.", "LOW", true, ""); 
        System.out.println("\nTrying to get invalid value 0... Getter returned: " + gcTest.getCode());

        gcTest.setAll(-404, "Network Timeout", "The request took too long to complete.", "LOW", true, null); 
        System.out.println("\nTrying to get invalid value -404... Getter returned: " + gcTest.getCode());
    }

    /**
     * Tests the getTitle() method
     */
    public static void testGetDetails() {
        System.out.println("\n==============================================");
        System.out.println("TESTING getDetails():\n");

        ErrorMessage gdTest = new ErrorMessage();

        System.out.println(
                "getDetails should be default value \"" + ErrorMessage.DEFAULT_DETAILS + "\": " + gdTest.getDetails());
        

        gdTest.setAll(707, "Network Timeout", "The network is sitting in the corner looking resentful.", "MEDIUM", true,
                    "NetworkError"); 
        System.out.println(
                "Changed value of ErrorMessage getDetails should have changed (The network is sitting in the corner looking resentful.): "
                + gdTest.getDetails());
                
        //Invalid data tests
        gdTest.setAll(707, "Network Timeout", "", "MEDIUM", true, "NetworkError"); 
        System.out.println("\n\nTrying to get invalid value (\"\")... Getter returned: " + gdTest.getDetails());

        gdTest.setAll(707, "Network Timeout", null, "MEDIUM", true, "NetworkError"); 
        System.out.println("\nTrying to get invalid value null... Getter returned: " + gdTest.getDetails());
    }

    /**
     * Tests the getSeverity() method
     */
    public static void testGetSeverity() {
        System.out.println("\n==============================================");
        System.out.println("TESTING getSeverity():\n");

        ErrorMessage gsTest = new ErrorMessage();

        System.out.println("getSeverity should be default value " + ErrorMessage.DEFAULT_SEVERITY + ": " + gsTest.getSeverity());

		gsTest.setAll(707, "Network Timeout", "The request took too long to complete.", "HIGH", true, "NetworkError"); 
        System.out.println("Changed value of ErrorMessage getSeverity should be HIGH: " + gsTest.getSeverity());
        
        //Invalid data tests
        gsTest.setAll(707, "Network Timeout", "The request took too long to complete.", "EXTREME", true, "NetworkError"); 
        System.out.println("\n\nTrying to get invalid value EXTREME... Getter returned: " + gsTest.getSeverity());

        gsTest.setAll(707, "Network Timeout", "The request took too long to complete.", "", true, "NetworkError"); 
        System.out.println("\nTrying to get invalid value (\"\")... Getter returned: " + gsTest.getSeverity());

        gsTest.setAll(707, "Network Timeout", "The request took too long to complete.", null, true, "NetworkError"); 
        System.out.println("\nTrying to get invalid value null... Getter returned: " + gsTest.getSeverity());
    }

    /**
     * Tests the getRetryable() method
     */
    public static void testGetRetryable() {
        System.out.println("\n==============================================");
        System.out.println("TESTING getRetryable():\n");

        ErrorMessage grTest = new ErrorMessage();

        System.out.println("getRetryable should be default value (" + ErrorMessage.DEFAULT_RETRYABLE + "): " + grTest.getRetryable());

		//Testing MEDIUM + true
        grTest.setAll(707, "Network Timeout", "The request took too long to complete.", "MEDIUM", true, "NetworkError"); 
        System.out.println("Changed value -> retryable should be true: " + grTest.getRetryable());
        
        //Testing HIGH + true with getSeverity()
        grTest.setAll(707, "Network Timeout", "The request took too long to complete.", "HIGH", true, "NetworkError"); 
        System.out.println("Attempted HIGH+true (should fail). Severity should still be MEDIUM, retryable still (true): "
                + grTest.getRetryable() + ", " + grTest.getRetryable());
                            
        //Testing HIGH with retryable enabled
        grTest.setAll(707, "Network Timeout", "The request took too long to complete.", "HIGH", false, "NetworkError"); 
        boolean changed = grTest.setRetryable(true);
        System.out.println("With HIGH severity, setRetryable(true) returned: " + changed + " | retryable now: "
                            + grTest.getRetryable());
        
    }

    /**
     * Tests the getOrigin() method
     */
    public static void testGetOrigin() {
        System.out.println("\n==============================================");
        System.out.println("TESTING getOrigin():\n");

        ErrorMessage goTest = new ErrorMessage();

        System.out.println("getOrigin should be default value " + ErrorMessage.DEFAULT_ORIGIN + ": " + goTest.getOrigin());

		goTest.setAll(707, "Network Timeout", "The request took too long to complete.", "LOW", true, "UserError"); 
        System.out.println("Changed value of ErrorMessage getOrigin should be UserError: " + goTest.getOrigin());
        
        //Invalid data tests
        goTest.setAll(707, "Network Timeout", "The request took too long to complete.", "LOW", true, "HumanError"); 
        System.out.println("\n\nTrying to get invalid value HumanError... Getter returned: " + goTest.getOrigin());

        goTest.setAll(707, "Network Timeout", "The request took too long to complete.", "LOW", true, ""); 
        System.out.println("\nTrying to get invalid value (\"\")... Getter returned: " + goTest.getOrigin());

        goTest.setAll(707, "Network Timeout", "The request took too long to complete.", "LOW", true, null); 
        System.out.println("\nTrying to get invalid value null... Getter returned: " + goTest.getOrigin());
    }
    
    /**
     * Tests the equals() method
     */
    public static void testEquals() {
        System.out.println("\n==============================================");
        System.out.println("TESTING equals():\n");

        ErrorMessage original = new ErrorMessage(404, "File Not Found",
                "The system could not locate the requested file.", "LOW", true, "FileError");
        ErrorMessage eqTest = new ErrorMessage(500, "Server Error", "An unexpected server crash occurred.", "HIGH",
                false, "NetworkError");

        //- mismatching object on both instance vars (returns false)
		System.out.println("Testing both instance variables don't match:");
		System.out.println("Are error messages the same? " + original.equals(eqTest));

		//- mismatching object on one value only (returns false)
		eqTest.setAll(404, "Bad Request", "The system could not locate the requested file.", "LOW", true, "FileError");
		System.out.println("\nTesting only values don't match:");
		System.out.println("Are error messages the same? " + original.equals(eqTest));
		
		//- mismatching object on severity only (returns false)
		eqTest.setAll(404, "File Not Found", "The system could not locate the requested file.", "MEDIUM", true, "FileError");
		System.out.println("\nTesting only suits don't match:");
        System.out.println("Are error messages the same? " + original.equals(eqTest));
        
        //- mismatching object on retryable flag only (returns false)
		eqTest.setAll(404, "File Not Found", "The system could not locate the requested file.", "MEDIUM", false, "FileError");
		System.out.println("\nTesting only suits don't match:");
		System.out.println("Are error messages the same? " + original.equals(eqTest));
		
		//- matching object, both instance vars the same (returns true)
		eqTest.setAll(404, "File Not Found", "The system could not locate the requested file.", "LOW", true, "FileError");
		System.out.println("\nTesting both instance variables match:");
		System.out.println("Are error messages the same? " + original.equals(eqTest));
	}

}