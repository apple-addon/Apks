package H;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: H.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1176m0 {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ EnumC1176m0[] $VALUES;
    public static final EnumC1176m0 PostExit;
    public static final EnumC1176m0 PreEnter;
    public static final EnumC1176m0 Visible;

    static {
        EnumC1176m0 enumC1176m0 = new EnumC1176m0("PreEnter", 0);
        PreEnter = enumC1176m0;
        EnumC1176m0 enumC1176m1 = new EnumC1176m0("Visible", 1);
        Visible = enumC1176m1;
        EnumC1176m0 enumC1176m2 = new EnumC1176m0("PostExit", 2);
        PostExit = enumC1176m2;
        EnumC1176m0[] enumC1176m0Arr = {enumC1176m0, enumC1176m1, enumC1176m2};
        $VALUES = enumC1176m0Arr;
        $ENTRIES = C4609h0.e(enumC1176m0Arr);
    }

    public EnumC1176m0() {
        throw null;
    }

    public static EnumC1176m0 valueOf(String str) {
        return (EnumC1176m0) Enum.valueOf(EnumC1176m0.class, str);
    }

    public static EnumC1176m0[] values() {
        return (EnumC1176m0[]) $VALUES.clone();
    }
}
