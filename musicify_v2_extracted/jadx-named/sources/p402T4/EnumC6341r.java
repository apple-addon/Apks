package p402T4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: T4.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6341r {
    private static final /* synthetic */ EnumC6341r[] $VALUES;
    public static final EnumC6341r ITEM_TO_PLACEHOLDER;
    public static final EnumC6341r PLACEHOLDER_POSITION_CHANGE;
    public static final EnumC6341r PLACEHOLDER_TO_ITEM;

    static {
        EnumC6341r enumC6341r = new EnumC6341r("ITEM_TO_PLACEHOLDER", 0);
        ITEM_TO_PLACEHOLDER = enumC6341r;
        EnumC6341r enumC6341r2 = new EnumC6341r("PLACEHOLDER_TO_ITEM", 1);
        PLACEHOLDER_TO_ITEM = enumC6341r2;
        EnumC6341r enumC6341r3 = new EnumC6341r("PLACEHOLDER_POSITION_CHANGE", 2);
        PLACEHOLDER_POSITION_CHANGE = enumC6341r3;
        $VALUES = new EnumC6341r[]{enumC6341r, enumC6341r2, enumC6341r3};
    }

    public EnumC6341r() {
        throw null;
    }

    public static EnumC6341r valueOf(String str) {
        return (EnumC6341r) Enum.valueOf(EnumC6341r.class, str);
    }

    public static EnumC6341r[] values() {
        return (EnumC6341r[]) $VALUES.clone();
    }
}
