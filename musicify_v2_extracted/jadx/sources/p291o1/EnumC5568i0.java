package p291o1;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: o1.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC5568i0 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC5568i0[] $VALUES;
    public static final EnumC5568i0 Max;
    public static final EnumC5568i0 Min;

    static {
        EnumC5568i0 enumC5568i0 = new EnumC5568i0("Min", 0);
        Min = enumC5568i0;
        EnumC5568i0 enumC5568i1 = new EnumC5568i0("Max", 1);
        Max = enumC5568i1;
        EnumC5568i0[] enumC5568i0Arr = {enumC5568i0, enumC5568i1};
        $VALUES = enumC5568i0Arr;
        $ENTRIES = C4609h0.e(enumC5568i0Arr);
    }

    public EnumC5568i0() {
        throw null;
    }

    public static EnumC5568i0 valueOf(String str) {
        return (EnumC5568i0) Enum.valueOf(EnumC5568i0.class, str);
    }

    public static EnumC5568i0[] values() {
        return (EnumC5568i0[]) $VALUES.clone();
    }
}
