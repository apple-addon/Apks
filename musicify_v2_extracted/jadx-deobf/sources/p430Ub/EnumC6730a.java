package p430Ub;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Ub.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC6730a {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC6730a[] $VALUES;
    public static final EnumC6730a REVEAL;
    public static final EnumC6730a SHIMMER;
    public static final EnumC6730a STATIC;

    static {
        EnumC6730a enumC6730a = new EnumC6730a("STATIC", 0);
        STATIC = enumC6730a;
        EnumC6730a enumC6730a2 = new EnumC6730a("SHIMMER", 1);
        SHIMMER = enumC6730a2;
        EnumC6730a enumC6730a3 = new EnumC6730a("REVEAL", 2);
        REVEAL = enumC6730a3;
        EnumC6730a[] enumC6730aArr = {enumC6730a, enumC6730a2, enumC6730a3};
        $VALUES = enumC6730aArr;
        $ENTRIES = C17167h0.m21477e(enumC6730aArr);
    }

    public EnumC6730a() {
        throw null;
    }

    public static EnumC6730a valueOf(String str) {
        return (EnumC6730a) Enum.valueOf(EnumC6730a.class, str);
    }

    public static EnumC6730a[] values() {
        return (EnumC6730a[]) $VALUES.clone();
    }
}
