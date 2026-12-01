public class main {
    // I used static method to help me calculate the average and to make the code more readable
    static double averageMark(int [] marks) {
        int sum = 0;
        for (int mark : marks) {
            sum += mark;
        }
        return marks.length == 0 ? 0.0 : (double) sum / marks.length;
    }

    public static void main(String[] args) {
        int count = 0;
        int PASS_MARK = 5;
        int [][] marks = { {10, 8, 9, 3}, {1, 4, 2, 5}, {10, 10, 10, 9}, {1, 1, 1, 2}, {3, 7, 9, 5} };
        for (int i = 0; i < marks.length; ++i){
            System.out.print("Student " + ++count + " marks: ");

            for (int j  = 0; j < marks[i].length; ++j){
                System.out.print(marks[i][j] + " ");
            }
            System.out.println("");

            double average = averageMark(marks[i]);

            System.out.println("Average: " + average);
            if (average >= PASS_MARK){
                System.out.println("PASS");
            } else {
                System.out.println("FAIL");
            }
        }
    }
}

