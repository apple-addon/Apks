package p941x0;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: x0.H0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC24779H0 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC24779H0[] $VALUES;
    public static final EnumC24779H0 Filled;
    public static final EnumC24779H0 Outlined;

    static {
        EnumC24779H0 enumC24779H0 = new EnumC24779H0("Filled", 0);
        Filled = enumC24779H0;
        EnumC24779H0 enumC24779H1 = new EnumC24779H0("Outlined", 1);
        Outlined = enumC24779H1;
        EnumC24779H0[] enumC24779H0Arr = {enumC24779H0, enumC24779H1};
        $VALUES = enumC24779H0Arr;
        $ENTRIES = C17167h0.m21477e(enumC24779H0Arr);
    }

    public EnumC24779H0() {
        throw null;
    }

    public static EnumC24779H0 valueOf(String str) {
        return (EnumC24779H0) Enum.valueOf(EnumC24779H0.class, str);
    }

    public static EnumC24779H0[] values() {
        return (EnumC24779H0[]) $VALUES.clone();
    }
}
