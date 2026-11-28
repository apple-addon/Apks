package Ta;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Ta.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC2379d {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ EnumC2379d[] $VALUES;
    public static final EnumC2379d FINISH_CURRENT;
    public static final EnumC2379d IMMEDIATE;

    static {
        EnumC2379d enumC2379d = new EnumC2379d("IMMEDIATE", 0);
        IMMEDIATE = enumC2379d;
        EnumC2379d enumC2379d2 = new EnumC2379d("FINISH_CURRENT", 1);
        FINISH_CURRENT = enumC2379d2;
        EnumC2379d[] enumC2379dArr = {enumC2379d, enumC2379d2};
        $VALUES = enumC2379dArr;
        $ENTRIES = C4609h0.e(enumC2379dArr);
    }

    public EnumC2379d() {
        throw null;
    }

    public static EnumC2379d valueOf(String str) {
        return (EnumC2379d) Enum.valueOf(EnumC2379d.class, str);
    }

    public static EnumC2379d[] values() {
        return (EnumC2379d[]) $VALUES.clone();
    }
}
