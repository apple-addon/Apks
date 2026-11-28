package p150H;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: H.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1818m0 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC1818m0[] $VALUES;
    public static final EnumC1818m0 PostExit;
    public static final EnumC1818m0 PreEnter;
    public static final EnumC1818m0 Visible;

    static {
        EnumC1818m0 enumC1818m0 = new EnumC1818m0("PreEnter", 0);
        PreEnter = enumC1818m0;
        EnumC1818m0 enumC1818m1 = new EnumC1818m0("Visible", 1);
        Visible = enumC1818m1;
        EnumC1818m0 enumC1818m2 = new EnumC1818m0("PostExit", 2);
        PostExit = enumC1818m2;
        EnumC1818m0[] enumC1818m0Arr = {enumC1818m0, enumC1818m1, enumC1818m2};
        $VALUES = enumC1818m0Arr;
        $ENTRIES = C17167h0.m21477e(enumC1818m0Arr);
    }

    public EnumC1818m0() {
        throw null;
    }

    public static EnumC1818m0 valueOf(String str) {
        return (EnumC1818m0) Enum.valueOf(EnumC1818m0.class, str);
    }

    public static EnumC1818m0[] values() {
        return (EnumC1818m0[]) $VALUES.clone();
    }
}
