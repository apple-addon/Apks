package p312p1;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f1 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ f1[] $VALUES;
    public static final f1 Hidden;
    public static final f1 Shown;

    static {
        f1 f1Var = new f1("Shown", 0);
        Shown = f1Var;
        f1 f1Var2 = new f1("Hidden", 1);
        Hidden = f1Var2;
        f1[] f1VarArr = {f1Var, f1Var2};
        $VALUES = f1VarArr;
        $ENTRIES = C4609h0.e(f1VarArr);
    }

    public f1() {
        throw null;
    }

    public static f1 valueOf(String str) {
        return (f1) Enum.valueOf(f1.class, str);
    }

    public static f1[] values() {
        return (f1[]) $VALUES.clone();
    }
}
