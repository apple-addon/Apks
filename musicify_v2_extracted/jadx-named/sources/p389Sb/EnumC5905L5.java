package p389Sb;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Sb.L5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC5905L5 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC5905L5[] $VALUES;
    public static final EnumC5905L5 Divider;
    public static final EnumC5905L5 Leading;
    public static final EnumC5905L5 Main;
    public static final EnumC5905L5 Trailing;

    static {
        EnumC5905L5 enumC5905L5 = new EnumC5905L5("Leading", 0);
        Leading = enumC5905L5;
        EnumC5905L5 enumC5905L6 = new EnumC5905L5("Main", 1);
        Main = enumC5905L6;
        EnumC5905L5 enumC5905L7 = new EnumC5905L5("Trailing", 2);
        Trailing = enumC5905L7;
        EnumC5905L5 enumC5905L8 = new EnumC5905L5("Divider", 3);
        Divider = enumC5905L8;
        EnumC5905L5[] enumC5905L5Arr = {enumC5905L5, enumC5905L6, enumC5905L7, enumC5905L8};
        $VALUES = enumC5905L5Arr;
        $ENTRIES = C17167h0.m21477e(enumC5905L5Arr);
    }

    public EnumC5905L5() {
        throw null;
    }

    public static EnumC5905L5 valueOf(String str) {
        return (EnumC5905L5) Enum.valueOf(EnumC5905L5.class, str);
    }

    public static EnumC5905L5[] values() {
        return (EnumC5905L5[]) $VALUES.clone();
    }
}
