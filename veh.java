abstract class vehicle {
    abstract void start();
}
    class car extends vehicle{
        void start(){
            System.out.println("car starts key");
        }
    }
        class bike extends vehicle{
        void start(){
            System.out.println("bike starts key");
        }
    }
class veh{
        public static void main(String[] args){
        car c1 =new car();
        bike b1=new bike();
        c1.start();
        b1.start();
        

    }
}
