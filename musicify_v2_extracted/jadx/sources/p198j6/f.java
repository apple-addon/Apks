package p198j6;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ f[] $VALUES;
    public static final f FILL;
    public static final f FIT;

    static {
        f fVar = new f("FILL", 0);
        FILL = fVar;
        f fVar2 = new f("FIT", 1);
        FIT = fVar2;
        f[] fVarArr = {fVar, fVar2};
        $VALUES = fVarArr;
        $ENTRIES = C4609h0.e(fVarArr);
    }

    public f() {
        throw null;
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) $VALUES.clone();
    }
}
