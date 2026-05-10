/**
 * Kontrak untuk quest yang memberi reward tambahan di luar reward monster.
 */
public interface Rewardable {
    /**
     * Mengembalikan bonus exp tambahan.
     *
     * @return bonus exp tambahan
     */
    int getBonusExp();

    /**
     * Mengembalikan bonus koin tambahan.
     *
     * @return bonus koin tambahan
     */
    int getBonusCoin();
}
