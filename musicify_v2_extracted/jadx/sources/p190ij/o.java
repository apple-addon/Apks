package p190ij;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ o[] $VALUES;
    public static final o COMMON_SUPER_TYPE;
    public static final o INTERSECTION_TYPE;

    static {
        o oVar = new o("COMMON_SUPER_TYPE", 0);
        COMMON_SUPER_TYPE = oVar;
        o oVar2 = new o("INTERSECTION_TYPE", 1);
        INTERSECTION_TYPE = oVar2;
        o[] oVarArr = {oVar, oVar2};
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
