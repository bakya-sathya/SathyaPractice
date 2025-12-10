public class VotingElgibility {
    int age;
    public void votElg(int age)
    {
        if(age>=18)
        {
            System.out.println("Is eligible to vote");
        }
        else {
            System.out.println("Not Eligible to vote");
        }
    }

    public static void main(String[] args) {
        VotingElgibility ve = new VotingElgibility();
        ve.votElg(52);
    }
}
