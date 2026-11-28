package p520Z2;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Z2.E0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC8058E0 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC8058E0[] $VALUES;
    public static final EnumC8058E0 Expand;
    public static final EnumC8058E0 Fixed;
    public static final EnumC8058E0 MatchParent;
    public static final EnumC8058E0 Wrap;

    static {
        EnumC8058E0 enumC8058E0 = new EnumC8058E0("Wrap", 0);
        Wrap = enumC8058E0;
        EnumC8058E0 enumC8058E1 = new EnumC8058E0("Fixed", 1);
        Fixed = enumC8058E1;
        EnumC8058E0 enumC8058E2 = new EnumC8058E0("Expand", 2);
        Expand = enumC8058E2;
        EnumC8058E0 enumC8058E3 = new EnumC8058E0("MatchParent", 3);
        MatchParent = enumC8058E3;
        EnumC8058E0[] enumC8058E0Arr = {enumC8058E0, enumC8058E1, enumC8058E2, enumC8058E3};
        $VALUES = enumC8058E0Arr;
        $ENTRIES = C17167h0.m21477e(enumC8058E0Arr);
    }

    public EnumC8058E0() {
        throw null;
    }

    public static EnumC8058E0 valueOf(String str) {
        return (EnumC8058E0) Enum.valueOf(EnumC8058E0.class, str);
    }

    public static EnumC8058E0[] values() {
        return (EnumC8058E0[]) $VALUES.clone();
    }
}
