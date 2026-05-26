/* create java application where we have 1 abstract class which contain 2 abstract methods 1 defined method and 1 parameterized constructor inherit this class into concrete class and provide  functionality to these methods and invoke all these method and properties under the main method by providing dynamic inputs */



import java.util.Scanner;
abstract class Ab{
static Scanner sc=new Scanner(System.in);
Ab(int a){
System.out.println(a);
}
abstract long m1(double d);
abstract String m2(float b);
boolean m1(int a){
System.out.println(a);
return false;
}
}

class Ab1 extends Ab{
Ab1(int x){
super(x);

}
long m1(double d){
System.out.println(d);
return sc.nextLong();
}
String m2(float b){
System.out.println(b);
return sc.next();
}
public static void main(String[]args){
Ab ob=new Ab1(sc.nextInt());
System.out.println(ob.m1(sc.nextInt()));
System.out.println(ob.m1(sc.nextDouble()));
System.out.println(ob.m2(sc.nextFloat()));
}
} 
