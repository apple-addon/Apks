package Q0;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ e[] $VALUES;
    public static final e VIEW_APPEAR;
    public static final e VIEW_DISAPPEAR;

    static {
        e eVar = new e("VIEW_APPEAR", 0);
        VIEW_APPEAR = eVar;
        e eVar2 = new e("VIEW_DISAPPEAR", 1);
        VIEW_DISAPPEAR = eVar2;
        e[] eVarArr = {eVar, eVar2};
        $VALUES = eVarArr;
        $ENTRIES = C4609h0.e(eVarArr);
    }

    public e() {
        throw null;
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }
}
