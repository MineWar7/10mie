/**
 * Kontrak untuk class yang bisa menulis data aplikasi ke file.
 */
interface DataExportable {
    /**
     * Mengekspor data ke format CSV.
     *
     * @param path path tujuan file CSV
     * @param mode jenis data yang diekspor
     * @throws DataFileException jika path atau proses penulisan file gagal
     */
    void exportToCsv(String path, AdminIOCsvMode mode) throws DataFileException;

    /**
     * Mengekspor data ke format TXT.
     *
     * @param path path tujuan file TXT
     * @param mode jenis data yang diekspor
     * @throws DataFileException jika path atau proses penulisan file gagal
     */
    void exportToTxt(String path, AdminIOCsvMode mode) throws DataFileException;
}
