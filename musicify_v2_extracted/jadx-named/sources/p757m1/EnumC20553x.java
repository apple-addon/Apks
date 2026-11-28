package p757m1;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: m1.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC20553x {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC20553x[] $VALUES;
    public static final EnumC20553x Height;
    public static final EnumC20553x Width;

    static {
        EnumC20553x enumC20553x = new EnumC20553x("Width", 0);
        Width = enumC20553x;
        EnumC20553x enumC20553x2 = new EnumC20553x("Height", 1);
        Height = enumC20553x2;
        EnumC20553x[] enumC20553xArr = {enumC20553x, enumC20553x2};
        $VALUES = enumC20553xArr;
        $ENTRIES = C17167h0.m21477e(enumC20553xArr);
    }

    public EnumC20553x() {
        throw null;
    }

    public static EnumC20553x valueOf(String str) {
        return (EnumC20553x) Enum.valueOf(EnumC20553x.class, str);
    }

    public static EnumC20553x[] values() {
        return (EnumC20553x[]) $VALUES.clone();
    }
}
