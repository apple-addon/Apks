package p708j6;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: j6.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC19320f {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC19320f[] $VALUES;
    public static final EnumC19320f FILL;
    public static final EnumC19320f FIT;

    static {
        EnumC19320f enumC19320f = new EnumC19320f("FILL", 0);
        FILL = enumC19320f;
        EnumC19320f enumC19320f2 = new EnumC19320f("FIT", 1);
        FIT = enumC19320f2;
        EnumC19320f[] enumC19320fArr = {enumC19320f, enumC19320f2};
        $VALUES = enumC19320fArr;
        $ENTRIES = C17167h0.m21477e(enumC19320fArr);
    }

    public EnumC19320f() {
        throw null;
    }

    public static EnumC19320f valueOf(String str) {
        return (EnumC19320f) Enum.valueOf(EnumC19320f.class, str);
    }

    public static EnumC19320f[] values() {
        return (EnumC19320f[]) $VALUES.clone();
    }
}
