package p786o1;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: o1.K0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC20969K0 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC20969K0[] $VALUES;
    public static final EnumC20969K0 CancelTraversal;
    public static final EnumC20969K0 ContinueTraversal;
    public static final EnumC20969K0 SkipSubtreeAndContinueTraversal;

    static {
        EnumC20969K0 enumC20969K0 = new EnumC20969K0("ContinueTraversal", 0);
        ContinueTraversal = enumC20969K0;
        EnumC20969K0 enumC20969K1 = new EnumC20969K0("SkipSubtreeAndContinueTraversal", 1);
        SkipSubtreeAndContinueTraversal = enumC20969K1;
        EnumC20969K0 enumC20969K2 = new EnumC20969K0("CancelTraversal", 2);
        CancelTraversal = enumC20969K2;
        EnumC20969K0[] enumC20969K0Arr = {enumC20969K0, enumC20969K1, enumC20969K2};
        $VALUES = enumC20969K0Arr;
        $ENTRIES = C17167h0.m21477e(enumC20969K0Arr);
    }

    public EnumC20969K0() {
        throw null;
    }

    public static EnumC20969K0 valueOf(String str) {
        return (EnumC20969K0) Enum.valueOf(EnumC20969K0.class, str);
    }

    public static EnumC20969K0[] values() {
        return (EnumC20969K0[]) $VALUES.clone();
    }
}
