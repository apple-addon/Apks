package Qj;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s0 {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ s0[] $VALUES;
    public static final s0 START;
    public static final s0 STOP;
    public static final s0 STOP_AND_RESET_REPLAY_CACHE;

    static {
        s0 s0Var = new s0("START", 0);
        START = s0Var;
        s0 s0Var2 = new s0("STOP", 1);
        STOP = s0Var2;
        s0 s0Var3 = new s0("STOP_AND_RESET_REPLAY_CACHE", 2);
        STOP_AND_RESET_REPLAY_CACHE = s0Var3;
        s0[] s0VarArr = {s0Var, s0Var2, s0Var3};
        $VALUES = s0VarArr;
        $ENTRIES = C4609h0.e(s0VarArr);
    }

    public s0() {
        throw null;
    }

    public static s0 valueOf(String str) {
        return (s0) Enum.valueOf(s0.class, str);
    }

    public static s0[] values() {
        return (s0[]) $VALUES.clone();
    }
}
