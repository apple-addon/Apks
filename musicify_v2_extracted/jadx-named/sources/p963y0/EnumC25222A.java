package p963y0;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: y0.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC25222A {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC25222A[] $VALUES;
    public static final EnumC25222A DefaultEffects;
    public static final EnumC25222A DefaultSpatial;
    public static final EnumC25222A FastEffects;
    public static final EnumC25222A FastSpatial;
    public static final EnumC25222A SlowEffects;
    public static final EnumC25222A SlowSpatial;

    static {
        EnumC25222A enumC25222A = new EnumC25222A("DefaultSpatial", 0);
        DefaultSpatial = enumC25222A;
        EnumC25222A enumC25222A2 = new EnumC25222A("FastSpatial", 1);
        FastSpatial = enumC25222A2;
        EnumC25222A enumC25222A3 = new EnumC25222A("SlowSpatial", 2);
        SlowSpatial = enumC25222A3;
        EnumC25222A enumC25222A4 = new EnumC25222A("DefaultEffects", 3);
        DefaultEffects = enumC25222A4;
        EnumC25222A enumC25222A5 = new EnumC25222A("FastEffects", 4);
        FastEffects = enumC25222A5;
        EnumC25222A enumC25222A6 = new EnumC25222A("SlowEffects", 5);
        SlowEffects = enumC25222A6;
        EnumC25222A[] enumC25222AArr = {enumC25222A, enumC25222A2, enumC25222A3, enumC25222A4, enumC25222A5, enumC25222A6};
        $VALUES = enumC25222AArr;
        $ENTRIES = C17167h0.m21477e(enumC25222AArr);
    }

    public EnumC25222A() {
        throw null;
    }

    public static EnumC25222A valueOf(String str) {
        return (EnumC25222A) Enum.valueOf(EnumC25222A.class, str);
    }

    public static EnumC25222A[] values() {
        return (EnumC25222A[]) $VALUES.clone();
    }
}
