package F8;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ h[] $VALUES;
    public static final h CANCEL_BATCH;
    public static final h FREE_SPACE_CONSTRAINT_ERROR;
    public static final h IGNORE;
    public static final h NETWORK_CONSTRAINT_ERROR;
    public static final h RETRY_DIFFERENT_FLAVOR;
    public static final h RETRY_ITEM;
    public static final h STORE_ERROR;

    static {
        h hVar = new h("IGNORE", 0);
        IGNORE = hVar;
        h hVar2 = new h("RETRY_ITEM", 1);
        RETRY_ITEM = hVar2;
        h hVar3 = new h("STORE_ERROR", 2);
        STORE_ERROR = hVar3;
        h hVar4 = new h("NETWORK_CONSTRAINT_ERROR", 3);
        NETWORK_CONSTRAINT_ERROR = hVar4;
        h hVar5 = new h("FREE_SPACE_CONSTRAINT_ERROR", 4);
        FREE_SPACE_CONSTRAINT_ERROR = hVar5;
        h hVar6 = new h("RETRY_DIFFERENT_FLAVOR", 5);
        RETRY_DIFFERENT_FLAVOR = hVar6;
        h hVar7 = new h("CANCEL_BATCH", 6);
        CANCEL_BATCH = hVar7;
        h[] hVarArr = {hVar, hVar2, hVar3, hVar4, hVar5, hVar6, hVar7};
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
