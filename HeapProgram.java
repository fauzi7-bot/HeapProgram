import java.util.*;

public class HeapProgram {

    // ─────────────────────────────────────────────────────────────────
    // NODE
    // ─────────────────────────────────────────────────────────────────
    static class Node {
        int id;
        String nama;

        Node(int id, String nama) {
            this.id = id;
            this.nama = nama;
        }

        @Override
        public String toString() {
            return "(" + id + ", '" + nama + "')";
        }
    }

    // ─────────────────────────────────────────────────────────────────
    // MIN-HEAP (id terkecil di root)
    // ─────────────────────────────────────────────────────────────────
    static class MinHeap {
        private final List<Node> heap = new ArrayList<>();

        // Posisi induk / anak
        private int parent(int i) {
            return (i - 1) / 2;
        }

        private int left(int i) {
            return 2 * i + 1;
        }

        private int right(int i) {
            return 2 * i + 2;
        }

        private void swap(int i, int j) {
            Node tmp = heap.get(i);
            heap.set(i, heap.get(j));
            heap.set(j, tmp);
        }

        // Heapify ke atas setelah insert
        private void heapifyUp(int i) {
            while (i > 0 && heap.get(i).id < heap.get(parent(i)).id) {
                swap(i, parent(i));
                i = parent(i);
            }
        }

        // Heapify ke bawah setelah delete
        private void heapifyDown(int i) {
            int smallest = i;
            int l = left(i), r = right(i), n = heap.size();
            if (l < n && heap.get(l).id < heap.get(smallest).id)
                smallest = l;
            if (r < n && heap.get(r).id < heap.get(smallest).id)
                smallest = r;
            if (smallest != i) {
                swap(i, smallest);
                heapifyDown(smallest);
            }
        }

        /** Tambah node baru. */
        public void insert(int id, String nama) {
            heap.add(new Node(id, nama));
            heapifyUp(heap.size() - 1);
            System.out.println("[MinHeap] Insert (" + id + ", '" + nama + "') ✓");
        }

        /** Hapus root (id terkecil). */
        public Node deleteMin() {
            if (heap.isEmpty()) {
                System.out.println("[MinHeap] Heap kosong.");
                return null;
            }
            Node root = heap.get(0);
            int last = heap.size() - 1;
            heap.set(0, heap.get(last));
            heap.remove(last);
            if (!heap.isEmpty())
                heapifyDown(0);
            System.out.println("[MinHeap] Hapus root → " + root);
            return root;
        }

        /** Hapus node berdasarkan ID. */
        public Node deleteById(int targetId) {
            for (int i = 0; i < heap.size(); i++) {
                if (heap.get(i).id == targetId) {
                    Node removed = heap.get(i);
                    int last = heap.size() - 1;
                    heap.set(i, heap.get(last));
                    heap.remove(last);
                    if (i < heap.size()) {
                        heapifyUp(i);
                        heapifyDown(i);
                    }
                    System.out.println("[MinHeap] Hapus id=" + targetId
                            + " ('" + removed.nama + "') ✓");
                    return removed;
                }
            }
            System.out.println("[MinHeap] id=" + targetId + " tidak ditemukan.");
            return null;
        }

        /** Tampilkan seluruh data urut ASCENDING. */
        public void displayAscending() {
            if (heap.isEmpty()) {
                System.out.println("[MinHeap] Heap kosong.");
                return;
            }
            List<Node> sorted = new ArrayList<>(heap);
            sorted.sort(Comparator.comparingInt(n -> n.id));

            System.out.println("\n" + "=".repeat(55));
            System.out.printf("  DATA ASCENDING (Min-Heap) — %d record%n", sorted.size());
            System.out.println("=".repeat(55));
            System.out.printf("  %-5s %-8s %s%n", "No", "ID", "Nama");
            System.out.println("  " + "-".repeat(5) + " " + "-".repeat(8) + " " + "-".repeat(25));
            for (int i = 0; i < sorted.size(); i++) {
                Node n = sorted.get(i);
                System.out.printf("  %-5d %-8d %s%n", i + 1, n.id, n.nama);
            }
            System.out.println("=".repeat(55) + "\n");
        }

