package p170I;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: I.h0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2114h0 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC2114h0[] $VALUES;
    public static final EnumC2114h0 Restart;
    public static final EnumC2114h0 Reverse;

    static {
        EnumC2114h0 enumC2114h0 = new EnumC2114h0("Restart", 0);
        Restart = enumC2114h0;
        EnumC2114h0 enumC2114h1 = new EnumC2114h0("Reverse", 1);
        Reverse = enumC2114h1;
        EnumC2114h0[] enumC2114h0Arr = {enumC2114h0, enumC2114h1};
        $VALUES = enumC2114h0Arr;
        $ENTRIES = C17167h0.m21477e(enumC2114h0Arr);
    }

    public EnumC2114h0() {
        throw null;
    }

    public static EnumC2114h0 valueOf(String str) {
        return (EnumC2114h0) Enum.valueOf(EnumC2114h0.class, str);
    }

    public static EnumC2114h0[] values() {
        return (EnumC2114h0[]) $VALUES.clone();
    }
}
