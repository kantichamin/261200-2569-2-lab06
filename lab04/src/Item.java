// requires:
// returns:
    // requires:
    // effects:
    // returns:
public interface Item {
    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ชื่อของ item ชิ้นั้นๆ
    String name();
    // requires: ไม่มี
    // effects: ไม่มี
    // returns: ค่าความเร็วที่ character จะถูกลดหากสวนไอเท็มชิ้นนี้ (จำนวนเต็มไม่ติดลบ)
    int speedPenalty();

    // requires: ต้องมี character นี้อยู่จริง และต้องไม่สวมไอเทมนี้อยู่แล้ว
    // effects: ค่า status ของ character มีการเปลี่ยนไป เช่น ความเร็วลดลง ดาเมจเพิ่ม พลังป้องกันเพิ่ม
    // returns: ไม่มี
    void onEquip(RPGCharacter character);
    // requires: ต้องมี character นี้อยู่จริง และต้องสวมไอเทมนี้อยู่
    // effects: ยกเลิกค่า status ที่เปลี่ยนไปของ character ที่สวมไอเท็ม เช่น ความเร็วเพิ่ม ดาเมจลด พลังป้องกันลด
    // returns: ไม่มี
    void onUnequip(RPGCharacter character);
}

class BaseItem implements Item {
    private String name;
    private int speedPenalty;

    // requires: ต้องมีชื่อ และค่าความเร็วที่จะลดเมื่อ character สวมใส่ item นี้ (จำนวนเต็มไม่ติดลบ)
    // effects: สร้าง item ที่มีชื่อ และค่าความเร็วที่จะลดเมื่อ character สวมใส่ item ตาม input ที่เข้ามา
    // returns: ไม่มี
    protected BaseItem(String name, int speedPenalty) {
        this.name = name;
        this.speedPenalty = speedPenalty;
    }

    // requires: item นี้ ต้องมีชื่อ
    // effects: ไม่มี
    // returns: ชื่อของ item นี้
    public String name() {
        return name;
    }

    // requires: item นี้ ต้องมีค่าความเร็วที่จะลดเมื่อ character สวมใส่ item
    // effects: ไม่มี
    // returns: ค่าความเร็วที่จะลดเมื่อ character สวมใส่ item
    public int speedPenalty() {
        return speedPenalty;
    }

    // requires: ต้องมี character นี้อยู่จริง ต้องไม่สวมไอเทมนี้อยู่แล้ว และ character ต้อง instanceof BaseRPGCharacter
    // effects: ความเร็วของ character ลดลงตาม speedPenalty
    // returns: ไม่มี
    public void onEquip(RPGCharacter character) {
        BaseRPGCharacter c = (BaseRPGCharacter) character;
        c.changeSpeed(0 - speedPenalty);
    }

    // requires: ต้องมี character นี้อยู่จริง ต้องสวมไอเทมนี้อยู่แล้ว และ character ต้อง instanceof BaseRPGCharacter
    // effects: ความเร็วของ character ก่อนใส่ item จะกลับมา
    // returns: ไม่มี
    public void onUnequip(RPGCharacter character) {
        BaseRPGCharacter c = (BaseRPGCharacter) character;
        c.changeSpeed(speedPenalty);
    }
}
