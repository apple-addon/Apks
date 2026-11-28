package p258M5;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: M5.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3613A {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC3613A[] $VALUES;
    public static final EnumC3613A DROP_WORK_REQUEST;
    public static final EnumC3613A RUN_AS_NON_EXPEDITED_WORK_REQUEST;

    static {
        EnumC3613A enumC3613A = new EnumC3613A("RUN_AS_NON_EXPEDITED_WORK_REQUEST", 0);
        RUN_AS_NON_EXPEDITED_WORK_REQUEST = enumC3613A;
        EnumC3613A enumC3613A2 = new EnumC3613A("DROP_WORK_REQUEST", 1);
        DROP_WORK_REQUEST = enumC3613A2;
        EnumC3613A[] enumC3613AArr = {enumC3613A, enumC3613A2};
        $VALUES = enumC3613AArr;
        $ENTRIES = C17167h0.m21477e(enumC3613AArr);
    }

    public EnumC3613A() {
        throw null;
    }

    public static EnumC3613A valueOf(String str) {
        return (EnumC3613A) Enum.valueOf(EnumC3613A.class, str);
    }

    public static EnumC3613A[] values() {
        return (EnumC3613A[]) $VALUES.clone();
    }
}
