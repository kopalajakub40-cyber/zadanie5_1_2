public class Student {

    private String Name;
    private String Nazwisko;
    private int Age;
    private int IndexNumber; 
    private String dateOfBirth;

    public Student(String name,String nazwisko, int age, int indexNumber, String dateofbirth) {
        Name = name;
        Nazwisko = nazwisko;
        Age = age;
        IndexNumber = indexNumber;
        dateOfBirth = dateofbirth;
        
    }

    public String GetName() {return Name;}
    public String GetNazwisko() {return Nazwisko;}
    public int GetAge() {return Age;}
    public int GetIndexNumber() {return IndexNumber;} 
    public String GetDateOfBirth() {return dateOfBirth;}

    
    public String toString() {
        return Name + " " + Nazwisko + " " + Integer.toString(Age) + " " + Integer.toString(IndexNumber) + " " + dateOfBirth; 
    }

    public static Student Parse(String str) {
        String[] data = str.split(" ");
        if(data.length != 5) {
            return new Student("Parse", "Error", -1, -1, "Error" );
        }
        return new Student(data[0],data[1], Integer.parseInt(data[2]), Integer.parseInt(data[3]), data[4]);
    }
}