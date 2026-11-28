package S;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: S.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2098w0 {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ EnumC2098w0[] $VALUES;
    public static final EnumC2098w0 Horizontal;
    public static final EnumC2098w0 Vertical;

    static {
        EnumC2098w0 enumC2098w0 = new EnumC2098w0("Horizontal", 0);
        Horizontal = enumC2098w0;
        EnumC2098w0 enumC2098w1 = new EnumC2098w0("Vertical", 1);
        Vertical = enumC2098w1;
        EnumC2098w0[] enumC2098w0Arr = {enumC2098w0, enumC2098w1};
        $VALUES = enumC2098w0Arr;
        $ENTRIES = C4609h0.e(enumC2098w0Arr);
    }

    public EnumC2098w0() {
        throw null;
    }

    public static EnumC2098w0 valueOf(String str) {
        return (EnumC2098w0) Enum.valueOf(EnumC2098w0.class, str);
    }

    public static EnumC2098w0[] values() {
        return (EnumC2098w0[]) $VALUES.clone();
    }
}
