package S;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: S.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2088r0 {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ EnumC2088r0[] $VALUES;
    public static final EnumC2088r0 Max;
    public static final EnumC2088r0 Min;

    static {
        EnumC2088r0 enumC2088r0 = new EnumC2088r0("Min", 0);
        Min = enumC2088r0;
        EnumC2088r0 enumC2088r1 = new EnumC2088r0("Max", 1);
        Max = enumC2088r1;
        EnumC2088r0[] enumC2088r0Arr = {enumC2088r0, enumC2088r1};
        $VALUES = enumC2088r0Arr;
        $ENTRIES = C4609h0.e(enumC2088r0Arr);
    }

    public EnumC2088r0() {
        throw null;
    }

    public static EnumC2088r0 valueOf(String str) {
        return (EnumC2088r0) Enum.valueOf(EnumC2088r0.class, str);
    }

    public static EnumC2088r0[] values() {
        return (EnumC2088r0[]) $VALUES.clone();
    }
}
