package A9;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;
    public static final b OFF;
    public static final b ON_PAGE_LOADED;
    public static final b ON_PAGE_LOADING;
    public static final b ON_PAGE_LOADING_ERROR;

    static {
        b bVar = new b("OFF", 0);
        OFF = bVar;
        b bVar2 = new b("ON_PAGE_LOADING", 1);
        ON_PAGE_LOADING = bVar2;
        b bVar3 = new b("ON_PAGE_LOADED", 2);
        ON_PAGE_LOADED = bVar3;
        b bVar4 = new b("ON_PAGE_LOADING_ERROR", 3);
        ON_PAGE_LOADING_ERROR = bVar4;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4};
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
