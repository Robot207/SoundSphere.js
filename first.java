import java.io.*;

class Number{
    int num1;
    int num2;
    
    void getNum() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter first number: ");
        num1 = Integer.parseInt(br.readLine());

        System.out.print("Enter second number: ");
        num2 = Integer.parseInt(br.readLine());
    }

    void max(){

        if(num1 > num2){
            System.out.printf("The Maximum out of the given two: %d\n", num1);
        }else{
            System.out.printf("The Maximum out of the given two: %d\n", num2);
        } 

    }
}

class Main{
    public static void main(String[] args) throws IOException {
        Number number = new Number();

        number.getNum();
        number.max();
    }
}
