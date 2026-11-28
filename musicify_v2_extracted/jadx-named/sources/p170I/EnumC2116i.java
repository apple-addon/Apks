package p170I;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: I.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2116i {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC2116i[] $VALUES;
    public static final EnumC2116i BoundReached;
    public static final EnumC2116i Finished;

    static {
        EnumC2116i enumC2116i = new EnumC2116i("BoundReached", 0);
        BoundReached = enumC2116i;
        EnumC2116i enumC2116i2 = new EnumC2116i("Finished", 1);
        Finished = enumC2116i2;
        EnumC2116i[] enumC2116iArr = {enumC2116i, enumC2116i2};
        $VALUES = enumC2116iArr;
        $ENTRIES = C17167h0.m21477e(enumC2116iArr);
    }

    public EnumC2116i() {
        throw null;
    }

    public static EnumC2116i valueOf(String str) {
        return (EnumC2116i) Enum.valueOf(EnumC2116i.class, str);
    }

    public static EnumC2116i[] values() {
        return (EnumC2116i[]) $VALUES.clone();
    }
}
