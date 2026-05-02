public class TennisGame1 implements TennisGame {
    private int m_score1 = 0;
    private int m_score2 = 0;
    private final String player1Name;
    private final String player2Name;

    public TennisGame1(String player1Name, String player2Name) {
        this.player1Name = player1Name;
        this.player2Name = player2Name;
    }

    public void wonPoint(String playerName) {
        if ("player1".equals(playerName)) m_score1 += 1;
        else m_score2 += 1;
    }

    public String getScore() {
        StringBuilder score = new StringBuilder();

        if (m_score1 == m_score2) {
            score = new StringBuilder(switch (m_score1) {
                case 0 -> "Love-All";
                case 1 -> "Fifteen-All";
                case 2 -> "Thirty-All";
                default -> "Deuce";
            });
        } else if (m_score1 >= 4 || m_score2 >= 4) {
            score = getDeuceResult();
        } else {
            score.append(getScoreName(m_score1));
            score.append("-");
            score.append(getScoreName(m_score2));
        }

        return score.toString();
    }

    private String getScoreName(int tempScore) {
        return switch (tempScore) {
            case 0 -> "Love";
            case 1 -> "Fifteen";
            case 2 -> "Thirty";
            case 3 -> "Forty";
            default -> "";
        };
    }

    private StringBuilder getDeuceResult() {
        int minusResult = m_score1 - m_score2;

        if (minusResult == 1) return new StringBuilder("Advantage player1");
        else if (minusResult == -1) return new StringBuilder("Advantage player2");
        else if (minusResult >= 2) return new StringBuilder("Win for player1");
        else return new StringBuilder("Win for player2");
    }
}
