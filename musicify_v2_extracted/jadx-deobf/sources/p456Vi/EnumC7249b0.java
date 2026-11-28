package p456Vi;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Vi.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC7249b0 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC7249b0[] $VALUES;
    public static final EnumC7249b0 FLEXIBLE_LOWER;
    public static final EnumC7249b0 FLEXIBLE_UPPER;
    public static final EnumC7249b0 INFLEXIBLE;

    static {
        EnumC7249b0 enumC7249b0 = new EnumC7249b0("FLEXIBLE_LOWER", 0);
        FLEXIBLE_LOWER = enumC7249b0;
        EnumC7249b0 enumC7249b1 = new EnumC7249b0("FLEXIBLE_UPPER", 1);
        FLEXIBLE_UPPER = enumC7249b1;
        EnumC7249b0 enumC7249b2 = new EnumC7249b0("INFLEXIBLE", 2);
        INFLEXIBLE = enumC7249b2;
        EnumC7249b0[] enumC7249b0Arr = {enumC7249b0, enumC7249b1, enumC7249b2};
        $VALUES = enumC7249b0Arr;
        $ENTRIES = C17167h0.m21477e(enumC7249b0Arr);
    }

    public EnumC7249b0() {
        throw null;
    }

    public static EnumC7249b0 valueOf(String str) {
        return (EnumC7249b0) Enum.valueOf(EnumC7249b0.class, str);
    }

    public static EnumC7249b0[] values() {
        return (EnumC7249b0[]) $VALUES.clone();
    }
}
