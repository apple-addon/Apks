package Yj;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ h[] $VALUES;
    public static final h ALREADY_SELECTED;
    public static final h CANCELLED;
    public static final h REREGISTER;
    public static final h SUCCESSFUL;

    static {
        h hVar = new h("SUCCESSFUL", 0);
        SUCCESSFUL = hVar;
        h hVar2 = new h("REREGISTER", 1);
        REREGISTER = hVar2;
        h hVar3 = new h("CANCELLED", 2);
        CANCELLED = hVar3;
        h hVar4 = new h("ALREADY_SELECTED", 3);
        ALREADY_SELECTED = hVar4;
        h[] hVarArr = {hVar, hVar2, hVar3, hVar4};
        $VALUES = hVarArr;
        $ENTRIES = C4609h0.e(hVarArr);
    }

    public h() {
        throw null;
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) $VALUES.clone();
    }
}
