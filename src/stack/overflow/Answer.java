package stack.overflow;

import java.util.List;

public class Answer implements Commentable, Votable{

    private String id;
    private User user;
    private String content;
    private Question question;
    private boolean isAccepted;
    private List<Vote> votes;
    private List<Comment> comments;

    @Override
    public void addComment(Comment comment) {

    }

    @Override
    public List<Comment> getComments() {
        return comments;
    }

    @Override
    public void vote(User voter, VoteType voteType) {

    }

    @Override
    public int getVoteCounts() {
        return 0;
    }



}
