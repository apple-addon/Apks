package M5;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: M5.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1641a {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ EnumC1641a[] $VALUES;
    public static final EnumC1641a EXPONENTIAL;
    public static final EnumC1641a LINEAR;

    static {
        EnumC1641a enumC1641a = new EnumC1641a("EXPONENTIAL", 0);
        EXPONENTIAL = enumC1641a;
        EnumC1641a enumC1641a2 = new EnumC1641a("LINEAR", 1);
        LINEAR = enumC1641a2;
        EnumC1641a[] enumC1641aArr = {enumC1641a, enumC1641a2};
        $VALUES = enumC1641aArr;
        $ENTRIES = C4609h0.e(enumC1641aArr);
    }

    public EnumC1641a() {
        throw null;
    }

    public static EnumC1641a valueOf(String str) {
        return (EnumC1641a) Enum.valueOf(EnumC1641a.class, str);
    }

    public static EnumC1641a[] values() {
        return (EnumC1641a[]) $VALUES.clone();
    }
}
