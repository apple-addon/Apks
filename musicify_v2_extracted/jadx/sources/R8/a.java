package R8;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    public static final a Failed;
    public static final a SessionInvalid;
    public static final a Success;
    public static final a UnexpectedState;

    static {
        a aVar = new a("Success", 0);
        Success = aVar;
        a aVar2 = new a("Failed", 1);
        Failed = aVar2;
        a aVar3 = new a("SessionInvalid", 2);
        SessionInvalid = aVar3;
        a aVar4 = new a("UnexpectedState", 3);
        UnexpectedState = aVar4;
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
