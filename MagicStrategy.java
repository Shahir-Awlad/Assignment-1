//For Strategy Pattern

public class MagicStrategy implements IDamageStrategy {
    @Override
    public int calculateBaseDamage(int playerLevel) {
        return playerLevel * 15;
    }
}