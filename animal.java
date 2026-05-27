interface  animal{
    void animalsound();
}   
    
        class dog implements animal{
            public void animalsound(){
            System.out.println("dog barks");
        }

    
            
    }
    class cat implements animal{
            public void animalsound(){
            System.out.println("meow meow");
        }

    
           
    }

    
class main{
        public static void main(String[] args){
        dog d =new dog();
       d.animalsound();

       cat c=new cat();
       c.animalsound();

    }
}

