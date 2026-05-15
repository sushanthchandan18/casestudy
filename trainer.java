
package caseStudy;
class trainer extends person {
    int trainerId;
    String specialization;
    int fee = 1000;
    trainer(int trainerId, String name, String specialization) {
        super(name);
        this.trainerId = trainerId;
        this.specialization = specialization;
    }
    void suggestPlan(member m, plan p) {
        m.assignPlan(p, true);
        System.out.println("Trainer assigned the plan.");
    }
    void display() {
        System.out.println("Trainer: " + name);
    }
}