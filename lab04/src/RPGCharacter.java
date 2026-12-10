public interface RPGCharacter {
    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ชื่อ character
    String name();
    // requires: ไม่มี
    // effects: ไม่มี
    // returns: เลเวลปัจจุบันของ character
    int level();
    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ค่า HP ปัจจุบันของ character
    int hp();
    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ค่า HP สูงสุดของ character
    int maxHp();
    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ค่า Mana ปัจจุบันของ character
    int mana();
    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ค่า Mana สูงสุดของ character
    int maxMana();
    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ค่าพลังโจมตีของ character
    int attack();
    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ค่าพลังป้องกันของ character
    int defense();
    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ค่าความเร็วของ character
    int speed();

    // requires: ต้องมี target
    // effects: ผู้โจมตีใช้ mana 10 หน่วย และคำนวณความเสียหายจริง
    // returns: ไม่มี
    void attack(RPGCharacter target);
    // requires: ความเสียหายที่ target ได้รับ >= 0
    // effects: ลด HP ของ target ตามความเสียหายที่ได้รับ โดยคำนวณ damageReduction จากอุปกรณ์ที่สวมใส่
    // returns: ไม่มี
    void takeDamage(int amount);
    // requires: ต้องมี Accessory ที่จะใส่
    // effects: ถ้ามี Accessory อยู่ในช่องเดียวกันจะถอดชิ้นออก และใส่อันใหม่
    // returns: ไม่มี
    void equip(Accessory accessory);
    // requires: ต้องมี Accessory ที่จะถอด ใน slot
    // effects: ถ้ามี Accessory อยู่ในช่องจะถอดออก และ update status ใหม่
    // returns: ไม่มี
    void unequip(String slot);

    // requires: ไม่มี
    // effects: ไม่มี
    // returns: true ถ้าตัวละครมี HP มากกว่า 0 และ Mana มากกว่า 0
    boolean canUseSkill();
    // requires: ต้องมี target
    // effects: ตรวจสอบว่าสามารถใช้สกิลได้ไหม ถ้าใช้ได้จะใช้สกิล
    // returns: ไม่มี
    void useSkill(RPGCharacter target);
    // requires: ไม่มี
    // effects: แสดง Status ปัจจุบันของ character และ item ที่ใส่
    // returns: ไม่มี
    void showStatus();
}

class BaseRPGCharacter implements RPGCharacter {
    private String name;
    private int level;
    private int hp;
    private int maxHp;
    private int mana;
    private int maxMana;
    private int attack;
    private int defense;
    private int speed;

    private Armor armor;
    private Necklace necklace;
    private Ring ring;

    // requires: ต้องมีชื่อ และ level > 0 maxHp >= 0 maxMana >= 0 attack > 0 defense > 0 speed > 0
    // effects: สร้าง character ทีมี่ name level maxHp maxMana attack defense speed เริ่มต้น
    // returns: ไม่มี
    protected BaseRPGCharacter(String name, int level, int maxHp, int maxMana, int attack, int defense, int speed) {
        this.name = name;
        this.level = level;
        this.maxHp = maxHp;
        this.hp = maxHp;
        this.maxMana = maxMana;
        this.mana = maxMana;
        this.attack = attack;
        this.defense = defense;
        this.speed = speed;
    }

    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ชื่อ character
    public String name() {
        return name;
    }

    // requires: ไม่มี
    // effects: ไม่มี
    // returns: เลเวลปัจจุบันของ character
    public int level() {
        return level;
    }

    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ค่า HP ปัจจุบันของ character
    public int hp() {
        return hp;
    }

    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ค่า HP สูงสุดของ character
    public int maxHp() {
        return maxHp;
    }

    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ค่า Mana ปัจจุบันของ character
    public int mana() {
        return mana;
    }

    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ค่า Mana สูงสุดของ character
    public int maxMana() {
        return maxMana;
    }

    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ค่าพลังโจมตีของ character
    public int attack() {
        return attack;
    }

    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ค่าพลังป้องกันของ character
    public int defense() {
        return defense;
    }

    // requires: ไม่มี
    // effects: เพิ่มหรือลดค่าความเร็วของ character ตาม input
    // returns: ไม่มี
    public int speed() {
        return speed;
    }

    // requires: ไม่มี
    // effects: เพิ่มหรือลดค่าความเร็วของ character ตาม input
    // returns: ไม่มี
    protected void changeSpeed(int amount) {
        speed += amount;
    }

    // requires: ไม่มี
    // effects: เพิ่มหรือลดค่าพลังป้องกันของ character ตาม input
    // returns: ไม่มี
    protected void changeDefense(int amount) {
        defense += amount;
    }

    // requires: ไม่มี
    // effects: ปรับค่า name level maxHp maxMana attack defense speed ของ character
    // returns: ไม่มี
    protected void changeAccessoryStats(int hp, int mana, int atk, int def, int spd) {

        maxHp += hp;
        this.hp = Math.max(0, Math.min(this.hp + hp, maxHp));

        maxMana += mana;
        this.mana = Math.max(0, Math.min(this.mana + mana, maxMana));

        attack += atk;
        defense += def;
        speed += spd;
    }

