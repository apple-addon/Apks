package p114F5;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: F5.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1287i {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC1287i[] $VALUES;
    public static final EnumC1287i LOG;
    public static final EnumC1287i QUIET;
    public static final EnumC1287i STRICT;

    static {
        EnumC1287i enumC1287i = new EnumC1287i("STRICT", 0);
        STRICT = enumC1287i;
        EnumC1287i enumC1287i2 = new EnumC1287i("LOG", 1);
        LOG = enumC1287i2;
        EnumC1287i enumC1287i3 = new EnumC1287i("QUIET", 2);
        QUIET = enumC1287i3;
        EnumC1287i[] enumC1287iArr = {enumC1287i, enumC1287i2, enumC1287i3};
        $VALUES = enumC1287iArr;
        $ENTRIES = C17167h0.m21477e(enumC1287iArr);
    }

    public EnumC1287i() {
        throw null;
    }

    public static EnumC1287i valueOf(String str) {
        return (EnumC1287i) Enum.valueOf(EnumC1287i.class, str);
    }

    public static EnumC1287i[] values() {
        return (EnumC1287i[]) $VALUES.clone();
    }
}
