package Ck;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t0 {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ t0[] $VALUES;
    public static final t0 INSERT;
    public static final t0 SWAP;

    static {
        t0 t0Var = new t0("SWAP", 0);
        SWAP = t0Var;
        t0 t0Var2 = new t0("INSERT", 1);
        INSERT = t0Var2;
        t0[] t0VarArr = {t0Var, t0Var2};
        $VALUES = t0VarArr;
        $ENTRIES = C4609h0.e(t0VarArr);
    }

    public t0() {
        throw null;
    }

    public static t0 valueOf(String str) {
        return (t0) Enum.valueOf(t0.class, str);
    }

    public static t0[] values() {
        return (t0[]) $VALUES.clone();
    }
}
