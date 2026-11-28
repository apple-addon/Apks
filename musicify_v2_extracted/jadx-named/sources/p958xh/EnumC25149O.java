package p958xh;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: xh.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC25149O {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC25149O[] $VALUES;
    public static final EnumC25149O Body;
    public static final EnumC25149O Sheet;
    public static final EnumC25149O Snackbar;
    public static final EnumC25149O TopBar;

    static {
        EnumC25149O enumC25149O = new EnumC25149O("TopBar", 0);
        TopBar = enumC25149O;
        EnumC25149O enumC25149O2 = new EnumC25149O("Body", 1);
        Body = enumC25149O2;
        EnumC25149O enumC25149O3 = new EnumC25149O("Sheet", 2);
        Sheet = enumC25149O3;
        EnumC25149O enumC25149O4 = new EnumC25149O("Snackbar", 3);
        Snackbar = enumC25149O4;
        EnumC25149O[] enumC25149OArr = {enumC25149O, enumC25149O2, enumC25149O3, enumC25149O4};
        $VALUES = enumC25149OArr;
        $ENTRIES = C17167h0.m21477e(enumC25149OArr);
    }

    public EnumC25149O() {
        throw null;
    }

    public static EnumC25149O valueOf(String str) {
        return (EnumC25149O) Enum.valueOf(EnumC25149O.class, str);
    }

    public static EnumC25149O[] values() {
        return (EnumC25149O[]) $VALUES.clone();
    }
}
