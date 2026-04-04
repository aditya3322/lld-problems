package stack.overflow;

import java.util.List;

public class Question implements Commentable, Votable {

    private String questionId;
    private String userId;
    private List<Answer> answers;
    private List<Comment> comments;
    private List<Vote> votes;
    private String title;
    private String content;
    private Answer acceptedAnswer;
    private List<Tag> tags;


    public void postAnswer(Answer answer) {
        answers.add(answer);
    }

    @Override
    public void addComment(Comment comment) {
        comments.add(comment);
    }

    @Override
    public List<Comment> getComments() {
        return comments;
    }

    @Override
    public void vote(User voter, VoteType voteType) {
        votes.add(new Vote(voter, voteType));
    }

    @Override
    public int getVoteCounts() {
        return 0;
    }
}
