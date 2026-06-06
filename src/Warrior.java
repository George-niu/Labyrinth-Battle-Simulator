/**
 * The {@code Warrior} class represent defensive and strong character type.
 * It extends the abstract {@code Character} class and provides a specific
 * implementation special ability: Shield Slam.
 */
public class Warrior extends Character{
    /**
     * Constructs a Warrior with the specified combat attributes.
     * @param health  the initial health value
     * @param attack  the initial attack value
     * @param defense the initial defence value
     */
    public Warrior(int health, int attack, int defense)
    {
        super("warrior", health, attack, defense);
    }

    /**
     * Executes the Shield Slam special ability.
     * Represents a heavy defensive strike that converts durability into offensive power.
     * @return double the base attack value as damage
     */
    @Override
    public int specialAbility()
    {
        return getAttack() * 2;
    }
}
