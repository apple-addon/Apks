package p337q7;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class l {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ l[] $VALUES;
    public static final l DESELECT_ALL;
    public static final l NONE;
    public static final l SELECT_ALL;

    static {
        l lVar = new l("SELECT_ALL", 0);
        SELECT_ALL = lVar;
        l lVar2 = new l("DESELECT_ALL", 1);
        DESELECT_ALL = lVar2;
        l lVar3 = new l("NONE", 2);
        NONE = lVar3;
        l[] lVarArr = {lVar, lVar2, lVar3};
        $VALUES = lVarArr;
        $ENTRIES = C4609h0.e(lVarArr);
    }

    public l() {
        throw null;
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) $VALUES.clone();
    }
}
