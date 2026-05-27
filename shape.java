 public class shape{
void draw(){
        System.out.println("shapes");
     }
 }
    class circle extends shape{
        void draw(){
            System.out.println("drawing  circle");
        }
    }
    class rectangle extends shape{
        void draw(){
            System.out.println("drawing rectangle");
        }
    }
 class sha{
        public static void main(String[] args){
         shape obj=new circle();
        obj.draw();
                 shape obj2=new rectangle();
                 obj2.draw();

        }
    }

    