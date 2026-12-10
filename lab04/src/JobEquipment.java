public interface JobEquipment extends Item {
    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ค่ามานาที่ต้องใช้ตอนใช้สกิลประจำอาชีพนี้
    int manaCost();
    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ค่าพลังโจมตี Bonus ตอนใส่ item เฉพาะอาชีพนี้
    int skillDamageBonus();
}

class BaseJobEquipment extends BaseItem implements JobEquipment {
    private int manaCost;
    private int skillDamageBonus;

    // requires: ต้องมีชื่อ ค่าความเร็วที่จะลด ค่ามานาที่ต้องใช้ตอนใช้สกิลประจำอาชีพ และค่าพลังโจมตี Bonus เมื่อ character สวมใส่ JobEquipment นี้
    // effects: สร้าง JobEquipment ที่มีชื่อ และค่าค่าความเร็วที่จะลด ค่ามานาที่ต้องใช้ตอนใช้สกิลประจำอาชีพ และค่าพลังโจมตี Bonus เมื่อ character สวมใส่ JobEquipment ตาม input ที่เข้ามา
    // returns: ไม่มี
    protected BaseJobEquipment(String name, int speedPenalty, int manaCost, int skillDamageBonus) {
        super(name, speedPenalty);
        this.manaCost = manaCost;
        this.skillDamageBonus = skillDamageBonus;
    }

    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ค่ามานาที่ต้องใช้ตอนใช้สกิลประจำอาชีพ
    public int manaCost() {
        return manaCost;
    }
    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ค่าพลังโจมตี Bonus ตอนใส่ item เฉพาะอาชีพนี้
    public int skillDamageBonus() {
        return skillDamageBonus;
    }
}

interface Spellbook extends JobEquipment {
    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ค่าเพิ่มเลือด ตอนใส่ item เฉพาะอาชีพนี้
    int healAmount();
}

class SpellbookItem extends BaseJobEquipment implements Spellbook {
    private final int healAmount;

    // requires: ต้องมีชื่อ ค่าความเร็วที่จะลด ค่ามานาที่ต้องใช้ตอนใช้สกิลประจำอาชีพ และค่าพลังโจมตี Bonus และค่าเพิ่มเลือด เมื่อ character สวมใส่ JobEquipment นี้
    // effects: สร้าง SpellbookItem ที่มี ค่ามานาที่ต้องใช้ตอนใช้สกิลประจำอาชีพ และค่าพลังโจมตี Bonus และค่าเพิ่มเลือด ตามที่กำหนด
    // returns: ไม่มี
    public SpellbookItem(String name, int speedPenalty, int manaCost, int skillDamageBonus, int healAmount) {
        super(name, speedPenalty, manaCost, skillDamageBonus);
        this.healAmount = healAmount;
    }

    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ค่าเพิ่มเลือด ตอนใส่ item เฉพาะอาชีพนี้
    @Override
    public int healAmount() {
        return healAmount;
    }
}

interface Greatsword extends JobEquipment {
    int defensePower();
}

class GreatswordItem extends BaseJobEquipment implements Greatsword {
    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ค่าเพิ่มพลังป้องกัน ตอนใส่ item เฉพาะอาชีพนี้
    private final int defensePower;

    // requires: ต้องมีชื่อ ค่าความเร็วที่จะลด ค่ามานาที่ต้องใช้ตอนใช้สกิลประจำอาชีพ และค่าพลังโจมตี Bonus และค่าเพิ่มพลังป้องกัน เมื่อ character สวมใส่ JobEquipment นี้
    // effects: สร้าง GreatswordItem ที่มี ค่ามานาที่ต้องใช้ตอนใช้สกิลประจำอาชีพ และค่าพลังโจมตี Bonus และค่าเพิ่มพลังป้องกัน ตามที่กำหนด
    // returns: ไม่มี
    public GreatswordItem(String name, int speedPenalty, int manaCost, int skillDamageBonus, int defensePower) {
        super(name, speedPenalty, manaCost, skillDamageBonus);
        this.defensePower = defensePower;
    }

    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ค่าเพิ่มพลังป้องกัน ตอนใส่ item เฉพาะอาชีพนี้
    @Override
    public int defensePower() {
        return defensePower;
    }
}
