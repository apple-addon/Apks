package p374Rh;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Rh.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC5433e {
    private static final /* synthetic */ EnumC5433e[] $VALUES;
    public static final EnumC5433e BOUNDARY;
    public static final EnumC5433e END;
    public static final EnumC5433e IMMEDIATE;

    static {
        EnumC5433e enumC5433e = new EnumC5433e("IMMEDIATE", 0);
        IMMEDIATE = enumC5433e;
        EnumC5433e enumC5433e2 = new EnumC5433e("BOUNDARY", 1);
        BOUNDARY = enumC5433e2;
        EnumC5433e enumC5433e3 = new EnumC5433e("END", 2);
        END = enumC5433e3;
        $VALUES = new EnumC5433e[]{enumC5433e, enumC5433e2, enumC5433e3};
    }

    public EnumC5433e() {
        throw null;
    }

    public static EnumC5433e valueOf(String str) {
        return (EnumC5433e) Enum.valueOf(EnumC5433e.class, str);
    }

    public static EnumC5433e[] values() {
        return (EnumC5433e[]) $VALUES.clone();
    }
}
