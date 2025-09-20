package se.jensen.bassimdurzi.dicegame;

public class Player {
    private String firstName;
    private String lastName;
    private int score = 0;


    public void setFirstName(String firstName) {
        if (firstName == null || firstName.trim().isEmpty()) {
            throw new IllegalArgumentException("FIRST NAME can't be empty");
        }
        this.firstName = firstName.trim();
    }

    public void setLastName(String lastName) {
        if (lastName == null || lastName.trim().isEmpty()) {
            throw new IllegalArgumentException("LAST NAME can't be empty");
        }
        this.lastName = lastName.trim();
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public int getScore() {
        return score;
    }

    public void addScore(int rollResult) {
        this.score += rollResult;
    }

    public void resetScore() {
        this.score = 0;
    }
}
