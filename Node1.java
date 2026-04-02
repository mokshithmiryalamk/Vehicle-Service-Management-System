package HackathonProject;

public class Node1 {
    
    int VID;
    String OwnerN, STYPE,DATE;
    double Cost;
    int Pri;
    Node1 next;

    Node1(int VID, String DATE, String OwnerN, String STYPE, double Cost, int pri) {
        this.VID = VID;
        this.DATE = DATE;
        this.OwnerN = OwnerN;
        this.STYPE = STYPE;
        this.Cost = Cost;
        this.Pri = pri;
    }
}