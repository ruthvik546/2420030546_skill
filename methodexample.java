public class methodexample {
    public int display(){
        System.out.println("hello");
        return 7;
    }
    public static void main(String args[]){
        methodexample ob=new methodexample();
        int b=ob.display();
        System.out.println(b);
        System.out.println(ob.display());
    }
}