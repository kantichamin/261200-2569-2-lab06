public interface Knight extends RPGCharacter {
    // requires: จะมีหรือไม่มี Greatsword ก็ได้
    // effects: ใส่ Greatsword ให้กับ Knight โดยจะถอด Greatsword เล่มเดิมก่อน
    // returns: ไม่มี
    void equipGreatsword(Greatsword greatsword);
    // requires: ไม่มี
    // effects: ไม่มี
    // returns: Greatsword ที่ Knight สวมใส่อยู่
    Greatsword equipGreatsword();
}

class KnightCharacter extends BaseRPGCharacter implements Knight {
    private Greatsword greatsword;

    // requires: ต้องมีชื่อ และ level >= 0
    // effects: สร้าง KnightCharacter ทีมี่ name level maxHp maxMana attack defense speed เริ่มต้น
    // returns: ไม่มี
    public KnightCharacter(String name, int level) {
        super(name, level, 120 + 15 * level, 30 + 5 * level, 14 + 3 * level, 10 + 2 * level, 8 + level);
    }

    // requires: จะมีหรือไม่มี Greatsword ก็ได้
    // effects: ใส่ Greatsword ให้กับ Knight โดยจะถอด Greatsword เล่มเดิมก่อน  update status และแสดงข้อความเมื่อติดตั้งสำเร็จ
    // returns: ไม่มี
    @Override
    public void equipGreatsword(Greatsword greatsword) {
        if (this.greatsword != null) {
            this.greatsword.onUnequip(this);
        }
        this.greatsword = greatsword;
        if (greatsword != null) {
            greatsword.onEquip(this);
            IO.println(name() + " equips " + greatsword.name() + ".");
        }
    }

    // requires: ไม่มี
    // effects: ไม่มี
    // returns: Greatsword ที่ Knight สวมใส่อยู่
    @Override
    public Greatsword equipGreatsword() {
        return greatsword;
    }

    // requires: ไม่มี
    // effects: ตรวจว่า Knight มี HP มากกว่า 0 มีใส่ Greatsword และมี Mana เพียงพอที่จะใช้ Skill ไหม
    // returns: true ถ้าใช้สกิลได้
    @Override
    public boolean canUseSkill() {
        return hp() > 0 && greatsword != null && mana() >= greatsword.manaCost();
    }

    // requires: ต้องมี target
    // effects: ตรวจว่า พร้อมใช้สกิลไหม ถ้าใช้ได้จะหัก Mana ตาม manaCost ของ Greatsword คำนวณความเสียหายจากพลังโจมตีรวมกับ Skill Damage Bonus หักด้วยพลังป้องกันของเป้าหมาย และเพิ่มพลังป้องกันให้ตัวละครตามค่า defensePower ถ้ามีค่ามากกว่า 0
    // returns: ไม่มี
    @Override
    public void useSkill(RPGCharacter target) {
        if (!canUseSkill()) {
            IO.println(name() + " cannot use the skill.");
            return;
        }
        spendMana(greatsword.manaCost());
        IO.println(name() + " swings " + greatsword.name() + " at " + target.name() + ".");
        int rawDamage = attack() + greatsword.skillDamageBonus();
        int damageTaken = Math.max(0, rawDamage - target.defense());
        target.takeDamage(damageTaken);
        if (greatsword.defensePower() > 0) {
            changeDefense(greatsword.defensePower());
        }
    }

    // requires: ไม่มี
    // effects: แสดง status ของ Knight และชื่อ Greatsword ที่สวมใส่อยู่ ถ้าไม่มีจะแสดงเครื่องหมาย -
    // returns: ไม่มี
    @Override
    public void showStatus() {
        super.showStatus();
        IO.println("  greatsword: " + (greatsword == null ? "-" : greatsword.name()));
    }
}
