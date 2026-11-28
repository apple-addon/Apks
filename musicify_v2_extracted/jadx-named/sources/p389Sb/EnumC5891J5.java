package p389Sb;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Sb.J5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC5891J5 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC5891J5[] $VALUES;
    public static final EnumC5891J5 Highlighted;
    public static final EnumC5891J5 Regular;
    public static final EnumC5891J5 Selected;

    static {
        EnumC5891J5 enumC5891J5 = new EnumC5891J5("Regular", 0);
        Regular = enumC5891J5;
        EnumC5891J5 enumC5891J6 = new EnumC5891J5("Highlighted", 1);
        Highlighted = enumC5891J6;
        EnumC5891J5 enumC5891J7 = new EnumC5891J5("Selected", 2);
        Selected = enumC5891J7;
        EnumC5891J5[] enumC5891J5Arr = {enumC5891J5, enumC5891J6, enumC5891J7};
        $VALUES = enumC5891J5Arr;
        $ENTRIES = C17167h0.m21477e(enumC5891J5Arr);
    }

    public EnumC5891J5() {
        throw null;
    }

    public static EnumC5891J5 valueOf(String str) {
        return (EnumC5891J5) Enum.valueOf(EnumC5891J5.class, str);
    }

    public static EnumC5891J5[] values() {
        return (EnumC5891J5[]) $VALUES.clone();
    }
}
