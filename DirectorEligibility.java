public class DirectorEligibility {
    public static void main(String[] args) {

        int age = 35;

        if (age > 30) {
            System.out.println("The person can direct movies for OTT platforms.");
        } else if (age > 18) {
            System.out.println("The person can become a director.");
        } else {
            System.out.println("The person is not eligible.");
        }

    }
}
