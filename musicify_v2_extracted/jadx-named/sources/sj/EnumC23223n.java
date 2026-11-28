package sj;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: sj.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC23223n {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC23223n[] $VALUES;
    public static final EnumC23223n STABLE;
    public static final EnumC23223n UNSTABLE;

    static {
        EnumC23223n enumC23223n = new EnumC23223n("STABLE", 0);
        STABLE = enumC23223n;
        EnumC23223n enumC23223n2 = new EnumC23223n("UNSTABLE", 1);
        UNSTABLE = enumC23223n2;
        EnumC23223n[] enumC23223nArr = {enumC23223n, enumC23223n2};
        $VALUES = enumC23223nArr;
        $ENTRIES = C17167h0.m21477e(enumC23223nArr);
    }

    public EnumC23223n() {
        throw null;
    }

    public static EnumC23223n valueOf(String str) {
        return (EnumC23223n) Enum.valueOf(EnumC23223n.class, str);
    }

    public static EnumC23223n[] values() {
        return (EnumC23223n[]) $VALUES.clone();
    }
}
