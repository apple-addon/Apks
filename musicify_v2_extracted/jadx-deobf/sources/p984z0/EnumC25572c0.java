package p984z0;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: z0.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC25572c0 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC25572c0[] $VALUES;
    public static final EnumC25572c0 DEFERRED;
    public static final EnumC25572c0 IGNORED;
    public static final EnumC25572c0 IMMINENT;
    public static final EnumC25572c0 SCHEDULED;

    static {
        EnumC25572c0 enumC25572c0 = new EnumC25572c0("IGNORED", 0);
        IGNORED = enumC25572c0;
        EnumC25572c0 enumC25572c1 = new EnumC25572c0("SCHEDULED", 1);
        SCHEDULED = enumC25572c1;
        EnumC25572c0 enumC25572c2 = new EnumC25572c0("DEFERRED", 2);
        DEFERRED = enumC25572c2;
        EnumC25572c0 enumC25572c3 = new EnumC25572c0("IMMINENT", 3);
        IMMINENT = enumC25572c3;
        EnumC25572c0[] enumC25572c0Arr = {enumC25572c0, enumC25572c1, enumC25572c2, enumC25572c3};
        $VALUES = enumC25572c0Arr;
        $ENTRIES = C17167h0.m21477e(enumC25572c0Arr);
    }

    public EnumC25572c0() {
        throw null;
    }

    public static EnumC25572c0 valueOf(String str) {
        return (EnumC25572c0) Enum.valueOf(EnumC25572c0.class, str);
    }

    public static EnumC25572c0[] values() {
        return (EnumC25572c0[]) $VALUES.clone();
    }
}
