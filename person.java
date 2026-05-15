package caseStudy;
abstract class person {
    String name;   
    person(String name) {
        this.name = name;
    }
    abstract void display();
}	