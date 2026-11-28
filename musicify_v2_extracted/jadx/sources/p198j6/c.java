package p198j6;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    public static final c AUTOMATIC;
    public static final c EXACT;
    public static final c INEXACT;

    static {
        c cVar = new c("EXACT", 0);
        EXACT = cVar;
        c cVar2 = new c("INEXACT", 1);
        INEXACT = cVar2;
        c cVar3 = new c("AUTOMATIC", 2);
        AUTOMATIC = cVar3;
        c[] cVarArr = {cVar, cVar2, cVar3};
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
