package p699ij;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ij.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC19235o {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC19235o[] $VALUES;
    public static final EnumC19235o COMMON_SUPER_TYPE;
    public static final EnumC19235o INTERSECTION_TYPE;

    static {
        EnumC19235o enumC19235o = new EnumC19235o("COMMON_SUPER_TYPE", 0);
        COMMON_SUPER_TYPE = enumC19235o;
        EnumC19235o enumC19235o2 = new EnumC19235o("INTERSECTION_TYPE", 1);
        INTERSECTION_TYPE = enumC19235o2;
        EnumC19235o[] enumC19235oArr = {enumC19235o, enumC19235o2};
        $VALUES = enumC19235oArr;
        $ENTRIES = C17167h0.m21477e(enumC19235oArr);
    }

    public EnumC19235o() {
        throw null;
    }

    public static EnumC19235o valueOf(String str) {
        return (EnumC19235o) Enum.valueOf(EnumC19235o.class, str);
    }

    public static EnumC19235o[] values() {
        return (EnumC19235o[]) $VALUES.clone();
    }
}
