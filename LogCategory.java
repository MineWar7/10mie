/**
 * Kategori event yang ditulis ke file log BurhanQuest.
 */
public enum LogCategory {
    /** Event login dan logout. */
    AUTH,

    /** Event yang dipicu admin. */
    ADMIN,

    /** Event yang dipicu pengembara. */
    PENGEMBARA,

    /** Event penting selama battle. */
    BATTLE,

    /** Event sistem otomatis. */
    SYSTEM,

    /** Event error dari exception handling. */
    ERROR
}
