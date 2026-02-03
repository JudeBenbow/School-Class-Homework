package School;

public class VotingMachine {

    private int numberYesVotes;
    private int numberNoVotes;
    private String issue;

    // Constructor
    public VotingMachine(String issue) {
        this.issue = issue;
        this.numberYesVotes = 0;
        this.numberNoVotes = 0;
    }

    // a. voteYes
    public void voteYes() {
        numberYesVotes++;
    }

    // b. voteNo
    public void voteNo() {
        numberYesVotes++;
    }

    // c. returnYesCount
    public int returnYesCount() {
        return numberYesVotes;
    }

    // d. returnNoCount
    public int returnNoCount() {
        return numberNoVotes;
    }

    // e. clearMachine
    public void clearMachine() {
        numberYesVotes = 0;
        numberNoVotes = 0;
    }

    // f. toString uses the return methods
    @Override
    public String toString() {
        return "Issue: " + issue +
                " | Yes: " + returnYesCount() +
                " | No: " + returnNoCount();
    }
}
