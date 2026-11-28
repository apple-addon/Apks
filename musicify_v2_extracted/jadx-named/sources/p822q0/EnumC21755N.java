package p822q0;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: q0.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC21755N {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC21755N[] $VALUES;
    public static final EnumC21755N Closed;
    public static final EnumC21755N Open;

    static {
        EnumC21755N enumC21755N = new EnumC21755N("Closed", 0);
        Closed = enumC21755N;
        EnumC21755N enumC21755N2 = new EnumC21755N("Open", 1);
        Open = enumC21755N2;
        EnumC21755N[] enumC21755NArr = {enumC21755N, enumC21755N2};
        $VALUES = enumC21755NArr;
        $ENTRIES = C17167h0.m21477e(enumC21755NArr);
    }

    public EnumC21755N() {
        throw null;
    }

    public static EnumC21755N valueOf(String str) {
        return (EnumC21755N) Enum.valueOf(EnumC21755N.class, str);
    }

    public static EnumC21755N[] values() {
        return (EnumC21755N[]) $VALUES.clone();
    }
}
