package caseStudy;
class member extends person {
    int memberId;
    int age;
    plan plan;
    boolean hasTrainer = false;
    int trainerFee = 0;
    member(int memberId, String name, int age) {
        super(name);
        this.memberId = memberId;
        this.age = age;
    }
    void assignPlan(plan p, boolean trainerAssigned) {
        this.plan = p;
        this.hasTrainer = trainerAssigned;
        if (trainerAssigned) {
            trainerFee = 1000;
        } else {
            trainerFee = 0;
        }
    }
    void display() {
        System.out.println("\n===== MEMBER DETAILS =====");
        System.out.println("ID: " + memberId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        int total = 0;
        if (plan != null) {
            plan.displayPlan();
            total += plan.planFee;
        } else {
            System.out.println("No Plan Assigned");
        }
        if (hasTrainer) {
            System.out.println("Trainer Guidance: Yes");
            System.out.println("Trainer Fee: ₹" + trainerFee);
            total += trainerFee;
        } else {
            System.out.println("Trainer Guidance: No");
        }
        System.out.println("--------------------------------");
        System.out.println("Total Fee: ₹" + total);
    }
}