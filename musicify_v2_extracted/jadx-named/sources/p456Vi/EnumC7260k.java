package p456Vi;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Vi.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC7260k {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC7260k[] $VALUES;
    public static final EnumC7260k FORCE_FLEXIBILITY;
    public static final EnumC7260k NOT_NULL;
    public static final EnumC7260k NULLABLE;

    static {
        EnumC7260k enumC7260k = new EnumC7260k("FORCE_FLEXIBILITY", 0);
        FORCE_FLEXIBILITY = enumC7260k;
        EnumC7260k enumC7260k2 = new EnumC7260k("NULLABLE", 1);
        NULLABLE = enumC7260k2;
        EnumC7260k enumC7260k3 = new EnumC7260k("NOT_NULL", 2);
        NOT_NULL = enumC7260k3;
        EnumC7260k[] enumC7260kArr = {enumC7260k, enumC7260k2, enumC7260k3};
        $VALUES = enumC7260kArr;
        $ENTRIES = C17167h0.m21477e(enumC7260kArr);
    }

    public EnumC7260k() {
        throw null;
    }

    public static EnumC7260k valueOf(String str) {
        return (EnumC7260k) Enum.valueOf(EnumC7260k.class, str);
    }

    public static EnumC7260k[] values() {
        return (EnumC7260k[]) $VALUES.clone();
    }
}
