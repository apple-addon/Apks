package p295O1;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: O1.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC4300n {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC4300n[] $VALUES;
    public static final EnumC4300n Ltr;
    public static final EnumC4300n Rtl;

    static {
        EnumC4300n enumC4300n = new EnumC4300n("Ltr", 0);
        Ltr = enumC4300n;
        EnumC4300n enumC4300n2 = new EnumC4300n("Rtl", 1);
        Rtl = enumC4300n2;
        EnumC4300n[] enumC4300nArr = {enumC4300n, enumC4300n2};
        $VALUES = enumC4300nArr;
        $ENTRIES = C17167h0.m21477e(enumC4300nArr);
    }

    public EnumC4300n() {
        throw null;
    }

    public static EnumC4300n valueOf(String str) {
        return (EnumC4300n) Enum.valueOf(EnumC4300n.class, str);
    }

    public static EnumC4300n[] values() {
        return (EnumC4300n[]) $VALUES.clone();
    }
}
