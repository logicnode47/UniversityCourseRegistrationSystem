// Name Surname: Furkan Bozkurt
// Student ID: 240444038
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
        //Task3:Test drop stack operations.
        DropStack stack = new DropStack();

        DropRecord d1 = new DropRecord(101 , "CENG 201" , 1000L);
        DropRecord d2 = new DropRecord(102 , "MATH 201" , 2000L);
        DropRecord d3 = new DropRecord(103 , "PHYS 101" , 3000L );
        DropRecord d4 = new DropRecord(104 , "CENG 202" , 4000L);
        DropRecord d5 = new DropRecord(105 , "MATH 203" , 5000L );

        //Add five records to the stack.
        stack.push(d1);
        stack.push(d2);
        stack.push(d3);
        stack.push(d4);
        stack.push(d5);
        System.out.println("Before pop: ");
        stack.printStack();

        //Remove the last two records.
        stack.pop();
        stack.pop();

        System.out.println("After pop: ");
        stack.printStack();

        //Task4:Test the university system.
        UniversitySystem system = new UniversitySystem();

        system.addStudent(new Student(201 , "Can" , "Computer engineering" , 3.00 , 60));
        system.addStudent(new Student(202 , "Ece" , "Software engineering" , 3.20 , 70));
        system.addStudent(new Student(203 , "Ali" , "Computer engineering" , 2.70 , 60));
        system.addStudent(new Student(204 , "Mehmet" , "Software engineering" , 2.80 , 55));
        system.addStudent(new Student(205 , "Ayşe" , "Computer engineering" , 3.00 , 80));
        system.addStudent(new Student(206 , "Burak" , "Software engineering" , 3.00 , 75));
        system.addStudent(new Student(207 , "Deniz" , "Computer engineering" , 2.90 , 70));
        system.addStudent(new Student(208 , "Mert" , "Software engineering" , 2.85 , 60));
        system.addStudent(new Student(209 , "Elif" , "Computer engineering" , 3.40 , 55));
        system.addStudent(new Student(210 , "Zeynep" , "Software engineering" , 3.30 , 80));

        system.addRegistrationRequest(new RegistrationRequest(201,"CENG 201" , 1000L));
        system.addRegistrationRequest(new RegistrationRequest(202,"MATH 201" , 2000L));
        system.addRegistrationRequest(new RegistrationRequest(203,"PHYS 201" , 3000L));
        system.addRegistrationRequest(new RegistrationRequest(204,"CENG 201" , 4000L));
        system.addRegistrationRequest(new RegistrationRequest(205,"SENG 201" , 5000L));

        system.addDropRecord(new DropRecord(206 , "MATH 101" , 6000L));
        system.addDropRecord(new DropRecord(207 , "CENG 111" , 7000L));

        System.out.println("====TASK 4====");
        system.processRegistrationRequest();
        system.processRegistrationRequest();
        system.processRegistrationRequest();
        system.processRegistrationRequest();

        system.printSystemState();
        system.printStudentsSorted();









    }
}
