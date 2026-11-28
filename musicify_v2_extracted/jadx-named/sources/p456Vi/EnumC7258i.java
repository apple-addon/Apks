package p456Vi;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Vi.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC7258i {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC7258i[] $VALUES;
    public static final EnumC7258i MUTABLE;
    public static final EnumC7258i READ_ONLY;

    static {
        EnumC7258i enumC7258i = new EnumC7258i("READ_ONLY", 0);
        READ_ONLY = enumC7258i;
        EnumC7258i enumC7258i2 = new EnumC7258i("MUTABLE", 1);
        MUTABLE = enumC7258i2;
        EnumC7258i[] enumC7258iArr = {enumC7258i, enumC7258i2};
        $VALUES = enumC7258iArr;
        $ENTRIES = C17167h0.m21477e(enumC7258iArr);
    }

    public EnumC7258i() {
        throw null;
    }

    public static EnumC7258i valueOf(String str) {
        return (EnumC7258i) Enum.valueOf(EnumC7258i.class, str);
    }

    public static EnumC7258i[] values() {
        return (EnumC7258i[]) $VALUES.clone();
    }
}
