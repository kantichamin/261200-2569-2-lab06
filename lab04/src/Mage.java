public interface Mage extends RPGCharacter {
    // requires: จะมีหรือไม่มี spellbook ก็ได้
    // effects: ใส่ Spellbook ให้กับ Mage โดยจะถอด Spellbook เล่มเดิมก่อน
    // returns: ไม่มี
    void equipSpellbook(Spellbook spellbook);
    // requires: ไม่มี
    // effects: ไม่มี
    // returns: Spellbook ที่ Mage สวมใส่อยู่
    Spellbook equipSpellbook();
}

class MageCharacter extends BaseRPGCharacter implements Mage {
    private Spellbook spellbook;

    // requires: ต้องมีชื่อ และ level >= 0
    // effects: สร้าง MageCharacter ทีมี่ name level maxHp maxMana attack defense speed เริ่มต้น
    // returns: ไม่มี
    public MageCharacter(String name, int level) {
        super(name, level, 70 + 10 * level, 100 + 15 * level, 12 + 3 * level, 4 + level, 10 + level);
    }

    // requires: จะมีหรือไม่มี spellbook ก็ได้
    // effects: ใส่ Spellbook ให้กับ Mage โดยจะถอด Spellbook เล่มเดิมก่อน  update status และแสดงข้อความเมื่อติดตั้งสำเร็จ
    // returns: ไม่มี
    @Override
    public void equipSpellbook(Spellbook spellbook) {
        if (this.spellbook != null) {
            this.spellbook.onUnequip(this);
        }
        this.spellbook = spellbook;
        if (spellbook != null) {
            spellbook.onEquip(this);
            IO.println(name() + " equips " + spellbook.name() + ".");
        }
    }

    // requires: ไม่มี
    // effects: ไม่มี
    // returns: Spellbook ที่ Mage สวมใส่อยู่
    @Override
    public Spellbook equipSpellbook() {
        return spellbook;
    }

    // requires: ไม่มี
    // effects: ตรวจว่า Mage มี HP มากกว่า 0 มีใส่ Spellbook และมี Mana เพียงพอที่จะใช้ Skill ไหม
    // returns: true ถ้าใช้สกิลได้
    @Override
    public boolean canUseSkill() {
        return hp() > 0 && spellbook != null && mana() >= spellbook.manaCost();
    }

    // requires: ต้องมี target
    // effects: ตรวจว่า พร้อมใช้สกิลไหม ถ้าใช้ได้จะหัก Mana ตาม manaCost ของ Spellbook คำนวณความเสียหายจากพลังโจมตีรวมกับ Skill Damage Bonus หักด้วยพลังป้องกันของเป้าหมาย และฟื้นฟู HP ให้ Mage ตาม healAmount ถ้ามีค่ามากกว่า 0
    // returns: ไม่มี
    @Override
    public void useSkill(RPGCharacter target) {
        if (!canUseSkill()) {
            IO.println(name() + " cannot use the skill.");
            return;
        }
        spendMana(spellbook.manaCost());
        IO.println(name() + " swings " + spellbook.name() + " at " + target.name() + ".");
        int rawDamage = attack() + spellbook.skillDamageBonus();
        int damageTaken = Math.max(0, rawDamage - target.defense());
        target.takeDamage(damageTaken);
        if (spellbook.healAmount() > 0) {
            heal(spellbook.healAmount());
        }
    }

    // requires: ไม่มี
    // effects: แสดง status ของ Mage และชื่อ Spellbook ที่สวมใส่อยู่ ถ้าไม่มีจะแสดงเครื่องหมาย -
    // returns: ไม่มี
    @Override
    public void showStatus() {
        super.showStatus();
        IO.println("  spellbook: " + (spellbook == null ? "-" : spellbook.name()));
    }
}
