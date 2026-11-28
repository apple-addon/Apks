package p920w0;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: w0.Q3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC23980Q3 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC23980Q3[] $VALUES;
    public static final EnumC23980Q3 BottomBar;
    public static final EnumC23980Q3 Fab;
    public static final EnumC23980Q3 MainContent;
    public static final EnumC23980Q3 Snackbar;
    public static final EnumC23980Q3 TopBar;

    static {
        EnumC23980Q3 enumC23980Q3 = new EnumC23980Q3("TopBar", 0);
        TopBar = enumC23980Q3;
        EnumC23980Q3 enumC23980Q4 = new EnumC23980Q3("MainContent", 1);
        MainContent = enumC23980Q4;
        EnumC23980Q3 enumC23980Q5 = new EnumC23980Q3("Snackbar", 2);
        Snackbar = enumC23980Q5;
        EnumC23980Q3 enumC23980Q6 = new EnumC23980Q3("Fab", 3);
        Fab = enumC23980Q6;
        EnumC23980Q3 enumC23980Q7 = new EnumC23980Q3("BottomBar", 4);
        BottomBar = enumC23980Q7;
        EnumC23980Q3[] enumC23980Q3Arr = {enumC23980Q3, enumC23980Q4, enumC23980Q5, enumC23980Q6, enumC23980Q7};
        $VALUES = enumC23980Q3Arr;
        $ENTRIES = C17167h0.m21477e(enumC23980Q3Arr);
    }

    public EnumC23980Q3() {
        throw null;
    }

    public static EnumC23980Q3 valueOf(String str) {
        return (EnumC23980Q3) Enum.valueOf(EnumC23980Q3.class, str);
    }

    public static EnumC23980Q3[] values() {
        return (EnumC23980Q3[]) $VALUES.clone();
    }
}
