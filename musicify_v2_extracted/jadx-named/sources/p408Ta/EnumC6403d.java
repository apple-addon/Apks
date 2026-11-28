package p408Ta;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Ta.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC6403d {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC6403d[] $VALUES;
    public static final EnumC6403d FINISH_CURRENT;
    public static final EnumC6403d IMMEDIATE;

    static {
        EnumC6403d enumC6403d = new EnumC6403d("IMMEDIATE", 0);
        IMMEDIATE = enumC6403d;
        EnumC6403d enumC6403d2 = new EnumC6403d("FINISH_CURRENT", 1);
        FINISH_CURRENT = enumC6403d2;
        EnumC6403d[] enumC6403dArr = {enumC6403d, enumC6403d2};
        $VALUES = enumC6403dArr;
        $ENTRIES = C17167h0.m21477e(enumC6403dArr);
    }

    public EnumC6403d() {
        throw null;
    }

    public static EnumC6403d valueOf(String str) {
        return (EnumC6403d) Enum.valueOf(EnumC6403d.class, str);
    }

    public static EnumC6403d[] values() {
        return (EnumC6403d[]) $VALUES.clone();
    }
}
