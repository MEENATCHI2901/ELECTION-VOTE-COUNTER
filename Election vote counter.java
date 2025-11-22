import java.util.*;

public class ElectionVoteCounter {
    private HashMap<String, Integer> candidateVotes = new HashMap<>();
    private HashSet<String> votedVoters = new HashSet<>();
    private boolean votingActive = false;

    public void addCandidate(String name) {
        if (!votingActive) {
            candidateVotes.putIfAbsent(name, 0);
        } else {
            System.out.println("Cannot add candidates after voting has started!");
        }
    }

    public void startVoting() {
        votingActive = true;
        System.out.println("Voting started! Candidates: " + candidateVotes.keySet());
    }

    public void castVote(String voterId, String candidate) {
        if (!votingActive) {
            System.out.println("Voting has not started yet.");
            return;
        }
        if (!candidateVotes.containsKey(candidate)) {
            System.out.println("No such candidate.");
            return;
        }
        if (votedVoters.contains(voterId)) {
            System.out.println("Voter " + voterId + " has already voted.");
            return;
        }
        candidateVotes.put(candidate, candidateVotes.get(candidate) + 1);
        votedVoters.add(voterId);
        System.out.println("Vote cast for " + candidate + " by voter " + voterId);
    }

    public void showStandings() {
        System.out.println("--- Current Standings ---");
        for (Map.Entry<String, Integer> entry : candidateVotes.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " votes");
        }
    }

    public void endVotingAndShowWinners() {
        votingActive = false;
        int maxVotes = candidateVotes.values().stream().max(Integer::compareTo).orElse(0);
        List<String> winners = new ArrayList<>();
        for (String candidate : candidateVotes.keySet()) {
            if (candidateVotes.get(candidate) == maxVotes) {
                winners.add(candidate);
            }
        }
        System.out.println("Voting ended!");
        System.out.println("Winner(s): " + String.join(", ", winners) + " with " + maxVotes + " votes.");
    }

    public void resetElection() {
        candidateVotes.clear();
        votedVoters.clear();
        votingActive = false;
        System.out.println("Election reset. Ready for new setup.");
    }

    // Demo interaction
    public static void main(String[] args) {
        ElectionVoteCounter election = new ElectionVoteCounter();
        Scanner scanner = new Scanner(System.in);

        // Setup phase
        System.out.println("Admin: Add candidates (type DONE when finished):");
        while (true) {
            String candidate = scanner.nextLine();
            if ("DONE".equalsIgnoreCase(candidate)) break;
            election.addCandidate(candidate);
        }

        election.startVoting();
        while (true) {
            System.out.print("Enter voter ID (or END to finish voting): ");
            String voterId = scanner.nextLine();
            if ("END".equalsIgnoreCase(voterId)) break;

            System.out.print("Enter candidate name: ");
            String candidate = scanner.nextLine();
            election.castVote(voterId, candidate);

            election.showStandings();
        }

        election.endVotingAndShowWinners();
        // To reset, call: election.resetElection();
        scanner.close();
    }
}
