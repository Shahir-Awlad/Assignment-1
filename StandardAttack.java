//For Template Pattern

public class StandardAttack extends BaseCombatAction {
    public StandardAttack(IDamageStrategy strategy) {
        super(strategy);
    }

    @Override
    protected void applyEffects(int baseDamage) {
        System.out.println("Dealt " + baseDamage + " standard damage");
    }
}