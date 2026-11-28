package Ua;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Ua.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC2454e {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ EnumC2454e[] $VALUES;
    public static final EnumC2454e FULL;
    public static final EnumC2454e REDUCED;
    public static final EnumC2454e STATIC;

    static {
        EnumC2454e enumC2454e = new EnumC2454e("FULL", 0);
        FULL = enumC2454e;
        EnumC2454e enumC2454e2 = new EnumC2454e("REDUCED", 1);
        REDUCED = enumC2454e2;
        EnumC2454e enumC2454e3 = new EnumC2454e("STATIC", 2);
        STATIC = enumC2454e3;
        EnumC2454e[] enumC2454eArr = {enumC2454e, enumC2454e2, enumC2454e3};
        $VALUES = enumC2454eArr;
        $ENTRIES = C4609h0.e(enumC2454eArr);
    }

    public EnumC2454e() {
        throw null;
    }

    public static EnumC2454e valueOf(String str) {
        return (EnumC2454e) Enum.valueOf(EnumC2454e.class, str);
    }

    public static EnumC2454e[] values() {
        return (EnumC2454e[]) $VALUES.clone();
    }
}
