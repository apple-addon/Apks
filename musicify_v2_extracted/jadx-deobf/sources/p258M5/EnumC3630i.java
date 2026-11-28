package p258M5;

import ai.InterfaceC8527d;
import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: M5.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3630i {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC3630i[] $VALUES;
    public static final EnumC3630i CANCEL_AND_REENQUEUE;
    public static final EnumC3630i KEEP;

    @InterfaceC8527d
    public static final EnumC3630i REPLACE;
    public static final EnumC3630i UPDATE;

    static {
        EnumC3630i enumC3630i = new EnumC3630i("REPLACE", 0);
        REPLACE = enumC3630i;
        EnumC3630i enumC3630i2 = new EnumC3630i("KEEP", 1);
        KEEP = enumC3630i2;
        EnumC3630i enumC3630i3 = new EnumC3630i("UPDATE", 2);
        UPDATE = enumC3630i3;
        EnumC3630i enumC3630i4 = new EnumC3630i("CANCEL_AND_REENQUEUE", 3);
        CANCEL_AND_REENQUEUE = enumC3630i4;
        EnumC3630i[] enumC3630iArr = {enumC3630i, enumC3630i2, enumC3630i3, enumC3630i4};
        $VALUES = enumC3630iArr;
        $ENTRIES = C17167h0.m21477e(enumC3630iArr);
    }

    public EnumC3630i() {
        throw null;
    }

    public static EnumC3630i valueOf(String str) {
        return (EnumC3630i) Enum.valueOf(EnumC3630i.class, str);
    }

    public static EnumC3630i[] values() {
        return (EnumC3630i[]) $VALUES.clone();
    }
}
