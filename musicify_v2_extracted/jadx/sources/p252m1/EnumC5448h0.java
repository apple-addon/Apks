package p252m1;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: m1.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC5448h0 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC5448h0[] $VALUES;
    public static final EnumC5448h0 Max;
    public static final EnumC5448h0 Min;

    static {
        EnumC5448h0 enumC5448h0 = new EnumC5448h0("Min", 0);
        Min = enumC5448h0;
        EnumC5448h0 enumC5448h1 = new EnumC5448h0("Max", 1);
        Max = enumC5448h1;
        EnumC5448h0[] enumC5448h0Arr = {enumC5448h0, enumC5448h1};
        $VALUES = enumC5448h0Arr;
        $ENTRIES = C4609h0.e(enumC5448h0Arr);
    }

    public EnumC5448h0() {
        throw null;
    }

    public static EnumC5448h0 valueOf(String str) {
        return (EnumC5448h0) Enum.valueOf(EnumC5448h0.class, str);
    }

    public static EnumC5448h0[] values() {
        return (EnumC5448h0[]) $VALUES.clone();
    }
}
