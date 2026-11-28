package K9;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;
    public static final b IDEAS;
    public static final b INITIALIZE;
    public static final b MOVE;
    public static final b QUERY;
    public static final b REDO;
    public static final b UNDO;

    static {
        b bVar = new b("INITIALIZE", 0);
        INITIALIZE = bVar;
        b bVar2 = new b("IDEAS", 1);
        IDEAS = bVar2;
        b bVar3 = new b("QUERY", 2);
        QUERY = bVar3;
        b bVar4 = new b("UNDO", 3);
        UNDO = bVar4;
        b bVar5 = new b("REDO", 4);
        REDO = bVar5;
        b bVar6 = new b("MOVE", 5);
        MOVE = bVar6;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4, bVar5, bVar6};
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
