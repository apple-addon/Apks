package p311p0;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: p0.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC5631n {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC5631n[] $VALUES;
    public static final EnumC5631n COLLAPSED;
    public static final EnumC5631n CROSSED;
    public static final EnumC5631n NOT_CROSSED;

    static {
        EnumC5631n enumC5631n = new EnumC5631n("CROSSED", 0);
        CROSSED = enumC5631n;
        EnumC5631n enumC5631n2 = new EnumC5631n("NOT_CROSSED", 1);
        NOT_CROSSED = enumC5631n2;
        EnumC5631n enumC5631n3 = new EnumC5631n("COLLAPSED", 2);
        COLLAPSED = enumC5631n3;
        EnumC5631n[] enumC5631nArr = {enumC5631n, enumC5631n2, enumC5631n3};
        $VALUES = enumC5631nArr;
        $ENTRIES = C4609h0.e(enumC5631nArr);
    }

    public EnumC5631n() {
        throw null;
    }

    public static EnumC5631n valueOf(String str) {
        return (EnumC5631n) Enum.valueOf(EnumC5631n.class, str);
    }

    public static EnumC5631n[] values() {
        return (EnumC5631n[]) $VALUES.clone();
    }
}
