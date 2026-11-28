package gk;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: gk.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC5004b {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ EnumC5004b[] $VALUES;
    public static final EnumC5004b ARRAY_WRAPPED;
    public static final EnumC5004b AUTO_DETECT;
    public static final EnumC5004b WHITESPACE_SEPARATED;

    static {
        EnumC5004b enumC5004b = new EnumC5004b("WHITESPACE_SEPARATED", 0);
        WHITESPACE_SEPARATED = enumC5004b;
        EnumC5004b enumC5004b2 = new EnumC5004b("ARRAY_WRAPPED", 1);
        ARRAY_WRAPPED = enumC5004b2;
        EnumC5004b enumC5004b3 = new EnumC5004b("AUTO_DETECT", 2);
        AUTO_DETECT = enumC5004b3;
        EnumC5004b[] enumC5004bArr = {enumC5004b, enumC5004b2, enumC5004b3};
        $VALUES = enumC5004bArr;
        $ENTRIES = C4609h0.e(enumC5004bArr);
    }

    public EnumC5004b() {
        throw null;
    }

    public static EnumC5004b valueOf(String str) {
        return (EnumC5004b) Enum.valueOf(EnumC5004b.class, str);
    }

    public static EnumC5004b[] values() {
        return (EnumC5004b[]) $VALUES.clone();
    }
}
