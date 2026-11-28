package p365R8;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: R8.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC5042a {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC5042a[] $VALUES;
    public static final EnumC5042a Failed;
    public static final EnumC5042a SessionInvalid;
    public static final EnumC5042a Success;
    public static final EnumC5042a UnexpectedState;

    static {
        EnumC5042a enumC5042a = new EnumC5042a("Success", 0);
        Success = enumC5042a;
        EnumC5042a enumC5042a2 = new EnumC5042a("Failed", 1);
        Failed = enumC5042a2;
        EnumC5042a enumC5042a3 = new EnumC5042a("SessionInvalid", 2);
        SessionInvalid = enumC5042a3;
        EnumC5042a enumC5042a4 = new EnumC5042a("UnexpectedState", 3);
        UnexpectedState = enumC5042a4;
        EnumC5042a[] enumC5042aArr = {enumC5042a, enumC5042a2, enumC5042a3, enumC5042a4};
        $VALUES = enumC5042aArr;
        $ENTRIES = C17167h0.m21477e(enumC5042aArr);
    }

    public EnumC5042a() {
        throw null;
    }

    public static EnumC5042a valueOf(String str) {
        return (EnumC5042a) Enum.valueOf(EnumC5042a.class, str);
    }

    public static EnumC5042a[] values() {
        return (EnumC5042a[]) $VALUES.clone();
    }
}
