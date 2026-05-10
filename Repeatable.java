/**
 * Kontrak untuk quest yang bisa diselesaikan lebih dari sekali.
 */
public interface Repeatable {
    /**
     * Mengembalikan counter pengulangan ke nilai awal.
     */
    void reset();

    /**
     * Mengembalikan jumlah penyelesaian dalam periode aktif.
     *
     * @return jumlah penyelesaian dalam periode aktif
     */
    int getTimesCompleted();
}
