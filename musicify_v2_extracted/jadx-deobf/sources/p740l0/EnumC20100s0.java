package p740l0;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: l0.s0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC20100s0 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC20100s0[] $VALUES;
    public static final EnumC20100s0 Deletion;
    public static final EnumC20100s0 Insertion;
    public static final EnumC20100s0 Replacement;
    public static final EnumC20100s0 Untransformed;

    static {
        EnumC20100s0 enumC20100s0 = new EnumC20100s0("Untransformed", 0);
        Untransformed = enumC20100s0;
        EnumC20100s0 enumC20100s1 = new EnumC20100s0("Insertion", 1);
        Insertion = enumC20100s1;
        EnumC20100s0 enumC20100s2 = new EnumC20100s0("Replacement", 2);
        Replacement = enumC20100s2;
        EnumC20100s0 enumC20100s3 = new EnumC20100s0("Deletion", 3);
        Deletion = enumC20100s3;
        EnumC20100s0[] enumC20100s0Arr = {enumC20100s0, enumC20100s1, enumC20100s2, enumC20100s3};
        $VALUES = enumC20100s0Arr;
        $ENTRIES = C17167h0.m21477e(enumC20100s0Arr);
    }

    public EnumC20100s0() {
        throw null;
    }

    public static EnumC20100s0 valueOf(String str) {
        return (EnumC20100s0) Enum.valueOf(EnumC20100s0.class, str);
    }

    public static EnumC20100s0[] values() {
        return (EnumC20100s0[]) $VALUES.clone();
    }
}
