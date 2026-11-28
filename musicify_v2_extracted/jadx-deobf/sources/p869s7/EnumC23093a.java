package p869s7;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: s7.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC23093a {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC23093a[] $VALUES;
    public static final EnumC23093a Overlay;
    public static final EnumC23093a Stacked;

    static {
        EnumC23093a enumC23093a = new EnumC23093a("Stacked", 0);
        Stacked = enumC23093a;
        EnumC23093a enumC23093a2 = new EnumC23093a("Overlay", 1);
        Overlay = enumC23093a2;
        EnumC23093a[] enumC23093aArr = {enumC23093a, enumC23093a2};
        $VALUES = enumC23093aArr;
        $ENTRIES = C17167h0.m21477e(enumC23093aArr);
    }

    public EnumC23093a() {
        throw null;
    }

    public static EnumC23093a valueOf(String str) {
        return (EnumC23093a) Enum.valueOf(EnumC23093a.class, str);
    }

    public static EnumC23093a[] values() {
        return (EnumC23093a[]) $VALUES.clone();
    }
}
