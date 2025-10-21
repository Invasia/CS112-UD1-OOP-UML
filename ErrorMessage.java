/**
 * ErrorMessage.java - Represents a mock error message that will be later formatted into a question
 * 
 * 
 * Class Invariant:
 * - severity & origin have to be part of allowed values
 * 
 *
 * @author Janelle Yambao <janelleyambao@gmail.com>
 * @version 1
 */

/*
 * UML CLASS DIAGRAM:
 * -------------------------------------------------------
 *   ErrorMessage
 * -------------------------------------------------------
 * - code : int
 * - title : String
 * - details : String
 * - severity : String
 * - origin : String
 * -------------------------------------------------------
 * + ErrorMessage()
 * + ErrorMessage(code : int, title : String, details : String, severity : String, retryable : boolean, origin  : String)
 * + ErrorMessage(original : ErrorMessage)
 * + setCode(code : int) : boolean
 * + setTitle(title : String) : boolean
 * + setDetails(details : String) : boolean
 * + setSeverity(severity : String) : boolean
 * + setRetryable(retryable : boolean) : boolean
 * + setOrigin(origin : String) : boolean
 * + setAll(code : int, title : String, details : String, severity : String, retryable : boolean, origin  : String) : boolean
 * + getCode() : int
 * + getTitle() : String
 * + getDetails() : String
 * + getSeverity() : String
 * + getRetryable() : boolean
 * + getOrigin() : String
 * + toString() : String
 * + equals(otherErrorMessage : ErrorMessage) : boolean
 * -------------------------------------------------------
 */

public class ErrorMessage {

	/*** CONSTANT VARIABLES ***/
	public static final int DEFAULT_CODE = 404;
	public static final String DEFAULT_TITLE = "Mystery Error";
	public static final String DEFAULT_DETAILS = "Something went wrong.. probably the cat's fault";
	public static final String DEFAULT_SEVERITY = "¯\\_(ツ)_/¯";
	public static final boolean DEFAULT_RETRYABLE = false;
	public static final String DEFAULT_ORIGIN = "NOWHERE";

	public static final String[] VALID_SEVERITY = { "LOW", "MEDIUM", "HIGH" };
	public static final String[] VALID_ORIGIN = { "NetworkError", "UserError", "FileError"};

	/*** INSTANCE VARIABLES ***/
	private int code;
	private String title;
	private String details;
	private String severity;
	private boolean retryable; //used in tester class, not Main
	private String origin;

	/*** CONSTRUCTOR METHODS ***/
	/**
	 * Default constructor, builds default ErrorMessage object
	 */
	public ErrorMessage() {
		this(DEFAULT_CODE, DEFAULT_TITLE, DEFAULT_DETAILS, DEFAULT_SEVERITY, DEFAULT_RETRYABLE, DEFAULT_ORIGIN);
	}

	/**
	 * Full constructor builds object with all data for instance variables provided.
	 * If arguments are not valid, program shuts down with error message
	 * 
	 */
	public ErrorMessage(int code, String title, String details, String severity, boolean retryable, String origin) {
		if (!this.setAll(code, title, details, severity, retryable, origin)) {
			System.out.println("ERROR: bad data given to full constructor. Shutting down...");
			System.exit(0);
		}
	}

	/**
	 * Copy constructor builds object with all data from ErrorMessage object provided. No
	 * changes made to original object, no shallow copying
	 *
	 * @param original Card object to be copied
	 */
	public ErrorMessage(ErrorMessage original) {
		if(original != null) {
			this.setAll(original.code, original.title, original.details, original.severity,
						original.retryable, original.origin);
		} else {
			System.out.println("ERROR: copy constructor given NULL. Shutting down...");
			System.exit(0);
		}
	}

	/*** MUTATOR METHODS (SETTERS) ***/
	
	/**
	 * Sets the numeric code identifying the error (e.g. 404, 500, 707).
	 * 
	 * @param code numeric value of the identified code (100-9999)
	 * @return
	 */
	public boolean setCode(int code) {
		if (ErrorMessage.isValidCode(code)) {
			this.code = code;
			return true;
		} else {
			this.code = ErrorMessage.generateRandomCode(); //fallback
			return false;
		}
	}


	/**
	 * Sets the label or title describing the error type (e.g. "Bad Request").
	 * 
	 * @param title
	 * @return
	 */
	public boolean setTitle(String title) {
		if (title != null && title.length() > 0) {
			this.title = title;
			return true;
		} else {
			return false;
		}
	}


