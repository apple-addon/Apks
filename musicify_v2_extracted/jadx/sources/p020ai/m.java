package p020ai;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ m[] $VALUES;
    public static final m NONE;
    public static final m PUBLICATION;
    public static final m SYNCHRONIZED;

    static {
        m mVar = new m("SYNCHRONIZED", 0);
        SYNCHRONIZED = mVar;
        m mVar2 = new m("PUBLICATION", 1);
        PUBLICATION = mVar2;
        m mVar3 = new m("NONE", 2);
        NONE = mVar3;
        m[] mVarArr = {mVar, mVar2, mVar3};
        $VALUES = mVarArr;
        $ENTRIES = C4609h0.e(mVarArr);
    }

    public m() {
        throw null;
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) $VALUES.clone();
    }
}
