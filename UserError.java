/**
 * UserError.java - Represents a type of (mock) error message that will be later 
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
 *  UserError
 * -------------------------------------------------------
 *
 * -------------------------------------------------------
 * + UserError()
 * + UserError(code : int, title : String, details : String, severity : String, retryable : boolean, origin  : String)
 * + UserError(original : UserError)
 * -------------------------------------------------------
 */

public class UserError extends ErrorMessage {
	/*** CONSTANT VARIABLES ***/
	/*** QUESTION BANK FOR UserError ***/
	//Recall parallel arrays refers to two or more arrays of the same size whose idices are closely related + order matters!
	private static final int[] CODES = { 101, 230, 999, 123 };
	private static final String[] TITLES = {
		"Forgot Attachment",
		"Caps Lock Mishap",
		"Unknown Command",
		"Message Sent to Wrong Chat",
		"Reply-All Disaster"
	};
	private static final String[] DETAILS = {
		"You pressed send without attaching the file.",
		"Caps Lock was on during password entry.",
		"You typed an invalid command.",
		"Oops! You sent a message to the wrong person.",
		"You accidentally emailed the entire company.",
	};
	 
	private static final String[] PROMPTS = {
		"What does this usually mean?",
		"What's the fix?",
		"Why did this happen?",
		"What should you do next?",
		"What's your next move?",
	};

	private static final String[] CHOICES = {
		{"", "", ""},
		{"", "", ""},
		{"", "", ""},
		{"", "", ""},
		{"", "", ""},
	};

	private static final int[] CORRECT = {
		0, 0, 0, 2, 1
	};

	private final int index; //which question in this bank
	
	public static final String DEFAULT_SEVERITY = "LOW";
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
	public UserError() {
		this(UserError.CODES[index], UserError.TITLES[index], UserError.DETAILS[index], UserError.DEFAULT_SEVERITY,
				UserError.DEFAULT_RETRYABLE, UserError.DEFAULT_ORIGIN);
		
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
	public UserError(int code, String title, String details, String severity, boolean retryable, String origin) {
		super(code, title, details, severity, retryable, origin);
	}

	/**
	 * Copy constructor builds object with all data from ErrorMessage object provided. No
	 * changes made to original object, no shallow copying
	 *
	 * @param original ErrorMessage object to be copied
	 */
	public UserError(UserError original) {
		super(original);
	}

	/*** MUTATOR METHODS (SETTERS) ***/
	

	/*** ACCESSOR METHODS (GETTERS) ***/
	

	/*** OTHER REQUIRED METHODS ***/

	
	/*** VALIDITY METHODS ***/


	/*** EXTRA METHODS ***/

	//@Override
	public String getPrompt() {
		return PROMPTS[index];
	}

	//@Override
	public String[] getChoices() {
		String[] questionChoices = CHOICES[index];
		String[] copyOfChoices = new String[questionChoices.length];
		System.arraycopy(questionChoices, 0, copyOfChoices, questionChoices.length); //System.arraycopy Copies elements from one array to another efficiently
		return copyOfChoices;
	}

	//@Override
	public int getCorrectChoiceIndex() {
		return CORRECT[index];
	}




}
