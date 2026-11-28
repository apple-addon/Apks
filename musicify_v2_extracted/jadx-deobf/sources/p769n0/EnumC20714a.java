package p769n0;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: n0.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC20714a {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC20714a[] $VALUES;
    public static final EnumC20714a End;
    public static final EnumC20714a Inner;
    public static final EnumC20714a NotByUser;
    public static final EnumC20714a Start;

    static {
        EnumC20714a enumC20714a = new EnumC20714a("Start", 0);
        Start = enumC20714a;
        EnumC20714a enumC20714a2 = new EnumC20714a("End", 1);
        End = enumC20714a2;
        EnumC20714a enumC20714a3 = new EnumC20714a("Inner", 2);
        Inner = enumC20714a3;
        EnumC20714a enumC20714a4 = new EnumC20714a("NotByUser", 3);
        NotByUser = enumC20714a4;
        EnumC20714a[] enumC20714aArr = {enumC20714a, enumC20714a2, enumC20714a3, enumC20714a4};
        $VALUES = enumC20714aArr;
        $ENTRIES = C17167h0.m21477e(enumC20714aArr);
    }

    public EnumC20714a() {
        throw null;
    }

    public static EnumC20714a valueOf(String str) {
        return (EnumC20714a) Enum.valueOf(EnumC20714a.class, str);
    }

    public static EnumC20714a[] values() {
        return (EnumC20714a[]) $VALUES.clone();
    }
}
