package p435v7;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class G {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ G[] $VALUES;
    public static final G Compact;
    public static final G Wide;

    static {
        G g10 = new G("Compact", 0);
        Compact = g10;
        G g11 = new G("Wide", 1);
        Wide = g11;
        G[] gArr = {g10, g11};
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
