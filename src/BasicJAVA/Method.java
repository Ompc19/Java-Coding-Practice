package BasicJAVA;

public class Method {
    public static void main(String[] args) {
        int maths = 90;
        int english = 91;
        int science = 95;
        System.out.println(average(maths,english,science));
    }
    private static double average(int a,int b,int c){
        double average = (a+b+c)/3;
        return average;
    }
}
