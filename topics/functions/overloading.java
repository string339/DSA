public class overloading {
    public static void main(String[]args){
        System.out.println(add(2,3));
        System.out.println(add(4.0,3.0));
        System.out.println(add(4,5,6));
    }
    public static int add(int n1,int n2){
        return n1+n2;
    }
    public static double add(double n1,double n2){
        return n1+n2;
    }
    public static int add(int n1,int n2,int n3){
        return n1+n2+n3;
    }
}
