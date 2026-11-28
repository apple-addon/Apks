package K;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O0 {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ O0[] $VALUES;
    public static final O0 Default;
    public static final O0 PreventUserInput;
    public static final O0 UserInput;

    static {
        O0 o10 = new O0("Default", 0);
        Default = o10;
        O0 o11 = new O0("UserInput", 1);
        UserInput = o11;
        O0 o12 = new O0("PreventUserInput", 2);
        PreventUserInput = o12;
        O0[] o0Arr = {o10, o11, o12};
        $VALUES = o0Arr;
        $ENTRIES = C4609h0.e(o0Arr);
    }

    public O0() {
        throw null;
    }

    public static O0 valueOf(String str) {
        return (O0) Enum.valueOf(O0.class, str);
    }

    public static O0[] values() {
        return (O0[]) $VALUES.clone();
    }
}
