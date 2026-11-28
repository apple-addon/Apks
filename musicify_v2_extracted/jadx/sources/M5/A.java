package M5;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ A[] $VALUES;
    public static final A DROP_WORK_REQUEST;
    public static final A RUN_AS_NON_EXPEDITED_WORK_REQUEST;

    static {
        A a10 = new A("RUN_AS_NON_EXPEDITED_WORK_REQUEST", 0);
        RUN_AS_NON_EXPEDITED_WORK_REQUEST = a10;
        A a11 = new A("DROP_WORK_REQUEST", 1);
        DROP_WORK_REQUEST = a11;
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
