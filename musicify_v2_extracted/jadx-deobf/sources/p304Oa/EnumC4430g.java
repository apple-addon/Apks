package p304Oa;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Oa.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC4430g {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC4430g[] $VALUES;
    public static final EnumC4430g CELLULAR;
    public static final EnumC4430g UNKNOWN;
    public static final EnumC4430g WIFI;
    public static final EnumC4430g WIRED;

    static {
        EnumC4430g enumC4430g = new EnumC4430g("UNKNOWN", 0);
        UNKNOWN = enumC4430g;
        EnumC4430g enumC4430g2 = new EnumC4430g("WIFI", 1);
        WIFI = enumC4430g2;
        EnumC4430g enumC4430g3 = new EnumC4430g("CELLULAR", 2);
        CELLULAR = enumC4430g3;
        EnumC4430g enumC4430g4 = new EnumC4430g("WIRED", 3);
        WIRED = enumC4430g4;
        EnumC4430g[] enumC4430gArr = {enumC4430g, enumC4430g2, enumC4430g3, enumC4430g4};
        $VALUES = enumC4430gArr;
        $ENTRIES = C17167h0.m21477e(enumC4430gArr);
    }

    public EnumC4430g() {
        throw null;
    }

    public static EnumC4430g valueOf(String str) {
        return (EnumC4430g) Enum.valueOf(EnumC4430g.class, str);
    }

    public static EnumC4430g[] values() {
        return (EnumC4430g[]) $VALUES.clone();
    }
}
