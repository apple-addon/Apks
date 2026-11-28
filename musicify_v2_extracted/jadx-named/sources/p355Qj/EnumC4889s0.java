package p355Qj;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Qj.s0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC4889s0 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC4889s0[] $VALUES;
    public static final EnumC4889s0 START;
    public static final EnumC4889s0 STOP;
    public static final EnumC4889s0 STOP_AND_RESET_REPLAY_CACHE;

    static {
        EnumC4889s0 enumC4889s0 = new EnumC4889s0("START", 0);
        START = enumC4889s0;
        EnumC4889s0 enumC4889s1 = new EnumC4889s0("STOP", 1);
        STOP = enumC4889s1;
        EnumC4889s0 enumC4889s2 = new EnumC4889s0("STOP_AND_RESET_REPLAY_CACHE", 2);
        STOP_AND_RESET_REPLAY_CACHE = enumC4889s2;
        EnumC4889s0[] enumC4889s0Arr = {enumC4889s0, enumC4889s1, enumC4889s2};
        $VALUES = enumC4889s0Arr;
        $ENTRIES = C17167h0.m21477e(enumC4889s0Arr);
    }

    public EnumC4889s0() {
        throw null;
    }

    public static EnumC4889s0 valueOf(String str) {
        return (EnumC4889s0) Enum.valueOf(EnumC4889s0.class, str);
    }

    public static EnumC4889s0[] values() {
        return (EnumC4889s0[]) $VALUES.clone();
    }
}
