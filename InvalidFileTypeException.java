/**
 * Exception ketika ekstensi file tidak sesuai dengan format yang diminta.
 */
public class InvalidFileTypeException extends DataFileException {
    private static final long serialVersionUID = 1L;

    /**
     * Membuat exception tipe file tidak valid.
     *
     * @param path path file yang ekstensinya salah
     */
    public InvalidFileTypeException(String path) {
        super("Tipe file tidak valid untuk path: " + path);
    }
}
