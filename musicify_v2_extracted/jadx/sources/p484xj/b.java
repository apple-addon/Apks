package p484xj;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;
    public static final b FOR_INCORPORATION;
    public static final b FOR_SUBTYPING;
    public static final b FROM_EXPRESSION;

    static {
        b bVar = new b("FOR_SUBTYPING", 0);
        FOR_SUBTYPING = bVar;
        b bVar2 = new b("FOR_INCORPORATION", 1);
        FOR_INCORPORATION = bVar2;
        b bVar3 = new b("FROM_EXPRESSION", 2);
        FROM_EXPRESSION = bVar3;
        b[] bVarArr = {bVar, bVar2, bVar3};
        $VALUES = bVarArr;
        $ENTRIES = C4609h0.e(bVarArr);
    }

    public b() {
        throw null;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }
}
