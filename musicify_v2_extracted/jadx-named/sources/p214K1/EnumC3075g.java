package p214K1;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: K1.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3075g {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC3075g[] $VALUES;
    public static final EnumC3075g Ltr;
    public static final EnumC3075g Rtl;

    static {
        EnumC3075g enumC3075g = new EnumC3075g("Ltr", 0);
        Ltr = enumC3075g;
        EnumC3075g enumC3075g2 = new EnumC3075g("Rtl", 1);
        Rtl = enumC3075g2;
        EnumC3075g[] enumC3075gArr = {enumC3075g, enumC3075g2};
        $VALUES = enumC3075gArr;
        $ENTRIES = C17167h0.m21477e(enumC3075gArr);
    }

    public EnumC3075g() {
        throw null;
    }

    public static EnumC3075g valueOf(String str) {
        return (EnumC3075g) Enum.valueOf(EnumC3075g.class, str);
    }

    public static EnumC3075g[] values() {
        return (EnumC3075g[]) $VALUES.clone();
    }
}
