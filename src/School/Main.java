package School;

public class Main {
    public static void main(String[] args) {

        Student s1 = new Student("Jude", 12345);
        Student s2 = new Student("Alice", 67890);

        System.out.println(s1);
        System.out.println(s2);

        // Test changeName
        s1.changeName("Jordan");
        System.out.println(s1);

        Student auto1 = new Student("Sam");
        Student auto2 = new Student("Lily");
        Student auto3 = new Student("Marcus");

        System.out.println(auto1);
        System.out.println(auto2);
        System.out.println(auto3);

        Student bob1 = new Student("Bob Smith", 971);
        Student bob2 = new Student("Bob Jones", 4321);

        System.out.println(bob1.precedesById(bob2));
        System.out.println(bob2.precedesById(bob1));

        Course c1 = new Course("CS", 201, 3);
        Course c2 = new Course("MATH", 150, 4);

        System.out.println(c1);
        System.out.println(c2);

        VotingMachine vm = new VotingMachine("Should school lunch be free?");

        vm.voteYes();
        vm.voteYes();
        vm.voteNo();

        System.out.println(vm);

        vm.clearMachine();

        System.out.println(vm);
    }
}
