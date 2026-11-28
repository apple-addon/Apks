package Ta;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Ta.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC2380e {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ EnumC2380e[] $VALUES;
    public static final EnumC2380e GENERATION;
    public static final EnumC2380e IDLE;
    public static final EnumC2380e PRE_INPUT_INPUT;
    public static final EnumC2380e TRACK;

    static {
        EnumC2380e enumC2380e = new EnumC2380e("GENERATION", 0);
        GENERATION = enumC2380e;
        EnumC2380e enumC2380e2 = new EnumC2380e("PRE_INPUT_INPUT", 1);
        PRE_INPUT_INPUT = enumC2380e2;
        EnumC2380e enumC2380e3 = new EnumC2380e("IDLE", 2);
        IDLE = enumC2380e3;
        EnumC2380e enumC2380e4 = new EnumC2380e("TRACK", 3);
        TRACK = enumC2380e4;
        EnumC2380e[] enumC2380eArr = {enumC2380e, enumC2380e2, enumC2380e3, enumC2380e4};
        $VALUES = enumC2380eArr;
        $ENTRIES = C4609h0.e(enumC2380eArr);
    }

    public EnumC2380e() {
        throw null;
    }

    public static EnumC2380e valueOf(String str) {
        return (EnumC2380e) Enum.valueOf(EnumC2380e.class, str);
    }

    public static EnumC2380e[] values() {
        return (EnumC2380e[]) $VALUES.clone();
    }
}
