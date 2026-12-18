package homework_6;

public class Accountant implements Print_prof {
    private String name_prof = "Accountant";

    @Override
    public void print_proffesional() {
        System.out.println(name_prof);
    }
}
