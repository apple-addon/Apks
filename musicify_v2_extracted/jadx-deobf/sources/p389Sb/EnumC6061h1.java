package p389Sb;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Sb.h1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC6061h1 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC6061h1[] $VALUES;
    public static final EnumC6061h1 FAIL_RETRY_SUGGESTED;
    public static final EnumC6061h1 NETWORK_FAIL;

    static {
        EnumC6061h1 enumC6061h1 = new EnumC6061h1("NETWORK_FAIL", 0);
        NETWORK_FAIL = enumC6061h1;
        EnumC6061h1 enumC6061h2 = new EnumC6061h1("FAIL_RETRY_SUGGESTED", 1);
        FAIL_RETRY_SUGGESTED = enumC6061h2;
        EnumC6061h1[] enumC6061h1Arr = {enumC6061h1, enumC6061h2};
        $VALUES = enumC6061h1Arr;
        $ENTRIES = C17167h0.m21477e(enumC6061h1Arr);
    }

    public EnumC6061h1() {
        throw null;
    }

    public static EnumC6061h1 valueOf(String str) {
        return (EnumC6061h1) Enum.valueOf(EnumC6061h1.class, str);
    }

    public static EnumC6061h1[] values() {
        return (EnumC6061h1[]) $VALUES.clone();
    }
}
