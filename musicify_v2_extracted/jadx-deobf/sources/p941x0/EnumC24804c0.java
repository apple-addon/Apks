package p941x0;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: x0.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC24804c0 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC24804c0[] $VALUES;
    public static final EnumC24804c0 Focused;
    public static final EnumC24804c0 UnfocusedEmpty;
    public static final EnumC24804c0 UnfocusedNotEmpty;

    static {
        EnumC24804c0 enumC24804c0 = new EnumC24804c0("Focused", 0);
        Focused = enumC24804c0;
        EnumC24804c0 enumC24804c1 = new EnumC24804c0("UnfocusedEmpty", 1);
        UnfocusedEmpty = enumC24804c1;
        EnumC24804c0 enumC24804c2 = new EnumC24804c0("UnfocusedNotEmpty", 2);
        UnfocusedNotEmpty = enumC24804c2;
        EnumC24804c0[] enumC24804c0Arr = {enumC24804c0, enumC24804c1, enumC24804c2};
        $VALUES = enumC24804c0Arr;
        $ENTRIES = C17167h0.m21477e(enumC24804c0Arr);
    }

    public EnumC24804c0() {
        throw null;
    }

    public static EnumC24804c0 valueOf(String str) {
        return (EnumC24804c0) Enum.valueOf(EnumC24804c0.class, str);
    }

    public static EnumC24804c0[] values() {
        return (EnumC24804c0[]) $VALUES.clone();
    }
}
