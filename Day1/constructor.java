class constructor{
    String name;
    int age;

    public constructor(String n,int a) {
        name = n;
        age = a;
        
    }

    public void display(){
        System.out.println("Name of the candidate: "+name);
        System.out.println("Age of the candidate: "+age);
    }


    public static void main(String[] args) {
        constructor c = new constructor("Moshek",22);
        c.display();
    }
    
}