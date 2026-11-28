package I;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: I.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1242h0 {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ EnumC1242h0[] $VALUES;
    public static final EnumC1242h0 Restart;
    public static final EnumC1242h0 Reverse;

    static {
        EnumC1242h0 enumC1242h0 = new EnumC1242h0("Restart", 0);
        Restart = enumC1242h0;
        EnumC1242h0 enumC1242h1 = new EnumC1242h0("Reverse", 1);
        Reverse = enumC1242h1;
        EnumC1242h0[] enumC1242h0Arr = {enumC1242h0, enumC1242h1};
        $VALUES = enumC1242h0Arr;
        $ENTRIES = C4609h0.e(enumC1242h0Arr);
    }

    public EnumC1242h0() {
        throw null;
    }

    public static EnumC1242h0 valueOf(String str) {
        return (EnumC1242h0) Enum.valueOf(EnumC1242h0.class, str);
    }

    public static EnumC1242h0[] values() {
        return (EnumC1242h0[]) $VALUES.clone();
    }
}
