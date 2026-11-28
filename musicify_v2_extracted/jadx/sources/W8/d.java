package W8;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;
    public static final d Stacked;
    public static final d Swiping;

    static {
        d dVar = new d("Swiping", 0);
        Swiping = dVar;
        d dVar2 = new d("Stacked", 1);
        Stacked = dVar2;
        d[] dVarArr = {dVar, dVar2};
        $VALUES = dVarArr;
        $ENTRIES = C4609h0.e(dVarArr);
    }

    public d() {
        throw null;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }
}
