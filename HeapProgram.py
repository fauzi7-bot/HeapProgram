"""
Program Struktur Data Heap (Min-Heap & Max-Heap)
Fitur:
  1. Tambah data (id, nama) ke min-heap dan max-heap
  2. Tampilkan ascending menggunakan Min-Heap
  3. Tampilkan descending menggunakan Max-Heap
  4. Hapus data dari min-heap
  5. Hapus data dari max-heap
  6. Data awal 100 record dari file Excel
"""

import heapq
import copy

# ─────────────────────────────────────────────
# DATA AWAL (100 record dari data100.xlsx)
# ─────────────────────────────────────────────
INITIAL_DATA = [
    (5288,'pensil'),(5993,'pulpen'),(8689,'penghapus'),(8043,'buku'),
    (8699,'sampul'),(2156,'penggaris'),(4457,'kertas'),(8938,'cat'),
    (2618,'stabilo'),(9033,'mobil'),(9971,'motor'),(3874,'becak'),
    (5914,'sepeda'),(2398,'kereta'),(3725,'pesawat'),(5210,'perahu'),
    (7363,'kapal'),(7631,'rakit'),(4513,'kipas'),(5656,'charger'),
    (6453,'peci'),(8783,'sarung'),(8194,'sajadah'),(9783,'smartphone'),
    (3685,'jam'),(4490,'televisi'),(8294,'laptop'),(8563,'komputer'),
    (1070,'mouse'),(5408,'keyboard'),(8258,'tablet'),(9309,'jendela'),
    (1138,'kaca'),(2751,'pintu'),(3258,'kompor'),(6402,'lemari'),
    (7921,'kasur'),(9781,'ranjang'),(3818,'bantal'),(5204,'baju'),
    (6119,'kaos'),(1928,'celana'),(4207,'mukena'),(7255,'jilbab'),
    (5309,'pigura'),(2897,'antena'),(8028,'kulkas'),(1660,'dispenser'),
    (3248,'meja'),(5641,'kursi'),(7376,'kemoceng'),(3525,'sapu'),
    (4492,'gayung'),(7187,'sabun'),(1305,'sikat'),(6602,'shampo'),
    (8153,'botol'),(3561,'gelas'),(5082,'piring'),(7151,'panci'),
    (7524,'wajan'),(9178,'blender'),(9817,'galon'),(4304,'cobek'),
    (6820,'termos'),(9151,'kran'),(3482,'selang'),(3316,'karpet'),
    (5192,'tikar'),(7572,'keset'),(7660,'sepatu'),(9224,'kaos kaki'),
    (5083,'jaket'),(6362,'piama'),(6465,'piano'),(9888,'gitar'),
    (4159,'angklung'),(4969,'suling'),(5097,'toples'),(6271,'parfum'),
    (9250,'sisir'),(3409,'topi'),(4577,'gunting'),(6244,'pisau'),
    (8612,'kaleng'),(4650,'tisu'),(6799,'tas'),(9298,'ikat pinggang'),
    (4361,'korek api'),(4379,'kopi'),(6928,'gula'),(3195,'cabai'),
    (5741,'wortel'),(6852,'timun'),(8147,'apel'),(8902,'jeruk'),
    (8967,'tomat'),(1302,'pisang'),(2363,'pepaya'),(6861,'bawang'),
]

# ─────────────────────────────────────────────
# KELAS MIN-HEAP
# ─────────────────────────────────────────────
class MinHeap:
    """Min-Heap berdasarkan id (id terkecil di root)."""

    def __init__(self):
        self._heap = []  # elemen: (id, nama)

    def insert(self, id_, nama):
        heapq.heappush(self._heap, (id_, nama))
        print(f"[MinHeap] Insert ({id_}, '{nama}') ✓")

    def delete_min(self):
        if not self._heap:
            print("[MinHeap] Heap kosong, tidak ada yang dihapus.")
            return None
        id_, nama = heapq.heappop(self._heap)
        print(f"[MinHeap] Hapus root → ({id_}, '{nama}')")
        return (id_, nama)

    def delete_by_id(self, target_id):
        for i, (id_, nama) in enumerate(self._heap):
            if id_ == target_id:
                self._heap[i] = self._heap[-1]
                self._heap.pop()
                heapq.heapify(self._heap)
                print(f"[MinHeap] Hapus id={target_id} ('{nama}') ✓")
                return (id_, nama)
        print(f"[MinHeap] id={target_id} tidak ditemukan.")
        return None

    def display_ascending(self):
        if not self._heap:
            print("[MinHeap] Heap kosong.")
            return
        sorted_data = sorted(self._heap)
        print(f"\n{'='*55}")
        print(f"  DATA ASCENDING (Min-Heap) — {len(sorted_data)} record")
        print(f"{'='*55}")
        print(f"  {'No':<5} {'ID':<8} {'Nama'}")
        print(f"  {'-'*5} {'-'*8} {'-'*25}")
        for i, (id_, nama) in enumerate(sorted_data, 1):
            print(f"  {i:<5} {id_:<8} {nama}")
        print(f"{'='*55}\n")

    def size(self):
        return len(self._heap)

    def peek(self):
        return self._heap[0] if self._heap else None


