package p258M5;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: M5.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3622a {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC3622a[] $VALUES;
    public static final EnumC3622a EXPONENTIAL;
    public static final EnumC3622a LINEAR;

    static {
        EnumC3622a enumC3622a = new EnumC3622a("EXPONENTIAL", 0);
        EXPONENTIAL = enumC3622a;
        EnumC3622a enumC3622a2 = new EnumC3622a("LINEAR", 1);
        LINEAR = enumC3622a2;
        EnumC3622a[] enumC3622aArr = {enumC3622a, enumC3622a2};
        $VALUES = enumC3622aArr;
        $ENTRIES = C17167h0.m21477e(enumC3622aArr);
    }

    public EnumC3622a() {
        throw null;
    }

    public static EnumC3622a valueOf(String str) {
        return (EnumC3622a) Enum.valueOf(EnumC3622a.class, str);
    }

    public static EnumC3622a[] values() {
        return (EnumC3622a[]) $VALUES.clone();
    }
}
