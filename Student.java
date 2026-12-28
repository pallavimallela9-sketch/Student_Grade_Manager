
class Student {
    String name;
    int rollNumber;
    int[] marks;

    Student(String name, int rollNumber, int[] marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    // Calculate total marks
    int calculateTotal() {
        int total = 0;

        for (int mark : marks) {
            total += mark;
        }

        return total;
    }

    // Calculate percentage
    double calculatePercentage() {
        return calculateTotal() / 5.0;
    }

    // Calculate grade
    String calculateGrade() {
        double percentage = calculatePercentage();

        if (percentage >= 90)
            return "A";
        else if (percentage >= 75)
            return "B";
        else if (percentage >= 60)
            return "C";
        else if (percentage >= 40)
            return "D";
        else
            return "F";
    }
}
