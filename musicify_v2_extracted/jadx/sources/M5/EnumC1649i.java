package M5;

import com.google.android.gms.internal.measurement.C4609h0;
import p020ai.InterfaceC2824d;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: M5.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1649i {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ EnumC1649i[] $VALUES;
    public static final EnumC1649i CANCEL_AND_REENQUEUE;
    public static final EnumC1649i KEEP;

    @InterfaceC2824d
    public static final EnumC1649i REPLACE;
    public static final EnumC1649i UPDATE;

    static {
        EnumC1649i enumC1649i = new EnumC1649i("REPLACE", 0);
        REPLACE = enumC1649i;
        EnumC1649i enumC1649i2 = new EnumC1649i("KEEP", 1);
        KEEP = enumC1649i2;
        EnumC1649i enumC1649i3 = new EnumC1649i("UPDATE", 2);
        UPDATE = enumC1649i3;
        EnumC1649i enumC1649i4 = new EnumC1649i("CANCEL_AND_REENQUEUE", 3);
        CANCEL_AND_REENQUEUE = enumC1649i4;
        EnumC1649i[] enumC1649iArr = {enumC1649i, enumC1649i2, enumC1649i3, enumC1649i4};
        $VALUES = enumC1649iArr;
        $ENTRIES = C4609h0.e(enumC1649iArr);
    }

    public EnumC1649i() {
        throw null;
    }

    public static EnumC1649i valueOf(String str) {
        return (EnumC1649i) Enum.valueOf(EnumC1649i.class, str);
    }

    public static EnumC1649i[] values() {
        return (EnumC1649i[]) $VALUES.clone();
    }
}
