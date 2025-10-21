/**
 * ErrorMessage.java - Represents a mock error message formatted in the within a quiz question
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
			this.setAll(original.code, original.title, original.details, original.severity, original.retryable, original.origin);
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
			this.code = ErrorMessage.generateRandomCode();
			return false;
		}
	}


	/**
	 * Sets the label or title describing the error type (e.g. "Bad Request").
	 * 
	 * @param title
	 * @return
	 */
	/*public boolean setTitle(String title) {
		//FIXME
		return true;
	}*/


	/**
	 * Sets a detailed, human-readable explaination of what went wrong
	 * 
	 * @param details
	 * @return
	 */
	/*public boolean setDetails(String details) {
		//FIXME
		return true;
	}*/


	/**
	 * Sets the level of severity/seriousness of the error
	 * Valid cases being three types only: LOW, MEDIUM, or HIGH
	 * 
	 * @param severity
	 * @return
	 */
	/*public boolean setSeverity(String severity) {
		//FIXME
		return true;
	}*/

	/**
	 * Sets whether the operation can be retried
	 * 
	 * @param retryable
	 * @return
	 */
	/*public boolean setRetryable(boolean retryable) {
		//FIXME
		return true;
	}*/

	/**
	 * Sets the source or component that raised the error
	 * Valid cases being three types only: NETWORK, FILE, or ERROR
	 * 
	 * @param origin
	 * @return
	 */
	/*public boolean setOrigin(String origin) {
		//FIXME
		return true;
	}*/

	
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
		
		this.code = code;
		this.title = title;
		this.details = details;
		this.severity = severity;
		this.retryable = retryable;
		this.origin = origin;
		return true;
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
	 * Generates a random integer code with either 3 or 4 digits.
	 * Uses `Math.Random()` to produce a random value
	 * 
	 * @return an integer between 100-9999, representing a random 3- or 4-digit error code
	 */
	public static int generateRandomCode() {
		if (Math.random() < 0.5) {
			//exactly 3 digits 100-999
			return (int)(Math.random() * 900) + 100;
		} else {
			//exactly 4 digits 1000-9999
			return (int)(Math.random() * 9000) + 1000;
		}
	}


}