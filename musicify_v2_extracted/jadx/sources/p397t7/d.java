package p397t7;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;
    public static final d Artwork;
    public static final d ExtendGradient;
    public static final d PageBackground;

    static {
        d dVar = new d("PageBackground", 0);
        PageBackground = dVar;
        d dVar2 = new d("Artwork", 1);
        Artwork = dVar2;
        d dVar3 = new d("ExtendGradient", 2);
        ExtendGradient = dVar3;
        d[] dVarArr = {dVar, dVar2, dVar3};
        $VALUES = dVarArr;
        $ENTRIES = C4609h0.e(dVarArr);
    }

    public d() {
        throw null;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }
}
