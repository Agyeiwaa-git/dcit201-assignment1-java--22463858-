//LUKEISHIA OSEI AGYEIWA,22463858,Q3

public class Intern extends Employee {
  public Intern(String name, String staffId) {
        super(name, staffId, 1200.0);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}

