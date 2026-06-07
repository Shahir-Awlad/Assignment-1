//For Strategy Pattern

public class MeleeStrategy implements IDamageStrategy {
    @Override
    public int calculateBaseDamage(int playerLevel) {
        return playerLevel * 10;
    }
}