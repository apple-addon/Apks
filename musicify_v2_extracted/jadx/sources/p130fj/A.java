package p130fj;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ A[] $VALUES;
    public static final A ALL;
    public static final A NONE;
    public static final A ONLY_NON_SYNTHESIZED;

    static {
        A a10 = new A("ALL", 0);
        ALL = a10;
        A a11 = new A("ONLY_NON_SYNTHESIZED", 1);
        ONLY_NON_SYNTHESIZED = a11;
        A a12 = new A("NONE", 2);
        NONE = a12;
        A[] aArr = {a10, a11, a12};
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
