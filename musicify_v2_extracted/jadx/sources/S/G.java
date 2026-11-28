package S;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ G[] $VALUES;
    public static final G Both;
    public static final G Horizontal;
    public static final G Vertical;

    static {
        G g10 = new G("Vertical", 0);
        Vertical = g10;
        G g11 = new G("Horizontal", 1);
        Horizontal = g11;
        G g12 = new G("Both", 2);
        Both = g12;
        G[] gArr = {g10, g11, g12};
        $VALUES = gArr;
        $ENTRIES = C4609h0.e(gArr);
    }

    public G() {
        throw null;
    }

    public static G valueOf(String str) {
        return (G) Enum.valueOf(G.class, str);
    }

    public static G[] values() {
        return (G[]) $VALUES.clone();
    }
}
