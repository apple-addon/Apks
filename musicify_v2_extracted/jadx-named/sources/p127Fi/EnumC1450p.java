package p127Fi;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Fi.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC1450p {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC1450p[] $VALUES;
    public static final EnumC1450p BINARY;
    public static final EnumC1450p RUNTIME;
    public static final EnumC1450p SOURCE;

    static {
        EnumC1450p enumC1450p = new EnumC1450p("RUNTIME", 0);
        RUNTIME = enumC1450p;
        EnumC1450p enumC1450p2 = new EnumC1450p("BINARY", 1);
        BINARY = enumC1450p2;
        EnumC1450p enumC1450p3 = new EnumC1450p("SOURCE", 2);
        SOURCE = enumC1450p3;
        EnumC1450p[] enumC1450pArr = {enumC1450p, enumC1450p2, enumC1450p3};
        $VALUES = enumC1450pArr;
        $ENTRIES = C17167h0.m21477e(enumC1450pArr);
    }

    public EnumC1450p() {
        throw null;
    }

    public static EnumC1450p valueOf(String str) {
        return (EnumC1450p) Enum.valueOf(EnumC1450p.class, str);
    }

    public static EnumC1450p[] values() {
        return (EnumC1450p[]) $VALUES.clone();
    }
}
