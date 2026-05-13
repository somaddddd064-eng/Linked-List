public class SLLMain17 {
    public static void main(String[] args) {
        SingleLinkedList17 sll = new SingleLinkedList17();

        Student17 std1 = new Student17("001", "Student 1", "TI-1I", 3.89);
        Student17 std2 = new Student17("002", "Student 2", "TI-1I", 3.45);
        Student17 std3 = new Student17("003", "Student 3", "TI-1I", 3.20);
        Student17 std4 = new Student17("004", "Student 4", "TI-1I", 3.00);

        // Uji Coba Eksperimen 1
        sll.print(); // Harusnya kosong
        sll.addFirst(std4);
        sll.print();
        sll.addLast(std1);
        sll.print();
        sll.insertAfter(std3, "Student 4");
        sll.insertAt(2, std2);
        sll.print();

        // Uji Coba Eksperimen 2
        System.out.println("Data at index 1 is:");
        Student17 data = sll.getData(1);
        if (data != null) data.print();

        int idx = sll.indexOf("Student 1");
        System.out.println("Student 1 is located at index: " + idx);

        sll.removeFirst();
        sll.removeLast();
        sll.print();
        sll.removeAt(0);
        sll.print();
    }
}