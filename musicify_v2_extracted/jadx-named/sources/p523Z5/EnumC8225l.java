package p523Z5;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Z5.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC8225l {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC8225l[] $VALUES;
    public static final EnumC8225l IGNORE;
    public static final EnumC8225l RESPECT_ALL;
    public static final EnumC8225l RESPECT_PERFORMANCE;

    static {
        EnumC8225l enumC8225l = new EnumC8225l("IGNORE", 0);
        IGNORE = enumC8225l;
        EnumC8225l enumC8225l2 = new EnumC8225l("RESPECT_PERFORMANCE", 1);
        RESPECT_PERFORMANCE = enumC8225l2;
        EnumC8225l enumC8225l3 = new EnumC8225l("RESPECT_ALL", 2);
        RESPECT_ALL = enumC8225l3;
        EnumC8225l[] enumC8225lArr = {enumC8225l, enumC8225l2, enumC8225l3};
        $VALUES = enumC8225lArr;
        $ENTRIES = C17167h0.m21477e(enumC8225lArr);
    }

    public EnumC8225l() {
        throw null;
    }

    public static EnumC8225l valueOf(String str) {
        return (EnumC8225l) Enum.valueOf(EnumC8225l.class, str);
    }

    public static EnumC8225l[] values() {
        return (EnumC8225l[]) $VALUES.clone();
    }
}
