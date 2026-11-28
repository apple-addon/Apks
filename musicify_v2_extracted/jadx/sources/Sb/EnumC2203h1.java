package Sb;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Sb.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC2203h1 {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ EnumC2203h1[] $VALUES;
    public static final EnumC2203h1 FAIL_RETRY_SUGGESTED;
    public static final EnumC2203h1 NETWORK_FAIL;

    static {
        EnumC2203h1 enumC2203h1 = new EnumC2203h1("NETWORK_FAIL", 0);
        NETWORK_FAIL = enumC2203h1;
        EnumC2203h1 enumC2203h2 = new EnumC2203h1("FAIL_RETRY_SUGGESTED", 1);
        FAIL_RETRY_SUGGESTED = enumC2203h2;
        EnumC2203h1[] enumC2203h1Arr = {enumC2203h1, enumC2203h2};
        $VALUES = enumC2203h1Arr;
        $ENTRIES = C4609h0.e(enumC2203h1Arr);
    }

    public EnumC2203h1() {
        throw null;
    }

    public static EnumC2203h1 valueOf(String str) {
        return (EnumC2203h1) Enum.valueOf(EnumC2203h1.class, str);
    }

    public static EnumC2203h1[] values() {
        return (EnumC2203h1[]) $VALUES.clone();
    }
}
