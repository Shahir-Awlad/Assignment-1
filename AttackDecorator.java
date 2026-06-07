//For Decorator Pattern


public abstract class AttackDecorator implements IAttackAction {
    protected IAttackAction wrappedAttack;

    public AttackDecorator(IAttackAction attack) {
        this.wrappedAttack = attack;
    }

    @Override
    public void executeAttack(int playerLevel) {
        wrappedAttack.executeAttack(playerLevel);
    }
}