import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        int playerLevel = 5;

        System.out.println("Melee Attack");
        IAttackAction basicMelee = CombatActionFactory.createAttack("melee", new ArrayList<>());
        basicMelee.executeAttack(playerLevel);

        System.out.println("Magic Attack with fire and poison");
        List<String> buffs = Arrays.asList("fire", "poison");
        IAttackAction ultimateMagic = CombatActionFactory.createAttack("magic", buffs);
        ultimateMagic.executeAttack(playerLevel);
    }
}