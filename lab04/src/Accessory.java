public interface Accessory extends Item {
    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ชื่อช่องที่ใส่ Accessory ชิ้นั้นๆ
    String slot();
    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ค่า Bonus เพิ่มเลือดเมื่อสวม Accessory ชิ้นั้นๆ
    int hpBonus();
    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ค่า Bonus เพิ่มมานาเมื่อสวม Accessory ชิ้นั้นๆ
    int maxManaBonus();
    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ค่า Bonus เพิ่มพลังโจมตีเมื่อสวม Accessory ชิ้นั้นๆ
    int attackBonus();
    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ค่า Bonus เพิ่มป้องกันเมื่อสวม Accessory ชิ้นั้นๆ
    int defenseBonus();
    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ค่า Bonus เพิ่มความเร็วเมื่อสวม Accessory ชิ้นั้นๆ
    int speedBonus();
    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ค่าเปอร์เซ็นต์ลดความเสียหายไม่เกิน 90% เมื่อสวม Accessory ชิ้นั้นๆ
    int damageReduction();
}
class BaseAccessory extends BaseItem implements Accessory {

    private String slot;
    private int hpBonus;
    private int maxManaBonus;
    private int attackBonus;
    private int defenseBonus;
    private int speedBonus;
    private int damageReduction;

    // requires: ต้องมีชื่อ และค่าความเร็วที่จะลด ช่องหรือชนิดของ Accessory ค่าเลือดที่จะเพิ่ม ค่ามานาที่จะเพิ่ม ค่าพลังโจมตีที่จะเพิ่ม ค่าพลังป้องกันที่จะเพิ่ม ค่าความเร็วที่จะเพิ่ม ค่าเปอร์เซ็นต์ลดความเสียหายไม่เกิน 90% เมื่อ character สวมใส่ Accessory นี้
    // effects: สร้าง Accessory ที่มีชื่อ และค่าต่างๆเมื่อ character สวมใส่ Accessory ตาม input ที่เข้ามา
    // returns: ไม่มี
    protected BaseAccessory(String name, int speedPenalty, String slot, int hpBonus, int maxManaBonus, int attackBonus, int defenseBonus, int speedBonus, int damageReduction) {
        super(name, speedPenalty);
        this.slot = slot;
        this.hpBonus = hpBonus;
        this.maxManaBonus = maxManaBonus;
        this.attackBonus = attackBonus;
        this.defenseBonus = defenseBonus;
        this.speedBonus = speedBonus;
        this.damageReduction = damageReduction;
    }

    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ชื่อช่องที่ใส่ Accessory ชิ้นั้นๆ
    public String slot() {
        return slot;
    }

    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ค่า Bonus เพิ่มเลือดเมื่อสวม Accessory ชิ้นั้นๆ
    public int hpBonus() {
        return hpBonus;
    }

    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ค่า Bonus เพิ่มมานาเมื่อสวม Accessory ชิ้นั้นๆ
    public int maxManaBonus() {
        return maxManaBonus;
    }

    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ค่า Bonus เพิ่มพลังโจมตีเมื่อสวม Accessory ชิ้นั้นๆ
    public int attackBonus() {
        return attackBonus;
    }

    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ค่า Bonus เพิ่มป้องกันเมื่อสวม Accessory ชิ้นั้นๆ
    public int defenseBonus() {
        return defenseBonus;
    }

    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ค่า Bonus เพิ่มความเร็วเมื่อสวม Accessory ชิ้นั้นๆ
    public int speedBonus() {
        return speedBonus;
    }

    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ค่าเปอร์เซ็นต์ลดความเสียหายไม่เกิน 90% เมื่อสวม Accessory ชิ้นั้นๆ
    public int damageReduction() {
        return damageReduction;
    }

    // requires: ต้องมี character นี้อยู่จริง ต้องไม่สวมไอเทมนี้อยู่แล้ว และ character ต้อง instanceof BaseRPGCharacter
    // effects: ค่า status ของ character เปลี่ยนแปลงตาม Bonus ความสามารถของแต่ละ Accessory
    // returns: ไม่มี
    public void onEquip(RPGCharacter character) {
        BaseRPGCharacter c = (BaseRPGCharacter) character;
        c.changeAccessoryStats(hpBonus, maxManaBonus, attackBonus, defenseBonus, speedBonus - speedPenalty());
    }

    // requires: ต้องมี character นี้อยู่จริง ต้องสวมไอเทมนี้อยู่แล้ว และ character ต้อง instanceof BaseRPGCharacter
    // effects: ค่า status ของ character เปลี่ยนแปลงตาม Bonus ความสามารถของแต่ละ Accessory
    // returns: ไม่มี
    public void onUnequip(RPGCharacter character) {
        BaseRPGCharacter c = (BaseRPGCharacter) character;
        c.changeAccessoryStats(0 - hpBonus, 0 - maxManaBonus, 0 - attackBonus, 0 - defenseBonus, speedPenalty() - speedBonus);
    }

}

interface Armor extends Accessory {
}

class ArmorItem extends BaseAccessory implements Armor {
    // requires: ต้องมี ชื่อ มี hpBonus >= 0 damageReduction <= 90% และ speedPenalty >= 0
    // effects: สร้าง ArmorItem ที่ช่อง "ARMOR" ที่มี เพิ่มเลืดด ค่าเปอร์เซ็นต์ลดความเสียหาย และค่าลดความเร็ว ของ character ตามที่กำหนด
    // returns: ไม่มี
    public ArmorItem(String name, int hpBonus, int damageReduction, int speedPenalty) {
        super(name, speedPenalty, "ARMOR", hpBonus, 0, 0, 0, 0, damageReduction);
    }
}

interface Necklace extends Accessory {
}

class NecklaceItem extends BaseAccessory implements Necklace {
    // requires: ต้องมี ชื่อ มี attackBonus >= 0 maxManaBonus >= 0 และ speedPenalty >= 0
    // effects: สร้าง NecklaceItem ที่ช่อง "NECKLACE" ที่มี เพิ่มพลังโจมตี มานาสูงสุด และค่าลดความเร็ว ของ character ตามที่กำหนด
    // returns: ไม่มี
    public NecklaceItem(String name, int attackBonus, int maxManaBonus, int speedPenalty) {
        super(name, speedPenalty, "NECKLACE",
                0, maxManaBonus, attackBonus, 0, 0, 0);
    }
}

interface Ring extends Accessory {
}

class RingItem extends BaseAccessory implements Ring {
    // requires: ต้องมี ชื่อ มี speedBonus >= 0 defenseBonus >= 0
    // effects: สร้าง RingItem ที่ช่อง "RING" ที่มี เพิ่มความเร็ว และค่าพลังป้องกัน ของ character ตามที่กำหนด
    // returns: ไม่มี
    public RingItem(String name, int speedBonus, int defenseBonus) {
        super(name, 0, "RING", 0, 0, 0, defenseBonus, speedBonus, 0);
    }
}