public class copilot {
  static double average(int[] marks) {
    int sum = 0;
    for (int mark : marks) {
      sum += mark;
    }
    return (double) sum / marks.length;
  }

  public static void main(String[] args) {
    int[] marks = {80, 90, 70};
    System.out.println(average(marks));
  }
}