        public int size() {
            return heap.size();
        }

        public Node peek() {
            return heap.isEmpty() ? null : heap.get(0);
        }
    }

    // ─────────────────────────────────────────────────────────────────
    // MAX-HEAP (id terbesar di root)
    // ─────────────────────────────────────────────────────────────────
    static class MaxHeap {
        private final List<Node> heap = new ArrayList<>();

        private int parent(int i) {
            return (i - 1) / 2;
        }

        private int left(int i) {
            return 2 * i + 1;
        }

        private int right(int i) {
            return 2 * i + 2;
        }

        private void swap(int i, int j) {
            Node tmp = heap.get(i);
            heap.set(i, heap.get(j));
            heap.set(j, tmp);
        }

        private void heapifyUp(int i) {
            while (i > 0 && heap.get(i).id > heap.get(parent(i)).id) {
                swap(i, parent(i));
                i = parent(i);
            }
        }

        private void heapifyDown(int i) {
            int largest = i;
            int l = left(i), r = right(i), n = heap.size();
            if (l < n && heap.get(l).id > heap.get(largest).id)
                largest = l;
            if (r < n && heap.get(r).id > heap.get(largest).id)
                largest = r;
            if (largest != i) {
                swap(i, largest);
                heapifyDown(largest);
            }
        }

        /** Tambah node baru. */
        public void insert(int id, String nama) {
            heap.add(new Node(id, nama));
            heapifyUp(heap.size() - 1);
            System.out.println("[MaxHeap] Insert (" + id + ", '" + nama + "') ✓");
        }

        /** Hapus root (id terbesar). */
        public Node deleteMax() {
            if (heap.isEmpty()) {
                System.out.println("[MaxHeap] Heap kosong.");
                return null;
            }
            Node root = heap.get(0);
            int last = heap.size() - 1;
            heap.set(0, heap.get(last));
            heap.remove(last);
            if (!heap.isEmpty())
                heapifyDown(0);
            System.out.println("[MaxHeap] Hapus root → " + root);
            return root;
        }

        /** Hapus node berdasarkan ID. */
        public Node deleteById(int targetId) {
            for (int i = 0; i < heap.size(); i++) {
                if (heap.get(i).id == targetId) {
                    Node removed = heap.get(i);
                    int last = heap.size() - 1;
                    heap.set(i, heap.get(last));
                    heap.remove(last);
                    if (i < heap.size()) {
                        heapifyUp(i);
                        heapifyDown(i);
                    }
                    System.out.println("[MaxHeap] Hapus id=" + targetId
                            + " ('" + removed.nama + "') ✓");
                    return removed;
                }
            }
            System.out.println("[MaxHeap] id=" + targetId + " tidak ditemukan.");
            return null;
        }

        /** Tampilkan seluruh data urut DESCENDING. */
        public void displayDescending() {
            if (heap.isEmpty()) {
                System.out.println("[MaxHeap] Heap kosong.");
                return;
            }
            List<Node> sorted = new ArrayList<>(heap);
            sorted.sort((a, b) -> Integer.compare(b.id, a.id));

            System.out.println("\n" + "=".repeat(55));
            System.out.printf("  DATA DESCENDING (Max-Heap) — %d record%n", sorted.size());
            System.out.println("=".repeat(55));
            System.out.printf("  %-5s %-8s %s%n", "No", "ID", "Nama");
            System.out.println("  " + "-".repeat(5) + " " + "-".repeat(8) + " " + "-".repeat(25));
            for (int i = 0; i < sorted.size(); i++) {
                Node n = sorted.get(i);
                System.out.printf("  %-5d %-8d %s%n", i + 1, n.id, n.nama);
            }
            System.out.println("=".repeat(55) + "\n");
        }

        public int size() {
            return heap.size();
        }

        public Node peek() {
            return heap.isEmpty() ? null : heap.get(0);
        }
    }

