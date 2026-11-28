package M5;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ s[] $VALUES;
    public static final s CONNECTED;
    public static final s METERED;
    public static final s NOT_REQUIRED;
    public static final s NOT_ROAMING;
    public static final s TEMPORARILY_UNMETERED;
    public static final s UNMETERED;

    static {
        s sVar = new s("NOT_REQUIRED", 0);
        NOT_REQUIRED = sVar;
        s sVar2 = new s("CONNECTED", 1);
        CONNECTED = sVar2;
        s sVar3 = new s("UNMETERED", 2);
        UNMETERED = sVar3;
        s sVar4 = new s("NOT_ROAMING", 3);
        NOT_ROAMING = sVar4;
        s sVar5 = new s("METERED", 4);
        METERED = sVar5;
        s sVar6 = new s("TEMPORARILY_UNMETERED", 5);
        TEMPORARILY_UNMETERED = sVar6;
        s[] sVarArr = {sVar, sVar2, sVar3, sVar4, sVar5, sVar6};
        $VALUES = sVarArr;
        $ENTRIES = C4609h0.e(sVarArr);
    }

    public s() {
        throw null;
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) $VALUES.clone();
    }
}
