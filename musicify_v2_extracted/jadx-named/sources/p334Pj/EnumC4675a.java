package p334Pj;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Pj.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC4675a {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC4675a[] $VALUES;
    public static final EnumC4675a DROP_LATEST;
    public static final EnumC4675a DROP_OLDEST;
    public static final EnumC4675a SUSPEND;

    static {
        EnumC4675a enumC4675a = new EnumC4675a("SUSPEND", 0);
        SUSPEND = enumC4675a;
        EnumC4675a enumC4675a2 = new EnumC4675a("DROP_OLDEST", 1);
        DROP_OLDEST = enumC4675a2;
        EnumC4675a enumC4675a3 = new EnumC4675a("DROP_LATEST", 2);
        DROP_LATEST = enumC4675a3;
        EnumC4675a[] enumC4675aArr = {enumC4675a, enumC4675a2, enumC4675a3};
        $VALUES = enumC4675aArr;
        $ENTRIES = C17167h0.m21477e(enumC4675aArr);
    }

    public EnumC4675a() {
        throw null;
    }

    public static EnumC4675a valueOf(String str) {
        return (EnumC4675a) Enum.valueOf(EnumC4675a.class, str);
    }

    public static EnumC4675a[] values() {
        return (EnumC4675a[]) $VALUES.clone();
    }
}
