package li;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    public static final c BOTTOM_UP;
    public static final c TOP_DOWN;

    static {
        c cVar = new c("TOP_DOWN", 0);
        TOP_DOWN = cVar;
        c cVar2 = new c("BOTTOM_UP", 1);
        BOTTOM_UP = cVar2;
        c[] cVarArr = {cVar, cVar2};
        $VALUES = cVarArr;
        $ENTRIES = C4609h0.e(cVarArr);
    }

    public c() {
        throw null;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }
}
