public class TennisGame3 implements TennisGame {
    private int player1Score;
    private int player2Score;

    private final String player1Name;
    private final String player2Name;

    public TennisGame3(String player1Name, String player2Name) {
        this.player1Name = player1Name;
        this.player2Name = player2Name;
    }

    public String getScore() {
        if (player1Score < 4 && player2Score < 4 && !(player1Score + player2Score == 6)) {
            String[] scoreName = new String[] {"Love", "Fifteen", "Thirty", "Forty"};

            String score = scoreName[player1Score];
            return (player1Score == player2Score)
                    ? score + "-All"
                    : score + "-" + scoreName[player2Score];
        } else {
            if (player1Score == player2Score) return "Deuce";

            String winningPlayer = player1Score > player2Score ? player1Name : player2Name;
            return isDeuceContinue() ? "Advantage " + winningPlayer : "Win for " + winningPlayer;
        }
    }

    private boolean isDeuceContinue() {
        int diff = Math.abs(player1Score - player2Score);
        return diff == 1;
    }

    public void wonPoint(String playerName) {
        if ("player1".equals(playerName)) this.player1Score += 1;
        else this.player2Score += 1;
    }
}
