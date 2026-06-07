//For Factory Pattern

import java.util.List;

public class CombatActionFactory {
    public static IAttackAction createAttack(String type, List<String> enchantments) {
        IDamageStrategy strategy;

        if (type.equalsIgnoreCase("magic")) {
            strategy = new MagicStrategy();
        } else {
            strategy = new MeleeStrategy();
        }

        IAttackAction attack = new StandardAttack(strategy);

        if (enchantments != null) {
            for (String buff : enchantments) {
                if (buff.equalsIgnoreCase("fire")) {
                    attack = new FireEnchantment(attack);
                } else if (buff.equalsIgnoreCase("poison")) {
                    attack = new PoisonEnchantment(attack);
                }
            }
        }

        return attack;
    }
}