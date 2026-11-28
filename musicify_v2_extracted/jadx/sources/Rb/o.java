package Rb;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class o {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ o[] $VALUES;
    public static final o HIGH;
    public static final o LOW;
    public static final o MID;

    static {
        o oVar = new o("HIGH", 0);
        HIGH = oVar;
        o oVar2 = new o("MID", 1);
        MID = oVar2;
        o oVar3 = new o("LOW", 2);
        LOW = oVar3;
        o[] oVarArr = {oVar, oVar2, oVar3};
        $VALUES = oVarArr;
        $ENTRIES = C4609h0.e(oVarArr);
    }

    public o() {
        throw null;
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) $VALUES.clone();
    }
}
