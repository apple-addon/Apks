package Ci;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    public static final a Companion;
    public static final c Function;
    public static final c KFunction;
    public static final c KSuspendFunction;
    public static final c SuspendFunction;
    public static final c UNKNOWN;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
        c cVar = new c("Function", 0);
        Function = cVar;
        c cVar2 = new c("SuspendFunction", 1);
        SuspendFunction = cVar2;
        c cVar3 = new c("KFunction", 2);
        KFunction = cVar3;
        c cVar4 = new c("KSuspendFunction", 3);
        KSuspendFunction = cVar4;
        c cVar5 = new c("UNKNOWN", 4);
        UNKNOWN = cVar5;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5};
        $VALUES = cVarArr;
        $ENTRIES = C4609h0.e(cVarArr);
        Companion = new a();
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
