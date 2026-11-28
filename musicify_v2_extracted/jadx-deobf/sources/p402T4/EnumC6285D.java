package p402T4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: T4.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6285D {
    private static final /* synthetic */ EnumC6285D[] $VALUES;
    public static final EnumC6285D APPEND;
    public static final EnumC6285D PREPEND;
    public static final EnumC6285D REFRESH;

    static {
        EnumC6285D enumC6285D = new EnumC6285D("REFRESH", 0);
        REFRESH = enumC6285D;
        EnumC6285D enumC6285D2 = new EnumC6285D("PREPEND", 1);
        PREPEND = enumC6285D2;
        EnumC6285D enumC6285D3 = new EnumC6285D("APPEND", 2);
        APPEND = enumC6285D3;
        $VALUES = new EnumC6285D[]{enumC6285D, enumC6285D2, enumC6285D3};
    }

    public EnumC6285D() {
        throw null;
    }

    public static EnumC6285D valueOf(String str) {
        return (EnumC6285D) Enum.valueOf(EnumC6285D.class, str);
    }

    public static EnumC6285D[] values() {
        return (EnumC6285D[]) $VALUES.clone();
    }
}
