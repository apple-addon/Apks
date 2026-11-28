package p486y0;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ A[] $VALUES;
    public static final A DefaultEffects;
    public static final A DefaultSpatial;
    public static final A FastEffects;
    public static final A FastSpatial;
    public static final A SlowEffects;
    public static final A SlowSpatial;

    static {
        A a10 = new A("DefaultSpatial", 0);
        DefaultSpatial = a10;
        A a11 = new A("FastSpatial", 1);
        FastSpatial = a11;
        A a12 = new A("SlowSpatial", 2);
        SlowSpatial = a12;
        A a13 = new A("DefaultEffects", 3);
        DefaultEffects = a13;
        A a14 = new A("FastEffects", 4);
        FastEffects = a14;
        A a15 = new A("SlowEffects", 5);
        SlowEffects = a15;
        A[] aArr = {a10, a11, a12, a13, a14, a15};
        $VALUES = aArr;
        $ENTRIES = C4609h0.e(aArr);
    }

    public A() {
        throw null;
    }

    public static A valueOf(String str) {
        return (A) Enum.valueOf(A.class, str);
    }

    public static A[] values() {
        return (A[]) $VALUES.clone();
    }
}
