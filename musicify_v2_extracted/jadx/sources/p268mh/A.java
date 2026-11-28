package p268mh;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ A[] $VALUES;
    public static final A Effect;
    public static final A Source;

    static {
        A a10 = new A("Effect", 0);
        Effect = a10;
        A a11 = new A("Source", 1);
        Source = a11;
        A[] aArr = {a10, a11};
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