	/**
	 * Sets a detailed, human-readable explaination of what went wrong
	 * 
	 * @param details
	 * @return
	 */
	public boolean setDetails(String details) {
		if (details != null && details.length() > 0) {
			this.details = details;
			return true;
		} else {
			return false;
		}
	}


	/**
	 * Sets the level of severity/seriousness of the error
	 * Valid cases being three types only: LOW, MEDIUM, or HIGH
	 * 
	 * @param severity
	 * @return
	 */
	public boolean setSeverity(String severity) {
		if (ErrorMessage.isInArray(VALID_SEVERITY, severity)) {
			this.severity = severity;
			return true;
		} else {
			return false;
		}
	}

	/**
	 * Sets whether the operation can be retried
	 * (IRL Fact: If severity if HIGH, retryability is typically not allowed as the error is already critical)
	 * 
	 * @param retryable true to allow retry, false otherwise
	 * @return true is assignment succeeds (and meetts any severity logic), false if it fails validation
	 */
	public boolean setRetryable(boolean retryable) {
		if ("HIGH".equals(this.severity) && retryable) {
			return false;
		}
		this.retryable = retryable;
		return true;
	}

	/**
	 * Sets the source or component that raised the error
	 * Valid cases being three types only: NETWORK, FILE, or ERROR
	 * 
	 * @param origin
	 * @return
	 */
	public boolean setOrigin(String origin) {
		if (ErrorMessage.isInArray(VALID_ORIGIN, origin)) {
			this.origin = origin;
			return true;
		} else {
			return false;
		}
	}

	
	/**
	 * TEMPORARY setALL() version
	 * Bypasses validation and directly assigns all instance variables.
	 * Returns true so constructors don't exit early.
	 * This means we must refactor later in final version!
	 * 
	 * 
	 * @param code numeric value of the identified code (100-9999)
	 * @param title short label describing the error type
	 * @param details detailed, human-readable description of what went wrong
	 * @param severity 
	 * @param retryable
	 * @param origin
	 * @return
	 */
	public boolean setAll(int code, String title, String details, String severity, boolean retryable, String origin) {
		return this.setCode(code) && this.setTitle(title) && this.setDetails(details) && this.setSeverity(severity)
									&& this.setRetryable(retryable) && this.setOrigin(origin);
	}

	/*** ACCESSOR METHODS (GETTERS) ***/

	public int getCode() {
		return this.code;
	}

	public String getTitle() {
		return this.title;
	}

	public String getDetails() {
		return this.details;
	}

	public String getSeverity() {
		return this.severity;
	}

	public boolean getRetryable() {
		return this.retryable;
	}

	public String getOrigin() {
		return this.origin;
	}
	

	/*** OTHER REQUIRED METHODS ***/

	public String toString() {
		return String.format("ErrorMessage:%n Code: %d%n Title: %s%n Details: %s%n Severity: %s%n Retryable: %b%n Origin: %s%n",
								this.code, this.title, this.details, this.severity, this.retryable, this.origin);
	}
	
	/*** VALIDITY METHODS ***/

	/**
	 * Validates that the given code is within the acceptable range for an typical error code
	 * 
	 * @param code numeric value of the identified code (100-9999)
	 * @return true if the code is 3-4 digits long, false otherwise
	 */
	public static boolean isValidCode(int code) {
		return code >= 100 && code <= 9999;
	}

	/*** EXTRA METHODS ***/
	/**
	 * Helper method used internally by setter methods to verify that 
	 * a given candidate value is one of the allowed/valid options defined in a constant array.
	 * 
	 * @param allowedValues array of permitted values (e.g. VALID_SEVERITY or VALID ORIGIN)
	 * @param candidate the value being validated before assignment
	 * @return true if candidate matches exactly one of the allowed/valid values, false otherwise
	 */
	private static boolean isInArray(String[] allowedValues, String candidate) { 
        if (allowedValues == null || candidate == null) { 
            return false; 
        }

        //from this point, compiler knows our array exists; proceed below
        int location = 0;
        boolean isPresent = false; //false bc we haven't found it yet

        while (!isPresent && location < allowedValues.length) { 
            isPresent = allowedValues[location].equals(candidate);
            location++;
        }
        return isPresent;
    }

	/**
	 * Generates a random integer code with either 3 or 4 digits.
	 * Uses `Math.Random()` to produce a random value
	 * 
	 * @return an integer between 100-9999, representing a random 3- or 4-digit error code
	 */
	public static int generateRandomCode() {
		if (Math.random() < 0.5) {
			//exactly 3 digits 100-999
			return (int) (Math.random() * 900) + 100;
		} else {
			//exactly 4 digits 1000-9999
			return (int) (Math.random() * 9000) + 1000;
		}
	}
	
	


}