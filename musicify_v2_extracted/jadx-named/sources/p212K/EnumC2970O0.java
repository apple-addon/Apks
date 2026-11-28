package p212K;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: K.O0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2970O0 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC2970O0[] $VALUES;
    public static final EnumC2970O0 Default;
    public static final EnumC2970O0 PreventUserInput;
    public static final EnumC2970O0 UserInput;

    static {
        EnumC2970O0 enumC2970O0 = new EnumC2970O0("Default", 0);
        Default = enumC2970O0;
        EnumC2970O0 enumC2970O1 = new EnumC2970O0("UserInput", 1);
        UserInput = enumC2970O1;
        EnumC2970O0 enumC2970O2 = new EnumC2970O0("PreventUserInput", 2);
        PreventUserInput = enumC2970O2;
        EnumC2970O0[] enumC2970O0Arr = {enumC2970O0, enumC2970O1, enumC2970O2};
        $VALUES = enumC2970O0Arr;
        $ENTRIES = C17167h0.m21477e(enumC2970O0Arr);
    }

    public EnumC2970O0() {
        throw null;
    }

    public static EnumC2970O0 valueOf(String str) {
        return (EnumC2970O0) Enum.valueOf(EnumC2970O0.class, str);
    }

    public static EnumC2970O0[] values() {
        return (EnumC2970O0[]) $VALUES.clone();
    }
}
