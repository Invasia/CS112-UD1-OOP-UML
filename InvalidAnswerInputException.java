public class InvalidAnswerInputException extends RuntimeException {
    public InvalidAnswerInputException(String input, int maxChoices) {
        super("Invalid choice: \"" + input + "\". Enter a letter A-" + (char)('A' + maxChoices - 1) + ".");
    }
}
