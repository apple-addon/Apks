package p807p0;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: p0.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC21312P {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC21312P[] $VALUES;
    public static final EnumC21312P Left;
    public static final EnumC21312P Middle;
    public static final EnumC21312P Right;

    static {
        EnumC21312P enumC21312P = new EnumC21312P("Left", 0);
        Left = enumC21312P;
        EnumC21312P enumC21312P2 = new EnumC21312P("Middle", 1);
        Middle = enumC21312P2;
        EnumC21312P enumC21312P3 = new EnumC21312P("Right", 2);
        Right = enumC21312P3;
        EnumC21312P[] enumC21312PArr = {enumC21312P, enumC21312P2, enumC21312P3};
        $VALUES = enumC21312PArr;
        $ENTRIES = C17167h0.m21477e(enumC21312PArr);
    }

    public EnumC21312P() {
        throw null;
    }

    public static EnumC21312P valueOf(String str) {
        return (EnumC21312P) Enum.valueOf(EnumC21312P.class, str);
    }

    public static EnumC21312P[] values() {
        return (EnumC21312P[]) $VALUES.clone();
    }
}
