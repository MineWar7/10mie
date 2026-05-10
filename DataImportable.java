/**
 * Kontrak untuk class yang bisa membaca data aplikasi dari file CSV.
 */
interface DataImportable {
    /**
     * Mengimpor data dari file CSV.
     *
     * @param path path sumber file CSV
     * @param mode jenis data yang diimpor
     * @throws BurhanQuestException jika file, format, atau isi data tidak valid
     */
    void importFromCsv(String path, AdminIOCsvMode mode) throws BurhanQuestException;
}
