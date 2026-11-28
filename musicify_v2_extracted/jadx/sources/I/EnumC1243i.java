package I;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: I.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1243i {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ EnumC1243i[] $VALUES;
    public static final EnumC1243i BoundReached;
    public static final EnumC1243i Finished;

    static {
        EnumC1243i enumC1243i = new EnumC1243i("BoundReached", 0);
        BoundReached = enumC1243i;
        EnumC1243i enumC1243i2 = new EnumC1243i("Finished", 1);
        Finished = enumC1243i2;
        EnumC1243i[] enumC1243iArr = {enumC1243i, enumC1243i2};
        $VALUES = enumC1243iArr;
        $ENTRIES = C4609h0.e(enumC1243iArr);
    }

    public EnumC1243i() {
        throw null;
    }

    public static EnumC1243i valueOf(String str) {
        return (EnumC1243i) Enum.valueOf(EnumC1243i.class, str);
    }

    public static EnumC1243i[] values() {
        return (EnumC1243i[]) $VALUES.clone();
    }
}