    // requires: ต้องมี target
    // effects: ถ้ามี Mana อย่างน้อย 10 หน่วย จะใช้ Mana 10 หน่วยโจมตีเป้าหมาย และคำนวนพลังโจมตีจริง
    // returns: ไม่มี
    @Override
    public void attack(RPGCharacter target) {
        if (this.hp <= 0) {
            System.out.println(this.name + " Die.");
            return;
        }
        if (this.mana >= 10) {
            IO.println(this.name + " attacks " + target.name() + ".");
            IO.println("Damage : " + this.attack);
            IO.println("use mana : 10");

            this.mana -= 10;

            int damageTaken = Math.max(0, this.attack - target.defense());
            target.takeDamage(damageTaken);
        } else {
            IO.println("Insufficient mana cannot attack.");
        }
    }

    // requires: ค่าพลังโจมตีที่โจมตีใส่ target >= 0
    // effects: คำนวณ damageReduction จาก Armor Necklace และ Ring โดยจำกัดสูงสุด 90% จากนั้นลด HP ตามความเสียหายที่ได้รับ และแสดง status ของ character
    // returns: ไม่มี
    @Override
    public void takeDamage(int damageTaken) {
        int dr = 0;
        if (armor != null) dr += armor.damageReduction();
        if (necklace != null) dr += necklace.damageReduction();
        if (ring != null) dr += ring.damageReduction();
        dr = Math.min(dr, 90);

        int actual = damageTaken * (100 - dr) / 100;

        if (damageTaken > 0) {
            actual = Math.max(1, actual);
        }

        hp = Math.max(0, hp - actual);

        showStatus();
    }

    // requires: ต้องมี accessory และต้องมีช่อง
    // effects: ถ้ามี Accessory อยู่ในช่องเดียวกันจะถอดชิ้นออก และใส่อันใหม่
    // returns: ไม่มี
    @Override
    public void equip(Accessory accessory) {

        if (accessory == null) {
            return;
        }

        String slot = accessory.slot();

        if ("ARMOR".equals(slot)) {
            unequip("ARMOR");
            armor = (Armor) accessory;

        } else if ("NECKLACE".equals(slot)) {
            unequip("NECKLACE");
            necklace = (Necklace) accessory;

        } else if ("RING".equals(slot)) {
            unequip("RING");
            ring = (Ring) accessory;

        } else {
            return;
        }

        accessory.onEquip(this);
        IO.println(name + " equips " + accessory.name() + ".");
    }


    // requires: ต้องมี Accessory ที่จะถอด ใน slot
    // effects: ถ้ามี Accessory อยู่ในช่องจะถอดออก และ update status ใหม่
    // returns: ไม่มี
    @Override
    public void unequip(String slot) {
        if ("ARMOR".equals(slot) && armor != null) {
            Accessory removed = armor;
            armor = null;
            removed.onUnequip(this);
            IO.println(name + " removes " + removed.name() + ".");
        } else if ("NECKLACE".equals(slot) && necklace != null) {
            Accessory removed = necklace;
            necklace = null;
            removed.onUnequip(this);
            IO.println(name + " removes " + removed.name() + ".");
        } else if ("RING".equals(slot) && ring != null) {
            Accessory removed = ring;
            ring = null;
            removed.onUnequip(this);
            IO.println(name + " removes " + removed.name() + ".");
        }
    }

    // requires: ไม่มี
    // effects: ไม่มี
    // returns: true ถ้าตัวละครมี HP มากกว่า 0 และ Mana มากกว่า 0
    @Override
    public boolean canUseSkill() {
        return hp > 0 && mana > 0;
    }

    // requires: ต้องมี target
    // effects: ตรวจสอบว่าสามารถใช้สกิลได้ไหม ถ้าใช้ได้จะใช้สกิล
    // returns: ไม่มี
    @Override
    public void useSkill(RPGCharacter target) {
        if (!canUseSkill()) {
            IO.println("Cannot use skill.");
            return;
        }
        attack(target);
    }

    // requires: ไม่มี
    // effects: แสดง Status ปัจจุบันของ character และ item ที่ใส่
    // returns: ไม่มี
    @Override
    public void showStatus() {
        int dr = 0;
        if (armor != null) dr += armor.damageReduction();
        if (necklace != null) dr += necklace.damageReduction();
        if (ring != null) dr += ring.damageReduction();
        dr = Math.min(dr, 90);

        IO.println("[" + name + " Lv." + level + "] HP " + hp + "/" + maxHp
                + " | MP " + mana + "/" + maxMana
                + " | ATK " + attack
                + " | DEF " + defense
                + " | SPD " + speed
                + " | DR " + dr + "%"
        );

        StringBuilder worn = new StringBuilder();
        if (armor != null) worn.append(armor.name());
        if (necklace != null) {
            if (worn.length() > 0) worn.append(", ");
            worn.append(necklace.name());
        }
        if (ring != null) {
            if (worn.length() > 0) worn.append(", ");
            worn.append(ring.name());
        }
        IO.println("  accessories: " + (worn.length() == 0 ? "-" : worn));
    }

    // requires: ค่าพลัง hp ที่จะเพิ่ม >= 0
    // effects: เพิ่ม HP ให้ character ตาม ค่าพลัง hp ที่จะเพิ่ม โดย HP ต้องไม่เกิน maxHp และแสดง HP หลังฟื้นฟู
    // returns: ไม่มี
    protected void heal(int amount) {
        hp = Math.min(maxHp, hp + amount);
        IO.println(name + " recovers " + amount + " HP (HP " + hp + "/" + maxHp + ").");
    }

    // requires: จำนวน mana ที่ต้องใช้ต้อง >= 0
    // effects: ลด Mana ของ character ตาม จำนวน mana ที่ต้องใช้ โดยไม่ให้ Mana ติดลบ
    // returns: ไม่มี
    protected void spendMana(int cost) {
        mana = Math.max(0, mana - cost);
    }
}