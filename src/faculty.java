public class faculty {
    public static void main(String[] args) {

        student marko = new student ("marko", "markić", 20, "male", 2);
        student iva = new student("iva", "ivić", 21, "female", 3);

        professor darko = new professor("darko", "darkić", 39, "male", "management");
        professor marija = new professor("marija", "marić", 34, "female", "finance");

        System.out.println(marko);
        marko.getRoleDescription();
        System.out.println(iva);
        iva.getRoleDescription();
        System.out.println(darko);
        darko.getRoleDescription();
        System.out.println(marija);
        marija.getRoleDescription();
    }
}