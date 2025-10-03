package myartoym;

public class Zad1 {
    private String name;
    private String email;
    private char gender;


    public Zad1(String name, String email, char gender)  {
        this.name = name;
        this.email = email;
        this.gender = gender;
}
    public String getName() { return name; }
    public String getEmail() { return email; }
    public char getGender() { return gender; }

    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        char g = Character.toLowerCase(gender);
        if (g != 'm' && g != 'f' && g != 'v') g = 'v';
         return "Автор - " + name + " (" + g + ") " + email;
    }
}
