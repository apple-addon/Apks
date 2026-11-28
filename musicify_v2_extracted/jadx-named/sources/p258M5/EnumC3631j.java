package p258M5;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: M5.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3631j {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC3631j[] $VALUES;
    public static final EnumC3631j APPEND;
    public static final EnumC3631j APPEND_OR_REPLACE;
    public static final EnumC3631j KEEP;
    public static final EnumC3631j REPLACE;

    static {
        EnumC3631j enumC3631j = new EnumC3631j("REPLACE", 0);
        REPLACE = enumC3631j;
        EnumC3631j enumC3631j2 = new EnumC3631j("KEEP", 1);
        KEEP = enumC3631j2;
        EnumC3631j enumC3631j3 = new EnumC3631j("APPEND", 2);
        APPEND = enumC3631j3;
        EnumC3631j enumC3631j4 = new EnumC3631j("APPEND_OR_REPLACE", 3);
        APPEND_OR_REPLACE = enumC3631j4;
        EnumC3631j[] enumC3631jArr = {enumC3631j, enumC3631j2, enumC3631j3, enumC3631j4};
        $VALUES = enumC3631jArr;
        $ENTRIES = C17167h0.m21477e(enumC3631jArr);
    }

    public EnumC3631j() {
        throw null;
    }

    public static EnumC3631j valueOf(String str) {
        return (EnumC3631j) Enum.valueOf(EnumC3631j.class, str);
    }

    public static EnumC3631j[] values() {
        return (EnumC3631j[]) $VALUES.clone();
    }
}
