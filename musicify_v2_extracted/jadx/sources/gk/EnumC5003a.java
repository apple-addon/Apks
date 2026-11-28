package gk;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: gk.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC5003a {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ EnumC5003a[] $VALUES;
    public static final EnumC5003a ALL_JSON_OBJECTS;
    public static final EnumC5003a NONE;
    public static final EnumC5003a POLYMORPHIC;

    static {
        EnumC5003a enumC5003a = new EnumC5003a("NONE", 0);
        NONE = enumC5003a;
        EnumC5003a enumC5003a2 = new EnumC5003a("ALL_JSON_OBJECTS", 1);
        ALL_JSON_OBJECTS = enumC5003a2;
        EnumC5003a enumC5003a3 = new EnumC5003a("POLYMORPHIC", 2);
        POLYMORPHIC = enumC5003a3;
        EnumC5003a[] enumC5003aArr = {enumC5003a, enumC5003a2, enumC5003a3};
        $VALUES = enumC5003aArr;
        $ENTRIES = C4609h0.e(enumC5003aArr);
    }

    public EnumC5003a() {
        throw null;
    }

    public static EnumC5003a valueOf(String str) {
        return (EnumC5003a) Enum.valueOf(EnumC5003a.class, str);
    }

    public static EnumC5003a[] values() {
        return (EnumC5003a[]) $VALUES.clone();
    }
}
