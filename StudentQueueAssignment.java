public class StudentQueueAssignment {
    NodeAssignment front, rear;
    int size;

    public StudentQueueAssignment() {
        front = rear = null;
        size = 0;
    }

    // Cek apakah antrean kosong [cite: 420]
    public boolean isEmpty() {
        return front == null;
    }

    // Tambah mahasiswa ke antrean (Enqueue) [cite: 421]
    public void enqueue(StudentAssignment std) {
        NodeAssignment newNode = new NodeAssignment(std);
        if (isEmpty()) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
        System.out.println(std.name + " berhasil masuk antrean.");
    }

    // Panggil mahasiswa berikutnya (Dequeue) [cite: 422]
    public void dequeue() {
        if (isEmpty()) {
            System.out.println("Antrean kosong, tidak ada mahasiswa yang dipanggil.");
            return;
        }
        System.out.println("Memanggil mahasiswa: " + front.data.name);
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;
    }

    // Tampilkan mahasiswa pertama dan terakhir [cite: 423]
    public void peek() {
        if (!isEmpty()) {
            System.out.print("Paling depan: ");
            front.data.print();
            System.out.print("Paling belakang: ");
            rear.data.print();
        } else {
            System.out.println("Antrean kosong.");
        }
    }

    // Cek total jumlah mahasiswa [cite: 424]
    public void displaySize() {
        System.out.println("Total mahasiswa dalam antrean: " + size);
    }

    // Kosongkan antrean [cite: 420]
    public void clear() {
        front = rear = null;
        size = 0;
        System.out.println("Antrean telah dikosongkan.");
    }
}