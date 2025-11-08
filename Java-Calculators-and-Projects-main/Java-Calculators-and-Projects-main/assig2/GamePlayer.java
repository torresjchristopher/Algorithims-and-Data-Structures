public class GamePlayer {


    public int totalTries, totalOpt, totalSuccess, totalRounds, totalFailures;
    public double ratio;
    public static String username;

    public GamePlayer(String pName){
        totalTries = 0; totalOpt = 0; totalSuccess = 0; totalRounds = 0; totalFailures = 0; ratio = 1;
        username = pName;
    }

    public GamePlayer (String pName, int rounds, int success, int opt, int tries){
        totalRounds = rounds; totalSuccess = success; totalOpt = opt; totalTries = tries;
        ratio = (double)totalTries/(double)totalOpt;
        username = pName;
    }

    public String toStringFile(){
        return totalRounds + "\n" + totalSuccess + "\n" + totalOpt + "\n" + totalTries;
    }

    public String getName(){
        return username;
    }

    public void success (int tries, int opt){

        totalTries += tries;
        totalOpt += opt;
        totalSuccess += 1;
        totalRounds += 1;
        ratio = (double)totalTries/(double)totalOpt;
    }

    public void failure(){
        totalFailures += 1;
        totalRounds += 1;
        ratio = (double)totalTries/(double)totalOpt;
    }

    public String toString (){
        return "Name:\t" + username + "\nSuccesses:\t" + totalSuccess + "\nFailures:\t" + totalFailures + "\nRatio (Successes Only):\t" + ratio;
    }
}
