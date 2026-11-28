package p920w0;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: w0.j5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC24123j5 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC24123j5[] $VALUES;
    public static final EnumC24123j5 ActionPerformed;
    public static final EnumC24123j5 Dismissed;

    static {
        EnumC24123j5 enumC24123j5 = new EnumC24123j5("Dismissed", 0);
        Dismissed = enumC24123j5;
        EnumC24123j5 enumC24123j6 = new EnumC24123j5("ActionPerformed", 1);
        ActionPerformed = enumC24123j6;
        EnumC24123j5[] enumC24123j5Arr = {enumC24123j5, enumC24123j6};
        $VALUES = enumC24123j5Arr;
        $ENTRIES = C17167h0.m21477e(enumC24123j5Arr);
    }

    public EnumC24123j5() {
        throw null;
    }

    public static EnumC24123j5 valueOf(String str) {
        return (EnumC24123j5) Enum.valueOf(EnumC24123j5.class, str);
    }

    public static EnumC24123j5[] values() {
        return (EnumC24123j5[]) $VALUES.clone();
    }
}
