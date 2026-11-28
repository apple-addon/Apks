package p920w0;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: w0.o4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC24162o4 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC24162o4[] $VALUES;
    public static final EnumC24162o4 Expanded;
    public static final EnumC24162o4 Hidden;
    public static final EnumC24162o4 PartiallyExpanded;

    static {
        EnumC24162o4 enumC24162o4 = new EnumC24162o4("Hidden", 0);
        Hidden = enumC24162o4;
        EnumC24162o4 enumC24162o5 = new EnumC24162o4("Expanded", 1);
        Expanded = enumC24162o5;
        EnumC24162o4 enumC24162o6 = new EnumC24162o4("PartiallyExpanded", 2);
        PartiallyExpanded = enumC24162o6;
        EnumC24162o4[] enumC24162o4Arr = {enumC24162o4, enumC24162o5, enumC24162o6};
        $VALUES = enumC24162o4Arr;
        $ENTRIES = C17167h0.m21477e(enumC24162o4Arr);
    }

    public EnumC24162o4() {
        throw null;
    }

    public static EnumC24162o4 valueOf(String str) {
        return (EnumC24162o4) Enum.valueOf(EnumC24162o4.class, str);
    }

    public static EnumC24162o4[] values() {
        return (EnumC24162o4[]) $VALUES.clone();
    }
}
