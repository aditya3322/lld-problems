package stack.overflow;

public enum VoteType {

    UPVOTE(1), DOWNVOTE(2);

    final int value;

    VoteType(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }


}
