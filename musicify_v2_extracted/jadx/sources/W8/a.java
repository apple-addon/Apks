package W8;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    public static final a CLASS_1;
    public static final a CLASS_2;
    public static final a CLASS_3;
    public static final a CLASS_4;
    public static final a CLASS_5;
    public static final a CLASS_6;

    static {
        a aVar = new a("CLASS_1", 0);
        CLASS_1 = aVar;
        a aVar2 = new a("CLASS_2", 1);
        CLASS_2 = aVar2;
        a aVar3 = new a("CLASS_3", 2);
        CLASS_3 = aVar3;
        a aVar4 = new a("CLASS_4", 3);
        CLASS_4 = aVar4;
        a aVar5 = new a("CLASS_5", 4);
        CLASS_5 = aVar5;
        a aVar6 = new a("CLASS_6", 5);
        CLASS_6 = aVar6;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5, aVar6};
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
