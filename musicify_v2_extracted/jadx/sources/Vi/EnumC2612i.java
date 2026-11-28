package Vi;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Vi.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC2612i {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ EnumC2612i[] $VALUES;
    public static final EnumC2612i MUTABLE;
    public static final EnumC2612i READ_ONLY;

    static {
        EnumC2612i enumC2612i = new EnumC2612i("READ_ONLY", 0);
        READ_ONLY = enumC2612i;
        EnumC2612i enumC2612i2 = new EnumC2612i("MUTABLE", 1);
        MUTABLE = enumC2612i2;
        EnumC2612i[] enumC2612iArr = {enumC2612i, enumC2612i2};
        $VALUES = enumC2612iArr;
        $ENTRIES = C4609h0.e(enumC2612iArr);
    }

    public EnumC2612i() {
        throw null;
    }

    public static EnumC2612i valueOf(String str) {
        return (EnumC2612i) Enum.valueOf(EnumC2612i.class, str);
    }

    public static EnumC2612i[] values() {
        return (EnumC2612i[]) $VALUES.clone();
    }
}
