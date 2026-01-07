import java.util.Scanner;
class Student{
    int no;
    String name;
    void input(int no,String name){
        this.no=no;
        this.name=name;
    }
    void display(){
        System.out.println("RNo: "+no+" Name: "+name);
    }
}
public class P4{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        /*OOPS*/
        Student s[]=new Student[3];
        for(int i=0;i<3;i++){
            System.out.print("Enter No and name:");
            s[i]=new Student();//must
            s[i].input(sc.nextInt(),sc.next());
        }
        for(int j=0;j<3;j++){
            s[j].display();
        }

        
    }
}

