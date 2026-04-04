package stack.overflow;

public class Vote {

    private User user;
    private VoteType voteType;

    public Vote(User user, VoteType voteType) {
        this.user = user;
        this.voteType = voteType;
    }
}