    // ─────────────────────────────────────────────────────────────────
    // DATA AWAL (100 record dari data100.xlsx)
    // ─────────────────────────────────────────────────────────────────
    static final int[][] IDS = {
            { 5288 }, { 5993 }, { 8689 }, { 8043 }, { 8699 }, { 2156 }, { 4457 }, { 8938 }, { 2618 }, { 9033 },
            { 9971 }, { 3874 }, { 5914 }, { 2398 }, { 3725 }, { 5210 }, { 7363 }, { 7631 }, { 4513 }, { 5656 },
            { 6453 }, { 8783 }, { 8194 }, { 9783 }, { 3685 }, { 4490 }, { 8294 }, { 8563 }, { 1070 }, { 5408 },
            { 8258 }, { 9309 }, { 1138 }, { 2751 }, { 3258 }, { 6402 }, { 7921 }, { 9781 }, { 3818 }, { 5204 },
            { 6119 }, { 1928 }, { 4207 }, { 7255 }, { 5309 }, { 2897 }, { 8028 }, { 1660 }, { 3248 }, { 5641 },
            { 7376 }, { 3525 }, { 4492 }, { 7187 }, { 1305 }, { 6602 }, { 8153 }, { 3561 }, { 5082 }, { 7151 },
            { 7524 }, { 9178 }, { 9817 }, { 4304 }, { 6820 }, { 9151 }, { 3482 }, { 3316 }, { 5192 }, { 7572 },
            { 7660 }, { 9224 }, { 5083 }, { 6362 }, { 6465 }, { 9888 }, { 4159 }, { 4969 }, { 5097 }, { 6271 },
            { 9250 }, { 3409 }, { 4577 }, { 6244 }, { 8612 }, { 4650 }, { 6799 }, { 9298 }, { 4361 }, { 4379 },
            { 6928 }, { 3195 }, { 5741 }, { 6852 }, { 8147 }, { 8902 }, { 8967 }, { 1302 }, { 2363 }, { 6861 }
    };
    static final String[] NAMAS = {
            "pensil", "pulpen", "penghapus", "buku", "sampul", "penggaris", "kertas", "cat",
            "stabilo", "mobil", "motor", "becak", "sepeda", "kereta", "pesawat", "perahu",
            "kapal", "rakit", "kipas", "charger", "peci", "sarung", "sajadah", "smartphone",
            "jam", "televisi", "laptop", "komputer", "mouse", "keyboard", "tablet", "jendela",
            "kaca", "pintu", "kompor", "lemari", "kasur", "ranjang", "bantal", "baju",
            "kaos", "celana", "mukena", "jilbab", "pigura", "antena", "kulkas", "dispenser",
            "meja", "kursi", "kemoceng", "sapu", "gayung", "sabun", "sikat", "shampo",
            "botol", "gelas", "piring", "panci", "wajan", "blender", "galon", "cobek",
            "termos", "kran", "selang", "karpet", "tikar", "keset", "sepatu", "kaos kaki",
            "jaket", "piama", "piano", "gitar", "angklung", "suling", "toples", "parfum",
            "sisir", "topi", "gunting", "pisau", "kaleng", "tisu", "tas", "ikat pinggang",
            "korek api", "kopi", "gula", "cabai", "wortel", "timun", "apel", "jeruk",
            "tomat", "pisang", "pepaya", "bawang"
    };

    // ─────────────────────────────────────────────────────────────────
    // MAIN
    // ─────────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MinHeap minHeap = new MinHeap();
        MaxHeap maxHeap = new MaxHeap();

        // ── Muat data awal ──────────────────────────────────────────
        System.out.println("\nMemuat 100 data awal dari data100.xlsx ...");
        for (int i = 0; i < NAMAS.length; i++) {
            minHeap.insert(IDS[i][0], NAMAS[i]);
            maxHeap.insert(IDS[i][0], NAMAS[i]);
        }
        System.out.println("✓ " + NAMAS.length
                + " data berhasil dimuat ke Min-Heap dan Max-Heap.\n");

