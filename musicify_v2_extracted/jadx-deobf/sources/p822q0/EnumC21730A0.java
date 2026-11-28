package p822q0;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: q0.A0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC21730A0 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC21730A0[] $VALUES;
    public static final EnumC21730A0 BottomBar;
    public static final EnumC21730A0 Fab;
    public static final EnumC21730A0 MainContent;
    public static final EnumC21730A0 Snackbar;
    public static final EnumC21730A0 TopBar;

    static {
        EnumC21730A0 enumC21730A0 = new EnumC21730A0("TopBar", 0);
        TopBar = enumC21730A0;
        EnumC21730A0 enumC21730A1 = new EnumC21730A0("MainContent", 1);
        MainContent = enumC21730A1;
        EnumC21730A0 enumC21730A2 = new EnumC21730A0("Snackbar", 2);
        Snackbar = enumC21730A2;
        EnumC21730A0 enumC21730A3 = new EnumC21730A0("Fab", 3);
        Fab = enumC21730A3;
        EnumC21730A0 enumC21730A4 = new EnumC21730A0("BottomBar", 4);
        BottomBar = enumC21730A4;
        EnumC21730A0[] enumC21730A0Arr = {enumC21730A0, enumC21730A1, enumC21730A2, enumC21730A3, enumC21730A4};
        $VALUES = enumC21730A0Arr;
        $ENTRIES = C17167h0.m21477e(enumC21730A0Arr);
    }

    public EnumC21730A0() {
        throw null;
    }

    public static EnumC21730A0 valueOf(String str) {
        return (EnumC21730A0) Enum.valueOf(EnumC21730A0.class, str);
    }

    public static EnumC21730A0[] values() {
        return (EnumC21730A0[]) $VALUES.clone();
    }
}
