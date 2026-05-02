public class TennisGame4 implements TennisGame {
    int serverScore;
    int receiverScore;
    String server;
    String receiver;

    private static final String[] scores = {"Love", "Fifteen", "Thirty", "Forty"};

    public TennisGame4(String player1, String player2) {
        this.server = player1;
        this.receiver = player2;
    }

    @Override
    public void wonPoint(String playerName) {
        if (server.equals(playerName)) this.serverScore += 1;
        else this.receiverScore += 1;
    }

    @Override
    public String getScore() {
        String result;

        if (isDeuce()) {
            result = getResult("Deuce", "");
        } else if (serverHasWon()) {
            result = getResult("Win for " + server, "");
        } else if (receiverHasWon()) {
            result = getResult("Win for " + receiver, "");
        } else if (serverHasAdvantage()) {
            result = getResult("Advantage " + server, "");
        } else if (receiverHasAdvantage()) {
            result = getResult("Advantage " + receiver, "");
        } else {
            result = getResult(scores[serverScore], scores[receiverScore]);
        }

        return result;
    }

    boolean receiverHasAdvantage() {
        return receiverScore >= 4 && (receiverScore - serverScore) == 1;
    }

    boolean serverHasAdvantage() {
        return serverScore >= 4 && (serverScore - receiverScore) == 1;
    }

    boolean receiverHasWon() {
        return receiverScore >= 4 && (receiverScore - serverScore) >= 2;
    }

    boolean serverHasWon() {
        return serverScore >= 4 && (serverScore - receiverScore) >= 2;
    }

    boolean isDeuce() {
        return serverScore >= 3 && receiverScore >= 3 && (serverScore == receiverScore);
    }

    String getResult(String serverScoreName, String receiverScoreName) {
        if ("".equals(receiverScoreName)) return serverScoreName;
        if (serverScoreName.equals(receiverScoreName)) return serverScoreName + "-All";
        return serverScoreName + "-" + receiverScoreName;
    }
}
