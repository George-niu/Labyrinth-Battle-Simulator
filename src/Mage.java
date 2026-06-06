/**
 * The {@code Mage} class represents a magic-wielding character type.
 * It extends the abstract {@code Character} class and provides a specific
 * implementation for its special ability: Fireball.
 */
public class Mage extends Character {
    /**
     * Constructs Mage with the specified combat attributes.
     * @param health  the initial health value
     * @param attack  the initial attack value
     * @param defense the initial defence value
     */
    public Mage(int health, int attack, int defense)
    {
        super("Mage", health, attack, defense);
    }

    /**
     * Executes the Fireball special ability.
     * Represents a magical fire-based ability provide flat bonus.
     * @return the base attack plus a fixed bonus of 15 damage
     */
    @Override
    public int specialAbility()
    {
        return getAttack() + 15;
    }
}
