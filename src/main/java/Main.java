import java.io.IOException;

class Main {
  public static void main(String[] args) {
    try {
      Service s = new Service();
      s.addStudent(new Student("Krzysztof", "Kowalski", 20, "2006-03-15"));
      s.addStudent(new Student("Janusz", "Nowak", 40, "1986-08-22"));

      var students = s.getStudents();
      for (Student current : students) {
        System.out.println(current.ToString());
      }

      Student found = s.findStudentByName("Krzysztof Kowalski");
      if (found != null) {
        System.out.println("Znaleziono: " + found.ToString());
      } else {
        System.out.println("Nie znaleziono studenta.");
      }
    } catch (IOException e) {
      System.out.println("Błąd pliku: " + e.getMessage());
    }
  }
}