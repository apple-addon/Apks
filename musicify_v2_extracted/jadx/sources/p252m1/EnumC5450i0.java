package p252m1;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: m1.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC5450i0 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC5450i0[] $VALUES;
    public static final EnumC5450i0 Height;
    public static final EnumC5450i0 Width;

    static {
        EnumC5450i0 enumC5450i0 = new EnumC5450i0("Width", 0);
        Width = enumC5450i0;
        EnumC5450i0 enumC5450i1 = new EnumC5450i0("Height", 1);
        Height = enumC5450i1;
        EnumC5450i0[] enumC5450i0Arr = {enumC5450i0, enumC5450i1};
        $VALUES = enumC5450i0Arr;
        $ENTRIES = C4609h0.e(enumC5450i0Arr);
    }

    public EnumC5450i0() {
        throw null;
    }

    public static EnumC5450i0 valueOf(String str) {
        return (EnumC5450i0) Enum.valueOf(EnumC5450i0.class, str);
    }

    public static EnumC5450i0[] values() {
        return (EnumC5450i0[]) $VALUES.clone();
    }
}
