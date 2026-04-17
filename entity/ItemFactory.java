package system.entity;
// ─────────────────────────────────────────────────────────────────────────────
// HEALING ITEMS
// ─────────────────────────────────────────────────────────────────────────────
/**
 * [2.2 Interface Implementation]
 * HealingItem implements Item interface. Concrete items (Potion, Elixir, 
Antidote)
 * extend HealingItem to reuse healAmount logic while still satisfying the Item 
contract.
 * This is a good mix of interface + inheritance.
 */
abstract class HealingItem implements Item {
    protected String name;
    protected int healAmount;
    protected int price;
    public HealingItem(String name, int healAmount, int price) {
        this.name       = name;
        this.healAmount = healAmount;
        this.price      = price;
    }
    @Override public String getName()        { return name; }
    @Override public String getDescription() { return ""; }
    @Override public int    getPrice()       { return price; }
}
// ── Potion ────────────────────────────────────────────────────────────────────
class Potion extends HealingItem {
    public Potion() { super("Potion ", 50, 20); }
    @Override
    public String getDescription() { return "Restores 50 HP  (20 Gold)"; }
    @Override
    public void use(Character target) {
        target.heal(healAmount);
    }
}
// ── Elixir ────────────────────────────────────────────────────────────────────
class Elixir extends HealingItem {
    public Elixir() { super("Elixir ", 100, 50); }
    @Override
    public String getDescription() { return "Restores 100 HP  (50 Gold)"; }
    @Override
    public void use(Character target) {
        target.heal(healAmount);
    }
}
// ── Antidote ──────────────────────────────────────────────────────────────────
class Antidote extends HealingItem {
    public Antidote() { super("Antidote ", 0, 15); }
    @Override
    public String getDescription() { return "Cures Poison status  (15 Gold)"; }
    @Override
    public void use(Character target) {
        target.poisonTurns = 0;
        target.heal(10);
    }
}
// ── MP Potion ─────────────────────────────────────────────────────────────────
class MpPotion extends HealingItem {
    public MpPotion() { super("MP Potion ", 30, 25); }
    @Override
    public String getDescription() { return "Restores 30 MP  (25 Gold)"; }
    @Override
    public void use(Character target) {
        target.restoreMp(30);
    }
}
// ─────────────────────────────────────────────────────────────────────────────
// EQUIPMENT ITEMS
// ─────────────────────────────────────────────────────────────────────────────
/**
 * [2.2 Interface + Inheritance]
 * EquipmentItem also implements Item. When used, it permanently boosts a stat.
 * Weapon and Armor extend this to split ATK vs DEF bonuses.
 */
abstract class EquipmentItem implements Item {
    protected String name;
    protected int statBonus;
    protected int price;
    public EquipmentItem(String name, int statBonus, int price) {
        this.name      = name;
        this.statBonus = statBonus;
        this.price     = price;
    }
    @Override public String getName()  { return name; }
    @Override public int    getPrice() { return price; }
}
// ── Iron Sword ────────────────────────────────────────────────────────────────
class IronSword extends EquipmentItem {
    public IronSword() { super("Iron Sword ", 10, 80); }
    @Override
    public String getDescription() { return "ATK +10  (80 Gold)"; }
    @Override
    public void use(Character target) {
        target.setAtk(target.getAtk() + statBonus);
    }
}
// ── Magic Staff ───────────────────────────────────────────────────────────────
class MagicStaff extends EquipmentItem {
    public MagicStaff() { super("Magic Staff ", 15, 120); }
    @Override
    public String getDescription() { return "ATK +15  (120 Gold)"; }
    @Override
    public void use(Character target) {
        target.setAtk(target.getAtk() + statBonus);
    }
}
// ── Leather Armor ─────────────────────────────────────────────────────────────
class LeatherArmor extends EquipmentItem {
    public LeatherArmor() { super("Leather Armor ", 8, 100); }
    @Override
    public String getDescription() { return "DEF +8  (100 Gold)"; }
    @Override
    public void use(Character target) {
        target.setDef(target.getDef() + statBonus);
    }
}
// ─────────────────────────────────────────────────────────────────────────────
// ITEM FACTORY
// ─────────────────────────────────────────────────────────────────────────────
public class ItemFactory {
    /**
     * [2.5 Collection with Generics]
     * Returns a new Item instance by shop index.
     */
    public static Item create(int index) {
        return switch (index) {
            case 1 -> new Potion();
            case 2 -> new Elixir();
            case 3 -> new Antidote();
            case 4 -> new MpPotion();
            case 5 -> new IronSword();
            case 6 -> new MagicStaff();
            case 7 -> new LeatherArmor();
            default -> null;
        };
    }
    public static void printShopMenu() {
        System.out.println("  1. Potion       — Restores 50 HP       (20 Gold)");
        System.out.println("  2. Elixir       — Restores 100 HP      (50 Gold)");
        System.out.println("  3. Antidote     — Cures Poison         (15 Gold)");
        System.out.println("  4. MP Potion    — Restores 30 MP       (25 Gold)");
        System.out.println("  5. Iron Sword   — ATK +10              (80 Gold)");
        System.out.println("  6. Magic Staff  — ATK +15             (120 Gold)");
        System.out.println("  7. Leather Armor— DEF +8              (100 Gold)");
    }
}
