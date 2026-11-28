package p429Ua;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Ua.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC6708e {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC6708e[] $VALUES;
    public static final EnumC6708e FULL;
    public static final EnumC6708e REDUCED;
    public static final EnumC6708e STATIC;

    static {
        EnumC6708e enumC6708e = new EnumC6708e("FULL", 0);
        FULL = enumC6708e;
        EnumC6708e enumC6708e2 = new EnumC6708e("REDUCED", 1);
        REDUCED = enumC6708e2;
        EnumC6708e enumC6708e3 = new EnumC6708e("STATIC", 2);
        STATIC = enumC6708e3;
        EnumC6708e[] enumC6708eArr = {enumC6708e, enumC6708e2, enumC6708e3};
        $VALUES = enumC6708eArr;
        $ENTRIES = C17167h0.m21477e(enumC6708eArr);
    }

    public EnumC6708e() {
        throw null;
    }

    public static EnumC6708e valueOf(String str) {
        return (EnumC6708e) Enum.valueOf(EnumC6708e.class, str);
    }

    public static EnumC6708e[] values() {
        return (EnumC6708e[]) $VALUES.clone();
    }
}
