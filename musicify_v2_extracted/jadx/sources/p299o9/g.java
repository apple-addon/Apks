package p299o9;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ g[] $VALUES;
    public static final g DOWNLOAD;
    public static final g PLAYBACK;

    static {
        g gVar = new g("PLAYBACK", 0);
        PLAYBACK = gVar;
        g gVar2 = new g("DOWNLOAD", 1);
        DOWNLOAD = gVar2;
        g[] gVarArr = {gVar, gVar2};
        $VALUES = gVarArr;
        $ENTRIES = C4609h0.e(gVarArr);
    }

    public g() {
        throw null;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) $VALUES.clone();
    }
}
