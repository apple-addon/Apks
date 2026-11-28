package p211jj;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;
    public static final b ERROR;
    public static final b HIDDEN;
    public static final b WARNING;

    static {
        b bVar = new b("WARNING", 0);
        WARNING = bVar;
        b bVar2 = new b("ERROR", 1);
        ERROR = bVar2;
        b bVar3 = new b("HIDDEN", 2);
        HIDDEN = bVar3;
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
