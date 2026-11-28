package p602db;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: db.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC18085k {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC18085k[] $VALUES;
    public static final EnumC18085k OWN_USER_PROFILE_UPDATE;
    public static final EnumC18085k USER_PROFILE_MATCH_CHECK;

    static {
        EnumC18085k enumC18085k = new EnumC18085k("OWN_USER_PROFILE_UPDATE", 0);
        OWN_USER_PROFILE_UPDATE = enumC18085k;
        EnumC18085k enumC18085k2 = new EnumC18085k("USER_PROFILE_MATCH_CHECK", 1);
        USER_PROFILE_MATCH_CHECK = enumC18085k2;
        EnumC18085k[] enumC18085kArr = {enumC18085k, enumC18085k2};
        $VALUES = enumC18085kArr;
        $ENTRIES = C17167h0.m21477e(enumC18085kArr);
    }

    public EnumC18085k() {
        throw null;
    }

    public static EnumC18085k valueOf(String str) {
        return (EnumC18085k) Enum.valueOf(EnumC18085k.class, str);
    }

    public static EnumC18085k[] values() {
        return (EnumC18085k[]) $VALUES.clone();
    }
}
