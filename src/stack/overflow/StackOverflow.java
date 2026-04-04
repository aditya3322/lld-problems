package stack.overflow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StackOverflow {

    static StackOverflow stackOverflow;
    Map<String, User> userMap = new HashMap<>();
    Map<String, Question> questionMap = new HashMap<>();

    public static StackOverflow getInstance() {
        return new StackOverflow();
    }

    public void addUser(String userName, String email) {

    }

    public void postQuestion(String userId, String title, String question, List<String> tags) {

    }

    public Comment postComment(String userId, Commentable commentable, String content) {
        return null;
    }

    public Answer postAnswer(String userId, String contentId, String questionId) {
        return null;
    }

    public void vote(String userId, Votable votable, Vote vote) {

    }

    public List<Question> searchQuestion(String query) {
        return new ArrayList<>();
    }

    public List<Question> searchQuestionByUser(String userId) {
        return new ArrayList<>();
    }


}
