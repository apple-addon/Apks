package p233l0;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: l0.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC5304s0 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC5304s0[] $VALUES;
    public static final EnumC5304s0 Deletion;
    public static final EnumC5304s0 Insertion;
    public static final EnumC5304s0 Replacement;
    public static final EnumC5304s0 Untransformed;

    static {
        EnumC5304s0 enumC5304s0 = new EnumC5304s0("Untransformed", 0);
        Untransformed = enumC5304s0;
        EnumC5304s0 enumC5304s1 = new EnumC5304s0("Insertion", 1);
        Insertion = enumC5304s1;
        EnumC5304s0 enumC5304s2 = new EnumC5304s0("Replacement", 2);
        Replacement = enumC5304s2;
        EnumC5304s0 enumC5304s3 = new EnumC5304s0("Deletion", 3);
        Deletion = enumC5304s3;
        EnumC5304s0[] enumC5304s0Arr = {enumC5304s0, enumC5304s1, enumC5304s2, enumC5304s3};
        $VALUES = enumC5304s0Arr;
        $ENTRIES = C4609h0.e(enumC5304s0Arr);
    }

    public EnumC5304s0() {
        throw null;
    }

    public static EnumC5304s0 valueOf(String str) {
        return (EnumC5304s0) Enum.valueOf(EnumC5304s0.class, str);
    }

    public static EnumC5304s0[] values() {
        return (EnumC5304s0[]) $VALUES.clone();
    }
}
