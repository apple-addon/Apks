package p378s7;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: s7.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC6282a {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC6282a[] $VALUES;
    public static final EnumC6282a Overlay;
    public static final EnumC6282a Stacked;

    static {
        EnumC6282a enumC6282a = new EnumC6282a("Stacked", 0);
        Stacked = enumC6282a;
        EnumC6282a enumC6282a2 = new EnumC6282a("Overlay", 1);
        Overlay = enumC6282a2;
        EnumC6282a[] enumC6282aArr = {enumC6282a, enumC6282a2};
        $VALUES = enumC6282aArr;
        $ENTRIES = C4609h0.e(enumC6282aArr);
    }

    public EnumC6282a() {
        throw null;
    }

    public static EnumC6282a valueOf(String str) {
        return (EnumC6282a) Enum.valueOf(EnumC6282a.class, str);
    }

    public static EnumC6282a[] values() {
        return (EnumC6282a[]) $VALUES.clone();
    }
}
