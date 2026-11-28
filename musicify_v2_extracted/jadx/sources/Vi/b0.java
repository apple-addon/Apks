package Vi;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ b0[] $VALUES;
    public static final b0 FLEXIBLE_LOWER;
    public static final b0 FLEXIBLE_UPPER;
    public static final b0 INFLEXIBLE;

    static {
        b0 b0Var = new b0("FLEXIBLE_LOWER", 0);
        FLEXIBLE_LOWER = b0Var;
        b0 b0Var2 = new b0("FLEXIBLE_UPPER", 1);
        FLEXIBLE_UPPER = b0Var2;
        b0 b0Var3 = new b0("INFLEXIBLE", 2);
        INFLEXIBLE = b0Var3;
        b0[] b0VarArr = {b0Var, b0Var2, b0Var3};
        $VALUES = b0VarArr;
        $ENTRIES = C4609h0.e(b0VarArr);
    }

    public b0() {
        throw null;
    }

    public static b0 valueOf(String str) {
        return (b0) Enum.valueOf(b0.class, str);
    }

    public static b0[] values() {
        return (b0[]) $VALUES.clone();
    }
}
