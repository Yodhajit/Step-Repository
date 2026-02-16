class divide_pen {
     public static void main(String[] args) {
         int pen = 14;
         int students = 3;
         int pen_per_student = pen / students;
         int remaining_pen = pen % students;
         System.out.println("The pen per student is " + pen_per_student + " and the remaining pen not distributed is " + remaining_pen );
     }
}