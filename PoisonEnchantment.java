//For Decorator Pattern


public class PoisonEnchantment extends AttackDecorator {
    public PoisonEnchantment(IAttackAction attack) {
        super(attack);
    }

    @Override
    public void executeAttack(int playerLevel) {
        super.executeAttack(playerLevel);
        System.out.println("Added poison damage. Enemy is now poisoned");
    }
}