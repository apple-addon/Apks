package Wb;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class x {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ x[] $VALUES;
    public static final x Both;
    public static final x FullSwipeOnly;
    public static final x RevealOnly;

    static {
        x xVar = new x("Both", 0);
        Both = xVar;
        x xVar2 = new x("RevealOnly", 1);
        RevealOnly = xVar2;
        x xVar3 = new x("FullSwipeOnly", 2);
        FullSwipeOnly = xVar3;
        x[] xVarArr = {xVar, xVar2, xVar3};
        $VALUES = xVarArr;
        $ENTRIES = C4609h0.e(xVarArr);
    }

    public x() {
        throw null;
    }

    public static x valueOf(String str) {
        return (x) Enum.valueOf(x.class, str);
    }

    public static x[] values() {
        return (x[]) $VALUES.clone();
    }
}