# ─────────────────────────────────────────────
# KELAS MAX-HEAP
# ─────────────────────────────────────────────
class MaxHeap:
    """Max-Heap berdasarkan id (id terbesar di root).
       Python heapq adalah min-heap, sehingga id disimpan sebagai negatif.
    """

    def __init__(self):
        self._heap = []  # elemen: (-id, nama)

    def insert(self, id_, nama):
        heapq.heappush(self._heap, (-id_, nama))
        print(f"[MaxHeap] Insert ({id_}, '{nama}') ✓")

    def delete_max(self):
        if not self._heap:
            print("[MaxHeap] Heap kosong, tidak ada yang dihapus.")
            return None
        neg_id, nama = heapq.heappop(self._heap)
        id_ = -neg_id
        print(f"[MaxHeap] Hapus root → ({id_}, '{nama}')")
        return (id_, nama)

    def delete_by_id(self, target_id):
        for i, (neg_id, nama) in enumerate(self._heap):
            if -neg_id == target_id:
                self._heap[i] = self._heap[-1]
                self._heap.pop()
                heapq.heapify(self._heap)
                print(f"[MaxHeap] Hapus id={target_id} ('{nama}') ✓")
                return (target_id, nama)
        print(f"[MaxHeap] id={target_id} tidak ditemukan.")
        return None

    def display_descending(self):
        if not self._heap:
            print("[MaxHeap] Heap kosong.")
            return
        sorted_data = sorted(self._heap)           # (-id, nama) urut ascending → id descending
        print(f"\n{'='*55}")
        print(f"  DATA DESCENDING (Max-Heap) — {len(sorted_data)} record")
        print(f"{'='*55}")
        print(f"  {'No':<5} {'ID':<8} {'Nama'}")
        print(f"  {'-'*5} {'-'*8} {'-'*25}")
        for i, (neg_id, nama) in enumerate(sorted_data, 1):
            print(f"  {i:<5} {-neg_id:<8} {nama}")
        print(f"{'='*55}\n")

    def size(self):
        return len(self._heap)

    def peek(self):
        if not self._heap:
            return None
        neg_id, nama = self._heap[0]
        return (-neg_id, nama)


# ─────────────────────────────────────────────
# MENU UTAMA
# ─────────────────────────────────────────────
def print_menu():
    print("\n" + "="*45)
    print("   PROGRAM HEAP (MIN-HEAP & MAX-HEAP)")
    print("="*45)
    print("  1. Tambah data (ke min-heap & max-heap)")
    print("  2. Tampilkan ASCENDING  (Min-Heap)")
    print("  3. Tampilkan DESCENDING (Max-Heap)")
    print("  4. Hapus data dari Min-Heap")
    print("  5. Hapus data dari Max-Heap")
    print("  6. Info ukuran heap")
    print("  0. Keluar")
    print("="*45)


def main():
    min_heap = MinHeap()
    max_heap = MaxHeap()

    # ── Load data awal dari Excel (100 record) ──
    print("\nMemuat 100 data awal dari data100.xlsx ...")
    for id_, nama in INITIAL_DATA:
        min_heap.insert(id_, nama)
        max_heap.insert(id_, nama)
    print(f"✓ {len(INITIAL_DATA)} data berhasil dimuat ke Min-Heap dan Max-Heap.\n")

    while True:
        print_menu()
        pilihan = input("Pilih menu [0-6]: ").strip()

        if pilihan == "1":
            print("\n── Tambah Data ──")
            try:
                id_input = int(input("  Masukkan ID   : "))
                nama_input = input("  Masukkan Nama : ").strip()
                min_heap.insert(id_input, nama_input)
                max_heap.insert(id_input, nama_input)
                print("  ✓ Data berhasil ditambahkan ke kedua heap.")
            except ValueError:
                print("  ✗ ID harus berupa angka bulat.")

        elif pilihan == "2":
            min_heap.display_ascending()

        elif pilihan == "3":
            max_heap.display_descending()

        elif pilihan == "4":
            print("\n── Hapus dari Min-Heap ──")
            print("  a. Hapus root (id terkecil)")
            print("  b. Hapus berdasarkan ID tertentu")
            sub = input("  Pilih [a/b]: ").strip().lower()
            if sub == "a":
                result = min_heap.delete_min()
                if result:
                    print(f"  Data ({result[0]}, '{result[1]}') telah dihapus dari Min-Heap.")
            elif sub == "b":
                try:
                    tid = int(input("  Masukkan ID yang ingin dihapus: "))
                    min_heap.delete_by_id(tid)
                except ValueError:
                    print("  ✗ ID harus berupa angka.")
            else:
                print("  Pilihan tidak valid.")

        elif pilihan == "5":
            print("\n── Hapus dari Max-Heap ──")
            print("  a. Hapus root (id terbesar)")
            print("  b. Hapus berdasarkan ID tertentu")
            sub = input("  Pilih [a/b]: ").strip().lower()
            if sub == "a":
                result = max_heap.delete_max()
                if result:
                    print(f"  Data ({result[0]}, '{result[1]}') telah dihapus dari Max-Heap.")
            elif sub == "b":
                try:
                    tid = int(input("  Masukkan ID yang ingin dihapus: "))
                    max_heap.delete_by_id(tid)
                except ValueError:
                    print("  ✗ ID harus berupa angka.")
            else:
                print("  Pilihan tidak valid.")

        elif pilihan == "6":
            print(f"\n  Ukuran Min-Heap : {min_heap.size()} record")
            print(f"  Ukuran Max-Heap : {max_heap.size()} record")
            peek_min = min_heap.peek()
            peek_max = max_heap.peek()
            if peek_min:
                print(f"  Root Min-Heap   : ({peek_min[0]}, '{peek_min[1]}')")
            if peek_max:
                print(f"  Root Max-Heap   : ({peek_max[0]}, '{peek_max[1]}')")

        elif pilihan == "0":
            print("\nProgram selesai. Terima kasih!\n")
            break

        else:
            print("  ✗ Pilihan tidak valid. Masukkan 0-6.")


if __name__ == "__main__":
    main()
