public class professor extends person{
    private String course;

    public professor(String firstName, String lastName, int age, String sex, String course) {
        super(firstName, lastName, age, sex);
        this.course = course;
    }

    @Override
    public String toString() {
        return super.toString() + " I teach "  + course + ".";
    }

    @Override
    public void getRoleDescription() {
        System.out.println("I'm professor at the Faculty of Economics ");
    }
}
