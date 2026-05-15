package caseStudy;
import java.util.*;
class gym {
    private ArrayList<member> members = new ArrayList<>();
    void addMember(member m) {
        members.add(m);
    }
    ArrayList<member> getMembers() {
        return members;
    }
    void showMembers() {
        for (member m : members) {
            m.display();
        }
    }
}     
   
         

