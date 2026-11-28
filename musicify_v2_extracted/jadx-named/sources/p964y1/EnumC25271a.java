package p964y1;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: y1.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC25271a {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC25271a[] $VALUES;
    public static final EnumC25271a Indeterminate;
    public static final EnumC25271a Off;

    /* JADX INFO: renamed from: On */
    public static final EnumC25271a f86678On;

    static {
        EnumC25271a enumC25271a = new EnumC25271a("On", 0);
        f86678On = enumC25271a;
        EnumC25271a enumC25271a2 = new EnumC25271a("Off", 1);
        Off = enumC25271a2;
        EnumC25271a enumC25271a3 = new EnumC25271a("Indeterminate", 2);
        Indeterminate = enumC25271a3;
        EnumC25271a[] enumC25271aArr = {enumC25271a, enumC25271a2, enumC25271a3};
        $VALUES = enumC25271aArr;
        $ENTRIES = C17167h0.m21477e(enumC25271aArr);
    }

    public EnumC25271a() {
        throw null;
    }

    public static EnumC25271a valueOf(String str) {
        return (EnumC25271a) Enum.valueOf(EnumC25271a.class, str);
    }

    public static EnumC25271a[] values() {
        return (EnumC25271a[]) $VALUES.clone();
    }
}
