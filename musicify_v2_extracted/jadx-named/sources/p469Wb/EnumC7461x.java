package p469Wb;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Wb.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC7461x {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC7461x[] $VALUES;
    public static final EnumC7461x Both;
    public static final EnumC7461x FullSwipeOnly;
    public static final EnumC7461x RevealOnly;

    static {
        EnumC7461x enumC7461x = new EnumC7461x("Both", 0);
        Both = enumC7461x;
        EnumC7461x enumC7461x2 = new EnumC7461x("RevealOnly", 1);
        RevealOnly = enumC7461x2;
        EnumC7461x enumC7461x3 = new EnumC7461x("FullSwipeOnly", 2);
        FullSwipeOnly = enumC7461x3;
        EnumC7461x[] enumC7461xArr = {enumC7461x, enumC7461x2, enumC7461x3};
        $VALUES = enumC7461xArr;
        $ENTRIES = C17167h0.m21477e(enumC7461xArr);
    }

    public EnumC7461x() {
        throw null;
    }

    public static EnumC7461x valueOf(String str) {
        return (EnumC7461x) Enum.valueOf(EnumC7461x.class, str);
    }

    public static EnumC7461x[] values() {
        return (EnumC7461x[]) $VALUES.clone();
    }
}
