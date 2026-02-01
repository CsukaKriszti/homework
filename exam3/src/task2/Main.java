package task2;

public class Main {
    public static void main(String[] args) {
        System.out.println(MajorityElement.findMajorityElement("aaab"));   // a
        System.out.println(MajorityElement.findMajorityElement("bbb"));   // b

        try {
            System.out.println(MajorityElement.findMajorityElement("aabb"));
        } catch (NoMajorityFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
