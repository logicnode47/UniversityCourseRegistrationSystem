class Main {
    public static void main(String[] args) {
        //Task1 :Test student list operations.
        Student s1 = new Student(101 , "Ali" , "Computer Engineering" , 3.45 , 60 );
        Student s2 = new Student ( 102 , "Ayşe" , "Software Engineering" , 3.20 , 55);
        Student s3 = new Student ( 103 , "Mehmet", "Computer Engineering" , 3.75 , 70);
        Student s4 = new Student ( 104 , "Zeynep" , "Computer Engineering" , 3.60 , 60);
        Student s5 = new Student ( 105 , "Can" , "Software Engineering" , 2.85 , 60);
        StudentList list = new StudentList();
        list.addStudent(s1);
        list.addStudent(s2);
        list.addStudent(s3);
        list.addStudent(s4);
        list.addStudent(s5);
        System.out.println("Before removing");
        list.printList();
        list.removeStudent(102);
        System.out.println("After removing");
        list.printList();
        Student found = list.findStudent(104);
        if(found != null){
            found.printInfo();
        }else{
            System.out.println("Student not found");

        }
        list.printList();
        //Task2 :Test course registration queue operations
        RegistrationQueue queue = new RegistrationQueue();
        RegistrationRequest r1 = new RegistrationRequest(101 , "CENG 101" , 1000L);
        RegistrationRequest r2 = new RegistrationRequest(102 , "MATH 201" , 2000L);
        RegistrationRequest r3 = new RegistrationRequest(103 , "PHYS 101" , 3000L);
        RegistrationRequest r4 = new RegistrationRequest(104 , "CENG 202" , 4000L);
        RegistrationRequest r5 = new RegistrationRequest(105 , "MATH 203" , 5000L);
        RegistrationRequest r6 = new RegistrationRequest(106 , "CENG 203" , 6000L);
        RegistrationRequest r7 = new RegistrationRequest(107 , "PHYS 102" , 7000L);
        RegistrationRequest r8 = new RegistrationRequest(108 , "SENG 211" , 8000L);
        queue.enqueue(r1);
        queue.enqueue(r2);
        queue.enqueue(r3);
        queue.enqueue(r4);
        queue.enqueue(r5);
        queue.enqueue(r6);
        queue.enqueue(r7);
        queue.enqueue(r8);

        System.out.println("Before dequeue: ");
        queue.printQueue();
        queue.dequeue();
        queue.dequeue();
        queue.dequeue();

        System.out.println("After dequeue: ");
        queue.printQueue();
        System.out.println("Queue size: " + queue.size());








    }
}
