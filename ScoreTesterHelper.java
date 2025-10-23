public class ScoreTesterHelper extends ErrorMessage {
    
    public ScoreTesterHelper() {
        super(999, "Test", "Testing diagnose/advice methods", "LOW", false, "UserError");
    }

    @Override
    public String getPrompt() {
        return "Placeholder prompt";
    }

    @Override
    public String[] getChoices() {
        return new String[]{"A", "B", "C"};
    }

    @Override
    public int getCorrectChoiceIndex() {
        return 0;
    }


}
