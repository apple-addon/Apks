package Sb;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Sb.u3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC2295u3 {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ EnumC2295u3[] $VALUES;
    public static final EnumC2295u3 Filled;
    public static final EnumC2295u3 OutlinedKey;
    public static final EnumC2295u3 OutlinedSecondary;

    static {
        EnumC2295u3 enumC2295u3 = new EnumC2295u3("Filled", 0);
        Filled = enumC2295u3;
        EnumC2295u3 enumC2295u4 = new EnumC2295u3("OutlinedKey", 1);
        OutlinedKey = enumC2295u4;
        EnumC2295u3 enumC2295u5 = new EnumC2295u3("OutlinedSecondary", 2);
        OutlinedSecondary = enumC2295u5;
        EnumC2295u3[] enumC2295u3Arr = {enumC2295u3, enumC2295u4, enumC2295u5};
        $VALUES = enumC2295u3Arr;
        $ENTRIES = C4609h0.e(enumC2295u3Arr);
    }

    public EnumC2295u3() {
        throw null;
    }

    public static EnumC2295u3 valueOf(String str) {
        return (EnumC2295u3) Enum.valueOf(EnumC2295u3.class, str);
    }

    public static EnumC2295u3[] values() {
        return (EnumC2295u3[]) $VALUES.clone();
    }
}
