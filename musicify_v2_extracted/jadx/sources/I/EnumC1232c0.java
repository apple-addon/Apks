package I;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: I.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1232c0 {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ EnumC1232c0[] $VALUES;
    public static final EnumC1232c0 Default;
    public static final EnumC1232c0 PreventUserInput;
    public static final EnumC1232c0 UserInput;

    static {
        EnumC1232c0 enumC1232c0 = new EnumC1232c0("Default", 0);
        Default = enumC1232c0;
        EnumC1232c0 enumC1232c1 = new EnumC1232c0("UserInput", 1);
        UserInput = enumC1232c1;
        EnumC1232c0 enumC1232c2 = new EnumC1232c0("PreventUserInput", 2);
        PreventUserInput = enumC1232c2;
        EnumC1232c0[] enumC1232c0Arr = {enumC1232c0, enumC1232c1, enumC1232c2};
        $VALUES = enumC1232c0Arr;
        $ENTRIES = C4609h0.e(enumC1232c0Arr);
    }

    public EnumC1232c0() {
        throw null;
    }

    public static EnumC1232c0 valueOf(String str) {
        return (EnumC1232c0) Enum.valueOf(EnumC1232c0.class, str);
    }

    public static EnumC1232c0[] values() {
        return (EnumC1232c0[]) $VALUES.clone();
    }
}
