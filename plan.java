package caseStudy;
class plan {
    int planId;
    String goal;
    String workoutDetails;
    String dietDetails;
    int planFee;

    plan(int planId, String goal) {
        this.planId = planId;
        this.goal = goal;

        if (goal.equalsIgnoreCase("bulk")) {
            workoutDetails = "Heavy weight training";
            dietDetails = "High protein diet";
            planFee = 3000;
        } 
        else if (goal.equalsIgnoreCase("cut")) {
            workoutDetails = "Cardio + light weights";
            dietDetails = "Low calorie diet";
            planFee = 2500;
        } 
        else {
            workoutDetails = "Mixed training";
            dietDetails = "Balanced diet";
            planFee = 2000;
        }
    }
    void displayPlan() {
        System.out.println("Goal: " + goal);
        System.out.println("Workout: " + workoutDetails);
        System.out.println("Diet: " + dietDetails);
        System.out.println("Plan Fee: ₹" + planFee);
    }
}
