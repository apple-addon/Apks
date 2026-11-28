package p130fj;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ z[] $VALUES;
    public static final z RENDER_OPEN;
    public static final z RENDER_OPEN_OVERRIDE;
    public static final z RENDER_OVERRIDE;

    static {
        z zVar = new z("RENDER_OVERRIDE", 0);
        RENDER_OVERRIDE = zVar;
        z zVar2 = new z("RENDER_OPEN", 1);
        RENDER_OPEN = zVar2;
        z zVar3 = new z("RENDER_OPEN_OVERRIDE", 2);
        RENDER_OPEN_OVERRIDE = zVar3;
        z[] zVarArr = {zVar, zVar2, zVar3};
        $VALUES = zVarArr;
        $ENTRIES = C4609h0.e(zVarArr);
    }

    public z() {
        throw null;
    }

    public static z valueOf(String str) {
        return (z) Enum.valueOf(z.class, str);
    }

    public static z[] values() {
        return (z[]) $VALUES.clone();
    }
}
