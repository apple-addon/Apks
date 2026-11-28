package p903uj;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: uj.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC23588l0 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC23588l0[] $VALUES;
    public static final EnumC23588l0 COMMON;
    public static final EnumC23588l0 SUPERTYPE;

    static {
        EnumC23588l0 enumC23588l0 = new EnumC23588l0("SUPERTYPE", 0);
        SUPERTYPE = enumC23588l0;
        EnumC23588l0 enumC23588l1 = new EnumC23588l0("COMMON", 1);
        COMMON = enumC23588l1;
        EnumC23588l0[] enumC23588l0Arr = {enumC23588l0, enumC23588l1};
        $VALUES = enumC23588l0Arr;
        $ENTRIES = C17167h0.m21477e(enumC23588l0Arr);
    }

    public EnumC23588l0() {
        throw null;
    }

    public static EnumC23588l0 valueOf(String str) {
        return (EnumC23588l0) Enum.valueOf(EnumC23588l0.class, str);
    }

    public static EnumC23588l0[] values() {
        return (EnumC23588l0[]) $VALUES.clone();
    }
}
