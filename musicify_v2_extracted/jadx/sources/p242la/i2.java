package p242la;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i2 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ i2[] $VALUES;
    public static final i2 Landscape;
    public static final i2 Portrait;

    static {
        i2 i2Var = new i2("Portrait", 0);
        Portrait = i2Var;
        i2 i2Var2 = new i2("Landscape", 1);
        Landscape = i2Var2;
        i2[] i2VarArr = {i2Var, i2Var2};
        $VALUES = i2VarArr;
        $ENTRIES = C4609h0.e(i2VarArr);
    }

    public i2() {
        throw null;
    }

    public static i2 valueOf(String str) {
        return (i2) Enum.valueOf(i2.class, str);
    }

    public static i2[] values() {
        return (i2[]) $VALUES.clone();
    }
}
