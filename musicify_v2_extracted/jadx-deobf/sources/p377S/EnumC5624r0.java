package p377S;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: S.r0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC5624r0 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC5624r0[] $VALUES;
    public static final EnumC5624r0 Max;
    public static final EnumC5624r0 Min;

    static {
        EnumC5624r0 enumC5624r0 = new EnumC5624r0("Min", 0);
        Min = enumC5624r0;
        EnumC5624r0 enumC5624r1 = new EnumC5624r0("Max", 1);
        Max = enumC5624r1;
        EnumC5624r0[] enumC5624r0Arr = {enumC5624r0, enumC5624r1};
        $VALUES = enumC5624r0Arr;
        $ENTRIES = C17167h0.m21477e(enumC5624r0Arr);
    }

    public EnumC5624r0() {
        throw null;
    }

    public static EnumC5624r0 valueOf(String str) {
        return (EnumC5624r0) Enum.valueOf(EnumC5624r0.class, str);
    }

    public static EnumC5624r0[] values() {
        return (EnumC5624r0[]) $VALUES.clone();
    }
}
