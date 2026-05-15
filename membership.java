package caseStudy;
class Membership {
    String type;
    int duration = 1;
    int fee = 500;

    Membership(String type) {
        this.type = type;
    }

    void displayMembership() {
        System.out.println("Membership: " + type);
        System.out.println("Duration: " + duration + " month");
        System.out.println("Gym Fee: ₹" + fee);
    }
}