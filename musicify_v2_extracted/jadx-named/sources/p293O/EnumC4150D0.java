package p293O;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: O.D0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC4150D0 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC4150D0[] $VALUES;
    public static final EnumC4150D0 Horizontal;
    public static final EnumC4150D0 Vertical;

    static {
        EnumC4150D0 enumC4150D0 = new EnumC4150D0("Vertical", 0);
        Vertical = enumC4150D0;
        EnumC4150D0 enumC4150D1 = new EnumC4150D0("Horizontal", 1);
        Horizontal = enumC4150D1;
        EnumC4150D0[] enumC4150D0Arr = {enumC4150D0, enumC4150D1};
        $VALUES = enumC4150D0Arr;
        $ENTRIES = C17167h0.m21477e(enumC4150D0Arr);
    }

    public EnumC4150D0() {
        throw null;
    }

    public static EnumC4150D0 valueOf(String str) {
        return (EnumC4150D0) Enum.valueOf(EnumC4150D0.class, str);
    }

    public static EnumC4150D0[] values() {
        return (EnumC4150D0[]) $VALUES.clone();
    }
}
