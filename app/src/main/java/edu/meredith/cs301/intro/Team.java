package edu.meredith.cs301.intro;

/**
 * Holds the record of a college sports team for a particular year.
 * The sport is implicit - the design is intended for an application that tracks a single sport.
 */
public class Team implements Comparable<Team> 
{
    private final String collegeName;
    private final String nickname;
    private final int year;
    private int wins;
    private int losses;

    /**
     * Create a team with no win/loss record yet.
     * @param college
     * @param nickname
     * @param year year in which season concluded (e.g. 2021)
     * This class only tracks the record in one sport for one season. Ties are not supported.
     */
    public Team(String college, String nickname, int year) {
        this.collegeName = college;
        this.nickname = nickname;
        this.year = year;
    }

    /**
     * Return the name of the college
     */
    public String getCollegeName() 
    {
        return collegeName;
    }

    /**
     * Returns the team nickname
     */
    public String getNickname() 
    {
        return nickname;
    }

    /**
     * Return the year for the season being recorded
     * @return
     */
    public int getYear() {
        return year;
    }

    public int getWins() {
        return wins;
    }

    /**
     * Set the current team record directly
     * @param wins
     * @param losses
     */
    public void setRecord(int wins, int losses) {
        this.wins = wins;
        this.losses = losses;
    }

    /**
     * Add a win or loss for the team.
     * @param bWin true if the team won, false for loss
     */
    public void recordGame(boolean bWin) {
        if (bWin) this.wins++;
        else this.losses++;
    }

    
    @Override
    public String toString() {
        return "Team [collegeName=" + collegeName + ", nickname=" + nickname + ", year=" + year + "]";
    }

    /**
     * Compute ratio of wins to total games played
     * @return win ratio
     */
    public double winRatio() 
    {
        // IMPORTANT: Take care with int to double conversion.
        int totalGames = this.wins + this.losses;
        double winR = (((double)this.wins)/totalGames);
        return winR;
    }

    /**
     * Rank teams according to ascending win ratios.
     * @apiNote There is nothing preventing comparison of teams from different years.
     */
    @Override
    public int compareTo(Team o) 
    {
        if (this.winRatio() < o.winRatio())
            return -1;
        else if (this.winRatio() > o.winRatio())
            return 1;
        else
            return 0;
    }

}
