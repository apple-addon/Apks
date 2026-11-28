package Vi;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Vi.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC2614k {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ EnumC2614k[] $VALUES;
    public static final EnumC2614k FORCE_FLEXIBILITY;
    public static final EnumC2614k NOT_NULL;
    public static final EnumC2614k NULLABLE;

    static {
        EnumC2614k enumC2614k = new EnumC2614k("FORCE_FLEXIBILITY", 0);
        FORCE_FLEXIBILITY = enumC2614k;
        EnumC2614k enumC2614k2 = new EnumC2614k("NULLABLE", 1);
        NULLABLE = enumC2614k2;
        EnumC2614k enumC2614k3 = new EnumC2614k("NOT_NULL", 2);
        NOT_NULL = enumC2614k3;
        EnumC2614k[] enumC2614kArr = {enumC2614k, enumC2614k2, enumC2614k3};
        $VALUES = enumC2614kArr;
        $ENTRIES = C4609h0.e(enumC2614kArr);
    }

    public EnumC2614k() {
        throw null;
    }

    public static EnumC2614k valueOf(String str) {
        return (EnumC2614k) Enum.valueOf(EnumC2614k.class, str);
    }

    public static EnumC2614k[] values() {
        return (EnumC2614k[]) $VALUES.clone();
    }
}
