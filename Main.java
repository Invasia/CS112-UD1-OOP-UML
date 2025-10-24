import java.util.*;

/**
 * ALGORITHM:
 * 1. DECLARE variables: keyboard, playAgain, questionPool, currentQuiz, questionCount, score, questionNumber, summarySource
 * 2. INITIALIZE Scanner and display welcome message
 * 3. PROMPT user to press ENTER to begin quiz
 * 4. DO
 *  a. BUILD a question pool from UserError, NetworkError, and FileError
 *  b. SHUFFLE the pool and LIMIT to 20 questions
 *  c. RESET score and question counters
 *  d. FOR each question in quiz
 *      i.   DISPLAY question number, code, title, details, and choices
 *      ii.  GET and VALIDATE user input for A/B/C
 *      iii. IF input is invalid, THROW and CATCH InvalidAnswerInputException
 *      iv.  IF answer is correct, INCREMENT score and DISPLAY success message
 *           ELSE DISPLAY correct answer and feedback
 *  e. DISPLAY final score, diagnosis, and advice
 *  f. PROMPT user to replay quiz (Y/N), VALIDATE input
 * 5. WHILE user chooses to replay
 * 6. CLOSE Scanner and END program
 */
public class Main {
    public static void main(String[] args) {

        /***** DECLARATION SECTION *****/
        Scanner keyboard;
        List<ErrorMessage> questionPool;
        List<ErrorMessage> currentQuiz;
        int questionCount;
        int score;
        int questionNumber;
        ErrorMessage summarySource;

        /***** INITIALIZATION SECTION *****/
        keyboard = new Scanner(System.in);
        boolean playAgain = true;

        /***** INTRO SECTION *****/
        System.out.println("===============================");
        System.out.println("💥 ERROR MESSAGE QUIZ 💥");
        System.out.println("===============================");
        System.out.println("Welcome back, user.");
        System.out.println("Can YOU survive the daily chaos of tech errors?");
        System.out.println("Type the letter of your answer and press ENTER to progress.");
        System.out.println("\n(Press ENTER to begin)");
        keyboard.nextLine();
        System.out.println();

        /***** INPUT SECTION *****/
        do {
            /***** PROCESSING SECTION *****/
            questionPool = new ArrayList<>();

            for (int i = 0; i < UserError.size(); i++) {
                questionPool.add(new UserError(i));
            }
            for (int i = 0; i < NetworkError.size(); i++) {
                questionPool.add(new NetworkError(i));
            }
            for (int i = 0; i < FileError.size(); i++) {
                questionPool.add(new FileError(i));
            }

            //Shuffle pool
            Collections.shuffle(questionPool);

            //Limit to 20 questions max
            questionCount = Math.min(20, questionPool.size());
            currentQuiz = new ArrayList<>(questionPool.subList(0, questionCount));

            //reset round counters
            score = 0;
            questionNumber = 1;

            /***** OUTPUT SECTION *****/
            for (int i = 0; i < currentQuiz.size(); i++) {
                ErrorMessage currentQuestion = currentQuiz.get(i);

                System.out.println("----------------------------------------------------");
                System.out.println("Question " + questionNumber + " of " + questionCount);
                System.out.println("----------------------------------------------------");
                System.out.println("[" + currentQuestion.getOrigin() + " #" + currentQuestion.getCode() + "]");
                System.out.println(currentQuestion.getTitle());
                System.out.println("\"" + currentQuestion.getDetails() + "\"\n");
                System.out.println(currentQuestion.getPrompt());

                //Display answer choices
                String[] choices = currentQuestion.getChoices();
                char letter = 'A';
                for (int j = 0; j < choices.length; j++) {
                    System.out.println("  " + letter + ") " + choices[j]);
                    letter++;
                }

                //Handle input safely with custom exception
                int pickedIndex = -1;
                while (pickedIndex == -1) {
                    System.out.print("> ");
                    String userInput = keyboard.nextLine().trim();
                    try {
                        pickedIndex = convertLetterToIndex(userInput, choices.length);
                    } catch (InvalidAnswerInputException iaie) {
                        System.out.println("⚠ " + iaie.getMessage());
                    }
                }

                //Grade response
                if (pickedIndex == currentQuestion.getCorrectChoiceIndex()) {
                    score++;
                    System.out.println("✅ Correct!");
                } else {
                    System.out.println("❌ Incorrect!");
                    int correctIndex = currentQuestion.getCorrectChoiceIndex();
                    System.out.println("Correct answer: " + (char) ('A' + correctIndex) + ") " + choices[correctIndex]);
                }

                System.out.println();
                questionNumber++;
            }

            /***** OUTPUT SECTION (Summary) *****/
            System.out.println("----------------------------------------------------");
            System.out.println("🎉 QUIZ COMPLETE 🎉");
            System.out.println("Your Score: " + score + " / " + questionCount);

            //Use any question to access base class methods
            summarySource = (questionCount > 0) ? currentQuiz.get(0) : new UserError(0);
            System.out.println("Diagnosis: " + summarySource.diagnose(score));
            System.out.println("Advice: " + summarySource.advice(score));
            System.out.println("----------------------------------------------------");

            //Replay input validation
            String replayInput = "";
            boolean validReplayInput = false;

            while (!validReplayInput) {
                System.out.print("Take the quiz again? (Y/N): ");
                replayInput = keyboard.nextLine().trim();

                if (replayInput.equalsIgnoreCase("Y")) {
                    playAgain = true;
                    validReplayInput = true;
                } else if (replayInput.equalsIgnoreCase("N")) {
                    playAgain = false;
                    validReplayInput = true;
                } else {
                    System.out.println("⚠ Invalid input. Please enter Y or N.");
                }
            }
            System.out.println();

        } while (playAgain);

        keyboard.close();

    }

    /***** STATIC METHODS *****/

    /**
     * Converts a letter input (A/B/C or a/b/c) into a 0-based index
     * 
     * @param userInput     raw user input from the keyboard
     * @param numChoices    number of available choices for the question
     * @return  0-based index (A=0, B=1, C=2)
     * @throws  InvalidAnswerInputException if the input is invalid
     */
    private static int convertLetterToIndex(String userInput, int numChoices) {
        if (userInput == null || userInput.trim().equals("")) {
            throw new InvalidAnswerInputException(userInput, numChoices);
        }

        //Converts lowercase letters to uppercase before processing
        char c = Character.toUpperCase(userInput.trim().charAt(0));
        int index = c - 'A';

        if (index < 0 || index >= numChoices) {
            throw new InvalidAnswerInputException(userInput, numChoices);
        }
        
        return index;
    }
}