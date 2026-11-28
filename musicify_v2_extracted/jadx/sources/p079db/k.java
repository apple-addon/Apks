package p079db;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class k {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ k[] $VALUES;
    public static final k OWN_USER_PROFILE_UPDATE;
    public static final k USER_PROFILE_MATCH_CHECK;

    static {
        k kVar = new k("OWN_USER_PROFILE_UPDATE", 0);
        OWN_USER_PROFILE_UPDATE = kVar;
        k kVar2 = new k("USER_PROFILE_MATCH_CHECK", 1);
        USER_PROFILE_MATCH_CHECK = kVar2;
        k[] kVarArr = {kVar, kVar2};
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
