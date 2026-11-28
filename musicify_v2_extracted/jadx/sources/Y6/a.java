package Y6;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    public static final a APPLE_SUBSCRIBE;
    public static final a CARRIER_CHECK;
    public static final a GOOGLE_SUBSCRIBE;
    public static final a NAVIGATE;
    public static final a OPEN_EXTERNAL_LINK;
    public static final a PLAY;
    public static final a REFRESH;
    public static final a SHARE;

    static {
        a aVar = new a("NAVIGATE", 0);
        NAVIGATE = aVar;
        a aVar2 = new a("OPEN_EXTERNAL_LINK", 1);
        OPEN_EXTERNAL_LINK = aVar2;
        a aVar3 = new a("PLAY", 2);
        PLAY = aVar3;
        a aVar4 = new a("REFRESH", 3);
        REFRESH = aVar4;
        a aVar5 = new a("SHARE", 4);
        SHARE = aVar5;
        a aVar6 = new a("CARRIER_CHECK", 5);
        CARRIER_CHECK = aVar6;
        a aVar7 = new a("APPLE_SUBSCRIBE", 6);
        APPLE_SUBSCRIBE = aVar7;
        a aVar8 = new a("GOOGLE_SUBSCRIBE", 7);
        GOOGLE_SUBSCRIBE = aVar8;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8};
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
