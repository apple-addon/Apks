package p757m1;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: m1.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC20551w {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC20551w[] $VALUES;
    public static final EnumC20551w Max;
    public static final EnumC20551w Min;

    static {
        EnumC20551w enumC20551w = new EnumC20551w("Min", 0);
        Min = enumC20551w;
        EnumC20551w enumC20551w2 = new EnumC20551w("Max", 1);
        Max = enumC20551w2;
        EnumC20551w[] enumC20551wArr = {enumC20551w, enumC20551w2};
        $VALUES = enumC20551wArr;
        $ENTRIES = C17167h0.m21477e(enumC20551wArr);
    }

    public EnumC20551w() {
        throw null;
    }

    public static EnumC20551w valueOf(String str) {
        return (EnumC20551w) Enum.valueOf(EnumC20551w.class, str);
    }

    public static EnumC20551w[] values() {
        return (EnumC20551w[]) $VALUES.clone();
    }
}
