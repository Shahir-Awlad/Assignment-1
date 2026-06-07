//For Template Patter

public abstract class BaseCombatAction implements IAttackAction {
    private IDamageStrategy damageStrategy;

    public BaseCombatAction(IDamageStrategy damageStrategy) {
        this.damageStrategy = damageStrategy;
    }

    @Override
    public final void executeAttack(int playerLevel) {
        prepareAction();
        int damage = damageStrategy.calculateBaseDamage(playerLevel);
        applyEffects(damage);
        finishAction();
    }

    protected void prepareAction() {
        System.out.println("Combat Stance Prepared");
    }

    protected abstract void applyEffects(int baseDamage);

    protected void finishAction() {
        System.out.println("Action Completed\n");
    }
}