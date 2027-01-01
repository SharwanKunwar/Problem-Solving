/*
    8. Equal teams (prime check)
    A coach wants to split players into equal teams, with at least 2 teams and at least 2 players in each.
    Decide whether it is possible.

    Input: 13
    Output: Not possible (13 is prime)
    Input: 12
    Output: Possible
*/
public class Problem08
{
    int team = 12;
    boolean isPossible = false;

    void splitTeams()
    {
        for(int i=2; i*i<=team; i++){
            if(team%i == 0){
                isPossible = true;
                break;
            }
        }
        if(isPossible){
            System.out.println("Possible");
        }else {
            System.out.println("Not Possible");
        }
    }
}
