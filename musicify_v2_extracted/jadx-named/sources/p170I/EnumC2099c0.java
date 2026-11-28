package p170I;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: I.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2099c0 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC2099c0[] $VALUES;
    public static final EnumC2099c0 Default;
    public static final EnumC2099c0 PreventUserInput;
    public static final EnumC2099c0 UserInput;

    static {
        EnumC2099c0 enumC2099c0 = new EnumC2099c0("Default", 0);
        Default = enumC2099c0;
        EnumC2099c0 enumC2099c1 = new EnumC2099c0("UserInput", 1);
        UserInput = enumC2099c1;
        EnumC2099c0 enumC2099c2 = new EnumC2099c0("PreventUserInput", 2);
        PreventUserInput = enumC2099c2;
        EnumC2099c0[] enumC2099c0Arr = {enumC2099c0, enumC2099c1, enumC2099c2};
        $VALUES = enumC2099c0Arr;
        $ENTRIES = C17167h0.m21477e(enumC2099c0Arr);
    }

    public EnumC2099c0() {
        throw null;
    }

    public static EnumC2099c0 valueOf(String str) {
        return (EnumC2099c0) Enum.valueOf(EnumC2099c0.class, str);
    }

    public static EnumC2099c0[] values() {
        return (EnumC2099c0[]) $VALUES.clone();
    }
}
