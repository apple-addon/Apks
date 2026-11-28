package p786o1;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: o1.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC21005i0 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC21005i0[] $VALUES;
    public static final EnumC21005i0 Max;
    public static final EnumC21005i0 Min;

    static {
        EnumC21005i0 enumC21005i0 = new EnumC21005i0("Min", 0);
        Min = enumC21005i0;
        EnumC21005i0 enumC21005i1 = new EnumC21005i0("Max", 1);
        Max = enumC21005i1;
        EnumC21005i0[] enumC21005i0Arr = {enumC21005i0, enumC21005i1};
        $VALUES = enumC21005i0Arr;
        $ENTRIES = C17167h0.m21477e(enumC21005i0Arr);
    }

    public EnumC21005i0() {
        throw null;
    }

    public static EnumC21005i0 valueOf(String str) {
        return (EnumC21005i0) Enum.valueOf(EnumC21005i0.class, str);
    }

    public static EnumC21005i0[] values() {
        return (EnumC21005i0[]) $VALUES.clone();
    }
}
