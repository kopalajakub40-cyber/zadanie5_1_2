import java.io.IOException;
import java.util.Scanner;
import java.util.Collection;

class Main {


    private static void printAllStudents(Service service) {
        try {
            Collection<Student> students = service.getStudents();
            System.out.println("--- Lista Studentów z bazy ---");
            if (students.isEmpty()) {
                System.out.println("Brak studentów w bazie.");
                return;
            }
            for (Student current : students) {
                System.out.println(current.toString());
            }
            System.out.println("------------------------------");
        } catch (IOException e) {
            System.out.println("Wystąpił błąd podczas odczytu danych: " + e.getMessage());
        }
    }


    private static void addStudentFromConsole(Service service, Scanner scanner) {
        try {
            System.out.print("Podaj imię studenta: ");
            String name = scanner.nextLine();

            System.out.print("Podaj nazwisko studenta: ");
            String nazwisko = scanner.nextLine();

            System.out.print("Podaj datę urodzenia studenta: ");
            String dateOfBirth = scanner.nextLine();

            int age = -1;
            boolean validAge = false;
            while (!validAge) {
                System.out.print("Podaj wiek studenta: ");
                try {
                    age = Integer.parseInt(scanner.nextLine());
                    if (age > 0) {
                        validAge = true;
                    } else {
                        System.out.println("Wiek musi być dodatnią liczbą całkowitą.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Nieprawidłowy format wieku. Podaj liczbę.");
                }
            }
            int indexNumber = service.generateNextIndexNumber();
            Student newStudent = new Student(name, nazwisko, age, indexNumber, dateOfBirth); 
            service.addStudent(newStudent);
            System.out.println("Student '" + name + " " + nazwisko + " " + age + " " + indexNumber + " " + dateOfBirth + "' został dodany do bazy.");

        } catch (IOException e) {
            System.out.println("Wystąpił błąd podczas zapisu danych: " + e.getMessage());
        }
    }
    private static void findStudentByIndexFromConsole(Service s, Scanner scanner) {
        System.out.print("Podaj numer indeksu: ");
        try {
            int index = Integer.parseInt(scanner.nextLine());
            Student found = s.findStudentByIndex(index);

            if (found != null) {
                System.out.println("Znaleziono studenta: " + found.toString());
            } else {
                System.out.println("Brak studenta o indeksie: " + index);
            }
        } catch (NumberFormatException e) {
            System.out.println("Błąd: Numer indeksu musi być liczbą!");
        } catch (IOException e) {
            System.out.println("Wystąpił błąd podczas odczytu bazy: " + e.getMessage());
        }
    }
  public static void main(String[] args) {
      Service s = new Service();
      Scanner scanner = new Scanner(System.in);
      String choiceStr = ""; 
      int choice = -1;

      System.out.println("Witaj w Systemie Zarządzania Studentami.");

      while (choice != 0) {
          System.out.println("\n--- MENU ---");
          System.out.println("1. Dodaj nowego studenta");
          System.out.println("2. Wyświetl wszystkich studentów");
          System.out.println("3.Wyszukaj studenta po indeksie");
          System.out.println("0. Zakończ program");
          System.out.print("Wybierz opcję: ");

      
          choiceStr = scanner.nextLine(); 

          try {
         
              choice = Integer.parseInt(choiceStr);
          } catch (NumberFormatException e) {
              choice = -1; 
          }

          switch (choice) {
            case 1:
                addStudentFromConsole(s, scanner); 
                break;
            case 2:
                printAllStudents(s);
                break;
            case 3:
                findStudentByIndexFromConsole(s, scanner);
                break;
            case 0:
                System.out.println("Dziękuję za skorzystanie z programu. Koniec.");
                break;
            default:
                System.out.println("Nieprawidłowa opcja. Spróbuj ponownie.");
          }
      }

      scanner.close();
  }
}