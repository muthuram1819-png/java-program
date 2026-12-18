package polymorphism;

class Examination {

    double calculateResult() {
        return 0;
    }
}

class TheoryExamination extends Examination {

    double written;
    double internal;

    TheoryExamination(double written, double internal) {
        this.written = written;
        this.internal = internal;
    }

    double calculateResult() {
        return (written * 0.80) + (internal * 0.20);
    }
}

class PracticalExamination extends Examination {

    double practical;
    double viva;

    PracticalExamination(double practical, double viva) {
        this.practical = practical;
        this.viva = viva;
    }

    double calculateResult() {
        return (practical * 0.60) + (viva * 0.40);
    }
}

class ProjectExamination extends Examination {

    double project;
    double presentation;

    ProjectExamination(double project, double presentation) {
        this.project = project;
        this.presentation = presentation;
    }

    double calculateResult() {
        return (project * 0.70) + (presentation * 0.30);
    }
}

public class Main3 {

    public static void main(String[] args) {

        Examination[] e = new Examination[3];

        e[0] = new TheoryExamination(90, 80);
        e[1] = new PracticalExamination(85, 90);
        e[2] = new ProjectExamination(95, 85);

        for(int i = 0; i < e.length; i++) {

            System.out.println(
                "Result: " + e[i].calculateResult()
            );
        }
    }
}