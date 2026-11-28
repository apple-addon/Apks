package fi;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: fi.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC18475a {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC18475a[] $VALUES;
    public static final EnumC18475a COROUTINE_SUSPENDED;
    public static final EnumC18475a RESUMED;
    public static final EnumC18475a UNDECIDED;

    static {
        EnumC18475a enumC18475a = new EnumC18475a("COROUTINE_SUSPENDED", 0);
        COROUTINE_SUSPENDED = enumC18475a;
        EnumC18475a enumC18475a2 = new EnumC18475a("UNDECIDED", 1);
        UNDECIDED = enumC18475a2;
        EnumC18475a enumC18475a3 = new EnumC18475a("RESUMED", 2);
        RESUMED = enumC18475a3;
        EnumC18475a[] enumC18475aArr = {enumC18475a, enumC18475a2, enumC18475a3};
        $VALUES = enumC18475aArr;
        $ENTRIES = C17167h0.m21477e(enumC18475aArr);
    }

    public EnumC18475a() {
        throw null;
    }

    public static EnumC18475a valueOf(String str) {
        return (EnumC18475a) Enum.valueOf(EnumC18475a.class, str);
    }

    public static EnumC18475a[] values() {
        return (EnumC18475a[]) $VALUES.clone();
    }
}
