package p389Sb;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Sb.A3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC5826A3 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC5826A3[] $VALUES;
    public static final EnumC5826A3 FavoriteIcon;
    public static final EnumC5826A3 None;
    public static final EnumC5826A3 PopularityIcon;

    static {
        EnumC5826A3 enumC5826A3 = new EnumC5826A3("None", 0);
        None = enumC5826A3;
        EnumC5826A3 enumC5826A4 = new EnumC5826A3("PopularityIcon", 1);
        PopularityIcon = enumC5826A4;
        EnumC5826A3 enumC5826A5 = new EnumC5826A3("FavoriteIcon", 2);
        FavoriteIcon = enumC5826A5;
        EnumC5826A3[] enumC5826A3Arr = {enumC5826A3, enumC5826A4, enumC5826A5};
        $VALUES = enumC5826A3Arr;
        $ENTRIES = C17167h0.m21477e(enumC5826A3Arr);
    }

    public EnumC5826A3() {
        throw null;
    }

    public static EnumC5826A3 valueOf(String str) {
        return (EnumC5826A3) Enum.valueOf(EnumC5826A3.class, str);
    }

    public static EnumC5826A3[] values() {
        return (EnumC5826A3[]) $VALUES.clone();
    }
}
