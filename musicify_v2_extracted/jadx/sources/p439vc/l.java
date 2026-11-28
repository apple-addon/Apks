package p439vc;

import com.apple.android.music.playback.BR;
import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ l[] $VALUES;
    public static final a Companion;
    public static final l Grid;
    public static final l ScrollingList;
    private static final float scrollListMinHeight;
    private static final float scrollListMinWidth;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
        l lVar = new l("ScrollingList", 0);
        ScrollingList = lVar;
        l lVar2 = new l("Grid", 1);
        Grid = lVar2;
        l[] lVarArr = {lVar, lVar2};
        $VALUES = lVarArr;
        $ENTRIES = C4609h0.e(lVarArr);
        Companion = new a();
        scrollListMinWidth = BR.horizontalMargin;
        scrollListMinHeight = 144;
    }

    public l() {
        throw null;
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) $VALUES.clone();
    }
}