        // ── Menu utama ──────────────────────────────────────────────
        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Pilih menu [0-6]: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1": {
                    System.out.println("\n── Tambah Data ──");
                    try {
                        System.out.print("  Masukkan ID   : ");
                        int id = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("  Masukkan Nama : ");
                        String nama = sc.nextLine().trim();
                        minHeap.insert(id, nama);
                        maxHeap.insert(id, nama);
                        System.out.println("  ✓ Data berhasil ditambahkan ke kedua heap.");
                    } catch (NumberFormatException e) {
                        System.out.println("  ✗ ID harus berupa angka bulat.");
                    }
                    break;
                }
                case "2":
                    minHeap.displayAscending();
                    break;

                case "3":
                    maxHeap.displayDescending();
                    break;

                case "4": {
                    System.out.println("\n── Hapus dari Min-Heap ──");
                    System.out.println("  a. Hapus root (id terkecil)");
                    System.out.println("  b. Hapus berdasarkan ID tertentu");
                    System.out.print("  Pilih [a/b]: ");
                    String sub = sc.nextLine().trim().toLowerCase();
                    if (sub.equals("a")) {
                        Node removed = minHeap.deleteMin();
                        if (removed != null)
                            System.out.println("  Data " + removed + " telah dihapus dari Min-Heap.");
                    } else if (sub.equals("b")) {
                        try {
                            System.out.print("  Masukkan ID yang ingin dihapus: ");
                            int tid = Integer.parseInt(sc.nextLine().trim());
                            minHeap.deleteById(tid);
                        } catch (NumberFormatException e) {
                            System.out.println("  ✗ ID harus berupa angka.");
                        }
                    } else {
                        System.out.println("  Pilihan tidak valid.");
                    }
                    break;
                }
                case "5": {
                    System.out.println("\n── Hapus dari Max-Heap ──");
                    System.out.println("  a. Hapus root (id terbesar)");
                    System.out.println("  b. Hapus berdasarkan ID tertentu");
                    System.out.print("  Pilih [a/b]: ");
                    String sub = sc.nextLine().trim().toLowerCase();
                    if (sub.equals("a")) {
                        Node removed = maxHeap.deleteMax();
                        if (removed != null)
                            System.out.println("  Data " + removed + " telah dihapus dari Max-Heap.");
                    } else if (sub.equals("b")) {
                        try {
                            System.out.print("  Masukkan ID yang ingin dihapus: ");
                            int tid = Integer.parseInt(sc.nextLine().trim());
                            maxHeap.deleteById(tid);
                        } catch (NumberFormatException e) {
                            System.out.println("  ✗ ID harus berupa angka.");
                        }
                    } else {
                        System.out.println("  Pilihan tidak valid.");
                    }
                    break;
                }
                case "6": {
                    System.out.println("\n  Ukuran Min-Heap : " + minHeap.size() + " record");
                    System.out.println("  Ukuran Max-Heap : " + maxHeap.size() + " record");
                    Node pMin = minHeap.peek();
                    Node pMax = maxHeap.peek();
                    if (pMin != null)
                        System.out.println("  Root Min-Heap   : " + pMin);
                    if (pMax != null)
                        System.out.println("  Root Max-Heap   : " + pMax);
                    break;
                }
                case "0":
                    System.out.println("\nProgram selesai. Terima kasih!\n");
                    running = false;
                    break;

                default:
                    System.out.println("  ✗ Pilihan tidak valid. Masukkan 0-6.");
            }
        }
        sc.close();
    }

    static void printMenu() {
        System.out.println("\n" + "=".repeat(45));
        System.out.println("   PROGRAM HEAP (MIN-HEAP & MAX-HEAP)");
        System.out.println("=".repeat(45));
        System.out.println("  1. Tambah data (ke min-heap & max-heap)");
        System.out.println("  2. Tampilkan ASCENDING  (Min-Heap)");
        System.out.println("  3. Tampilkan DESCENDING (Max-Heap)");
        System.out.println("  4. Hapus data dari Min-Heap");
        System.out.println("  5. Hapus data dari Max-Heap");
        System.out.println("  6. Info ukuran heap");
        System.out.println("  0. Keluar");
        System.out.println("=".repeat(45));
    }
}
