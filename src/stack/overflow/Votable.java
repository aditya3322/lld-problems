package stack.overflow;

public interface Votable {

    public void vote(User voter, VoteType voteType);
    public int getVoteCounts();
}
