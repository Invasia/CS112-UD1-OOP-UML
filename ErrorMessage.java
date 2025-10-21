/**
 * ErrorMessage.java - Represents a mock error message formatted in the within a quiz question
 * 
 * 
 * Class Invariant:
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
 * - retryable : boolean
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

	/*** INSTANCE VARIABLES ***/
	private int code;
	private String title;
	private String details;
	private String severity;
	private boolean retryable;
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
	 *
	 */
	public ErrorMessage(int code, String title, String details, String severity, boolean retryable, String origin) {
		if (!this.setAll(code, title, details, severity, retryable, origin)) {
			System.out.println("ERROR: bad data given to full constructor. Shutting down...");
			System.exit(0);
		}
	}


	/**
	 * Copy constructor builds object with all data from Card object provided. No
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
	 * TEMPORARY setALL() version
	 * Bypasses validation and directly assigns all instance variables.
	 * Returns true so constructors don't exit early.
	 * This means we must refactor later in final version!
	 * 
	 * 
	 * @param code
	 * @param title
	 * @param details
	 * @param severity
	 * @param retryable
	 * @param origin
	 * @return
	 */
	public boolean setAll(int code, String title, String details, String severity, boolean retryable, String origin) {
		if (code <= 0 || code > 9999) return false;
		if (title == null || title.isEmpty()) return false;
		if (details == null || details.isEmpty()) return false;
		if (severity == null || severity.isEmpty()) return false; // later: restrict to LOW/MEDIUM/HIGH
		if (origin == null || origin.isEmpty()) return false;
		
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
	

	/*** EXTRA METHODS ***/


}