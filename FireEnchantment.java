//For Decorator pattern

public class FireEnchantment extends AttackDecorator {
    public FireEnchantment(IAttackAction attack) {
        super(attack);
    }

    @Override
    public void executeAttack(int playerLevel) {
        super.executeAttack(playerLevel);
        System.out.println("Attacked with fire. Enemy now burns");
    }
}