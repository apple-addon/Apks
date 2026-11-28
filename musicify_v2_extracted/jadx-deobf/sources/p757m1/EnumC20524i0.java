package p757m1;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: m1.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC20524i0 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC20524i0[] $VALUES;
    public static final EnumC20524i0 Height;
    public static final EnumC20524i0 Width;

    static {
        EnumC20524i0 enumC20524i0 = new EnumC20524i0("Width", 0);
        Width = enumC20524i0;
        EnumC20524i0 enumC20524i1 = new EnumC20524i0("Height", 1);
        Height = enumC20524i1;
        EnumC20524i0[] enumC20524i0Arr = {enumC20524i0, enumC20524i1};
        $VALUES = enumC20524i0Arr;
        $ENTRIES = C17167h0.m21477e(enumC20524i0Arr);
    }

    public EnumC20524i0() {
        throw null;
    }

    public static EnumC20524i0 valueOf(String str) {
        return (EnumC20524i0) Enum.valueOf(EnumC20524i0.class, str);
    }

    public static EnumC20524i0[] values() {
        return (EnumC20524i0[]) $VALUES.clone();
    }
}
