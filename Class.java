class Student{
    int id;
    String name;

    void display(){
        System.out.println(id + " " + name);
    }
}


 class Class {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.id = 10;
        s1.name = "Dinesh";
        
        s1.display();
    
    }
    
}
