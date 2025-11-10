public abstract class person {

    private String firstName;
    private String lastName;
    private int age;
    private String sex;

    public person(String firstName, String lastName, int age, String sex) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.sex = sex;
    }

    @Override
    public String toString() {
        return "I'm " + firstName +  " " + lastName +  ", " + age + " years old, " + sex + ".";
    }

    public abstract void getRoleDescription ();
}
