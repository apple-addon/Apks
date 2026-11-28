package p252m1;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: m1.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC5478x {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC5478x[] $VALUES;
    public static final EnumC5478x Height;
    public static final EnumC5478x Width;

    static {
        EnumC5478x enumC5478x = new EnumC5478x("Width", 0);
        Width = enumC5478x;
        EnumC5478x enumC5478x2 = new EnumC5478x("Height", 1);
        Height = enumC5478x2;
        EnumC5478x[] enumC5478xArr = {enumC5478x, enumC5478x2};
        $VALUES = enumC5478xArr;
        $ENTRIES = C4609h0.e(enumC5478xArr);
    }

    public EnumC5478x() {
        throw null;
    }

    public static EnumC5478x valueOf(String str) {
        return (EnumC5478x) Enum.valueOf(EnumC5478x.class, str);
    }

    public static EnumC5478x[] values() {
        return (EnumC5478x[]) $VALUES.clone();
    }
}
