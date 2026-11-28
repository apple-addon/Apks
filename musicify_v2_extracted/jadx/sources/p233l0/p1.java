package p233l0;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p1 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ p1[] $VALUES;
    public static final p1 End;
    public static final p1 Start;

    static {
        p1 p1Var = new p1("Start", 0);
        Start = p1Var;
        p1 p1Var2 = new p1("End", 1);
        End = p1Var2;
        p1[] p1VarArr = {p1Var, p1Var2};
        $VALUES = p1VarArr;
        $ENTRIES = C4609h0.e(p1VarArr);
    }

    public p1() {
        throw null;
    }

    public static p1 valueOf(String str) {
        return (p1) Enum.valueOf(p1.class, str);
    }

    public static p1[] values() {
        return (p1[]) $VALUES.clone();
    }
}
