/**
 * FileError.java - Represents a type of (mock) error message that will be later 
 * formatted into a question for the Error Message Quiz program
 * 
 * This class stores information about an error code by including its numeric code, title, short-detailed description,
 * severity level, whether the operation can be retried, and where the error originated from.
 * 
 * 
 * Class Invariant:
 * - code must be between 100 and 9999 (3-4 digits)
 * - title and details must not be null or empty
 * - severity must be one of the following exact values: "LOW", "MEDIUM", "HIGH"
 * - origin must be one of the following exact values: "NetworkError", "FileError", "UserError"
 * - if severity is "HIGH", retryable cannot be set to true
 * 
 *
 * @author Janelle Yambao <janelleyambao@gmail.com>
 * @version 1.0
 */

/*
 * UML CLASS DIAGRAM:
 * -------------------------------------------------------
 *  FileError
 * -------------------------------------------------------
 *
 * -------------------------------------------------------
 * + FileError()
 * + FileError(code : int, title : String, details : String, severity : String, retryable : boolean, origin  : String)
 * + FileError(original : FileError)
 * -------------------------------------------------------
 */

public class FileError extends ErrorMessage {
    /*** CONSTANT VARIABLES ***/
	public static final int DEFAULT_CODE = 401;
	public static final String DEFAULT_TITLE = "Authentication Denied";
	public static final String DEFAULT_DETAILS = "User entered the wrong password for the 17th time, then realized Caps Lock was on.";
	public static final String DEFAULT_SEVERITY = "MEDIUM";
	public static final boolean DEFAULT_RETRYABLE = true;
	public static final String DEFAULT_ORIGIN = "UserError";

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
	public FileError() {
		this(FileError.DEFAULT_CODE, FileError.DEFAULT_TITLE, FileError.DEFAULT_DETAILS, FileError.DEFAULT_SEVERITY,
				FileError.DEFAULT_RETRYABLE, FileError.DEFAULT_ORIGIN);
		
	}

	/**
	 * Full constructor builds object with all data for instance variables provided.
	 * If arguments are not valid, program shuts down with error message
	 * 
	 * @param code      	3-4 digit integer error code (100-9999)
	 * @param title     	short label describing the error
	 * @param details   	detailed description of what went wrong
	 * @param severity  	the level of seriousness of an error
	 * @param retryable 	whether the operation can be retried
	 * @param origin 		the source of the error
	 */
	public FileError(int code, String title, String details, String severity, boolean retryable, String origin) {
		super(code, title, details, severity, retryable, origin);
	}

	/**
	 * Copy constructor builds object with all data from ErrorMessage object provided. No
	 * changes made to original object, no shallow copying
	 *
	 * @param original ErrorMessage object to be copied
	 */
	public FileError(FileError original) {
		super(original);
	}

	/*** MUTATOR METHODS (SETTERS) ***/
	

	/*** ACCESSOR METHODS (GETTERS) ***/
	

	/*** OTHER REQUIRED METHODS ***/

	
	/*** VALIDITY METHODS ***/


	/*** EXTRA METHODS ***/
	

}
