package p757m1;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: m1.h0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC20522h0 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC20522h0[] $VALUES;
    public static final EnumC20522h0 Max;
    public static final EnumC20522h0 Min;

    static {
        EnumC20522h0 enumC20522h0 = new EnumC20522h0("Min", 0);
        Min = enumC20522h0;
        EnumC20522h0 enumC20522h1 = new EnumC20522h0("Max", 1);
        Max = enumC20522h1;
        EnumC20522h0[] enumC20522h0Arr = {enumC20522h0, enumC20522h1};
        $VALUES = enumC20522h0Arr;
        $ENTRIES = C17167h0.m21477e(enumC20522h0Arr);
    }

    public EnumC20522h0() {
        throw null;
    }

    public static EnumC20522h0 valueOf(String str) {
        return (EnumC20522h0) Enum.valueOf(EnumC20522h0.class, str);
    }

    public static EnumC20522h0[] values() {
        return (EnumC20522h0[]) $VALUES.clone();
    }
}
