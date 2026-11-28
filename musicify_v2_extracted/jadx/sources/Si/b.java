package Si;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;
    public static final b FLEXIBLE_LOWER_BOUND;
    public static final b FLEXIBLE_UPPER_BOUND;
    public static final b INFLEXIBLE;

    static {
        b bVar = new b("INFLEXIBLE", 0);
        INFLEXIBLE = bVar;
        b bVar2 = new b("FLEXIBLE_UPPER_BOUND", 1);
        FLEXIBLE_UPPER_BOUND = bVar2;
        b bVar3 = new b("FLEXIBLE_LOWER_BOUND", 2);
        FLEXIBLE_LOWER_BOUND = bVar3;
        b[] bVarArr = {bVar, bVar2, bVar3};
        $VALUES = bVarArr;
        $ENTRIES = C4609h0.e(bVarArr);
    }

    public b() {
        throw null;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }
}
