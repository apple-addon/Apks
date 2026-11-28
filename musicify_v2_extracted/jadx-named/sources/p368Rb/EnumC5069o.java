package p368Rb;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Rb.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC5069o {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC5069o[] $VALUES;
    public static final EnumC5069o HIGH;
    public static final EnumC5069o LOW;
    public static final EnumC5069o MID;

    static {
        EnumC5069o enumC5069o = new EnumC5069o("HIGH", 0);
        HIGH = enumC5069o;
        EnumC5069o enumC5069o2 = new EnumC5069o("MID", 1);
        MID = enumC5069o2;
        EnumC5069o enumC5069o3 = new EnumC5069o("LOW", 2);
        LOW = enumC5069o3;
        EnumC5069o[] enumC5069oArr = {enumC5069o, enumC5069o2, enumC5069o3};
        $VALUES = enumC5069oArr;
        $ENTRIES = C17167h0.m21477e(enumC5069oArr);
    }

    public EnumC5069o() {
        throw null;
    }

    public static EnumC5069o valueOf(String str) {
        return (EnumC5069o) Enum.valueOf(EnumC5069o.class, str);
    }

    public static EnumC5069o[] values() {
        return (EnumC5069o[]) $VALUES.clone();
    }
}
