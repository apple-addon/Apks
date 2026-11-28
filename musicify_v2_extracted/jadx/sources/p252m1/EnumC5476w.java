package p252m1;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: m1.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC5476w {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC5476w[] $VALUES;
    public static final EnumC5476w Max;
    public static final EnumC5476w Min;

    static {
        EnumC5476w enumC5476w = new EnumC5476w("Min", 0);
        Min = enumC5476w;
        EnumC5476w enumC5476w2 = new EnumC5476w("Max", 1);
        Max = enumC5476w2;
        EnumC5476w[] enumC5476wArr = {enumC5476w, enumC5476w2};
        $VALUES = enumC5476wArr;
        $ENTRIES = C4609h0.e(enumC5476wArr);
    }

    public EnumC5476w() {
        throw null;
    }

    public static EnumC5476w valueOf(String str) {
        return (EnumC5476w) Enum.valueOf(EnumC5476w.class, str);
    }

    public static EnumC5476w[] values() {
        return (EnumC5476w[]) $VALUES.clone();
    }
}
