public class student extends person {

    private int year;

    public student(String firstName, String lastName, int age, String sex, int year) {
        super(firstName, lastName, age, sex);
        this.year = year;
    }

    @Override
    public String toString() {
        return super.toString() + " I'm in my " + year + ". year of studies.";
    }

    @Override
    public void getRoleDescription() {
        System.out.println("I'm studying at the Faculty of Economics ");
    }
}
