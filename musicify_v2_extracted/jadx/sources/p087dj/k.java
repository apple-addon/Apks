package p087dj;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ k[] $VALUES;
    public static final k AFTER_DOT;
    public static final k BEGINNING;
    public static final k MIDDLE;

    static {
        k kVar = new k("BEGINNING", 0);
        BEGINNING = kVar;
        k kVar2 = new k("MIDDLE", 1);
        MIDDLE = kVar2;
        k kVar3 = new k("AFTER_DOT", 2);
        AFTER_DOT = kVar3;
        k[] kVarArr = {kVar, kVar2, kVar3};
        $VALUES = kVarArr;
        $ENTRIES = C4609h0.e(kVarArr);
    }

    public k() {
        throw null;
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) $VALUES.clone();
    }
}
