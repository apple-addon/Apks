package Z2;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E0 {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ E0[] $VALUES;
    public static final E0 Expand;
    public static final E0 Fixed;
    public static final E0 MatchParent;
    public static final E0 Wrap;

    static {
        E0 e10 = new E0("Wrap", 0);
        Wrap = e10;
        E0 e11 = new E0("Fixed", 1);
        Fixed = e11;
        E0 e12 = new E0("Expand", 2);
        Expand = e12;
        E0 e13 = new E0("MatchParent", 3);
        MatchParent = e13;
        E0[] e0Arr = {e10, e11, e12, e13};
        $VALUES = e0Arr;
        $ENTRIES = C4609h0.e(e0Arr);
    }

    public E0() {
        throw null;
    }

    public static E0 valueOf(String str) {
        return (E0) Enum.valueOf(E0.class, str);
    }

    public static E0[] values() {
        return (E0[]) $VALUES.clone();
    }
}
