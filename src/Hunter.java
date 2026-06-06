/**
 * The {@code Hunter} class represent agile ranged character type.
 * It extends the abstract {@code Character} class and provides a specific
 * implementation its special ability: Double Shot.
 */
public class Hunter extends Character {
    /**
     * Constructs a Hunter with the specified combat attributes.
     * @param health  the initial health value
     * @param attack  the initial attack value
     * @param defense the initial defence value
     */
    public Hunter(int health, int attack, int defense)
    {
        super("Hunter", health, attack, defense);
    }

    /**
     * Executes the Double Shot special ability.
     * Represents a stronger multi-hit attack.
     * @return 75% of the base attack value, doubled
     */
    @Override
    public int specialAbility()
    {
        return (int) (getAttack() * 0.75) * 2;
    }
}
