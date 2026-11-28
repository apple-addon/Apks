package la;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: la.i2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC20250i2 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC20250i2[] $VALUES;
    public static final EnumC20250i2 Landscape;
    public static final EnumC20250i2 Portrait;

    static {
        EnumC20250i2 enumC20250i2 = new EnumC20250i2("Portrait", 0);
        Portrait = enumC20250i2;
        EnumC20250i2 enumC20250i3 = new EnumC20250i2("Landscape", 1);
        Landscape = enumC20250i3;
        EnumC20250i2[] enumC20250i2Arr = {enumC20250i2, enumC20250i3};
        $VALUES = enumC20250i2Arr;
        $ENTRIES = C17167h0.m21477e(enumC20250i2Arr);
    }

    public EnumC20250i2() {
        throw null;
    }

    public static EnumC20250i2 valueOf(String str) {
        return (EnumC20250i2) Enum.valueOf(EnumC20250i2.class, str);
    }

    public static EnumC20250i2[] values() {
        return (EnumC20250i2[]) $VALUES.clone();
    }
}
