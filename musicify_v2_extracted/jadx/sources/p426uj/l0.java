package p426uj;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l0 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ l0[] $VALUES;
    public static final l0 COMMON;
    public static final l0 SUPERTYPE;

    static {
        l0 l0Var = new l0("SUPERTYPE", 0);
        SUPERTYPE = l0Var;
        l0 l0Var2 = new l0("COMMON", 1);
        COMMON = l0Var2;
        l0[] l0VarArr = {l0Var, l0Var2};
        $VALUES = l0VarArr;
        $ENTRIES = C4609h0.e(l0VarArr);
    }

    public l0() {
        throw null;
    }

    public static l0 valueOf(String str) {
        return (l0) Enum.valueOf(l0.class, str);
    }

    public static l0[] values() {
        return (l0[]) $VALUES.clone();
    }
}
