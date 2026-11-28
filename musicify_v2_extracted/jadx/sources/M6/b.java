package M6;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;
    public static final b ASSET;
    public static final b LYRICS;

    static {
        b bVar = new b("ASSET", 0);
        ASSET = bVar;
        b bVar2 = new b("LYRICS", 1);
        LYRICS = bVar2;
        b[] bVarArr = {bVar, bVar2};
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
