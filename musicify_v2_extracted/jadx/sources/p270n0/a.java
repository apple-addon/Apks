package p270n0;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    public static final a End;
    public static final a Inner;
    public static final a NotByUser;
    public static final a Start;

    static {
        a aVar = new a("Start", 0);
        Start = aVar;
        a aVar2 = new a("End", 1);
        End = aVar2;
        a aVar3 = new a("Inner", 2);
        Inner = aVar3;
        a aVar4 = new a("NotByUser", 3);
        NotByUser = aVar4;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4};
        $VALUES = aVarArr;
        $ENTRIES = C4609h0.e(aVarArr);
    }

    public a() {
        throw null;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }
}
