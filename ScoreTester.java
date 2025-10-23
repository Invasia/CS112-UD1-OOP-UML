public class ScoreTester {
    public static void main(String[] args) {
        ScoreTesterHelper sTest = new ScoreTesterHelper();
        int[] scores = { 20, 17, 13, 11, 8, 5, 0, 21, -10 };
        
        System.out.println("\n==============================================");
        System.out.println("TESTING diagnose() and advice():");
        System.out.println("==============================================\n");

        for (int score : scores) {
            System.out.printf("Score: %2d -> Diagnosis: %-45s | Advice: %s%n", score, sTest.diagnose(score),
                                sTest.advice(score)); //we must revise this
        }
    }
}
