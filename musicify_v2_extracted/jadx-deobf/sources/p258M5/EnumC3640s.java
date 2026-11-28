package p258M5;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: M5.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3640s {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC3640s[] $VALUES;
    public static final EnumC3640s CONNECTED;
    public static final EnumC3640s METERED;
    public static final EnumC3640s NOT_REQUIRED;
    public static final EnumC3640s NOT_ROAMING;
    public static final EnumC3640s TEMPORARILY_UNMETERED;
    public static final EnumC3640s UNMETERED;

    static {
        EnumC3640s enumC3640s = new EnumC3640s("NOT_REQUIRED", 0);
        NOT_REQUIRED = enumC3640s;
        EnumC3640s enumC3640s2 = new EnumC3640s("CONNECTED", 1);
        CONNECTED = enumC3640s2;
        EnumC3640s enumC3640s3 = new EnumC3640s("UNMETERED", 2);
        UNMETERED = enumC3640s3;
        EnumC3640s enumC3640s4 = new EnumC3640s("NOT_ROAMING", 3);
        NOT_ROAMING = enumC3640s4;
        EnumC3640s enumC3640s5 = new EnumC3640s("METERED", 4);
        METERED = enumC3640s5;
        EnumC3640s enumC3640s6 = new EnumC3640s("TEMPORARILY_UNMETERED", 5);
        TEMPORARILY_UNMETERED = enumC3640s6;
        EnumC3640s[] enumC3640sArr = {enumC3640s, enumC3640s2, enumC3640s3, enumC3640s4, enumC3640s5, enumC3640s6};
        $VALUES = enumC3640sArr;
        $ENTRIES = C17167h0.m21477e(enumC3640sArr);
    }

    public EnumC3640s() {
        throw null;
    }

    public static EnumC3640s valueOf(String str) {
        return (EnumC3640s) Enum.valueOf(EnumC3640s.class, str);
    }

    public static EnumC3640s[] values() {
        return (EnumC3640s[]) $VALUES.clone();
    }
}
