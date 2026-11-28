package p389Sb;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Sb.C4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC5841C4 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC5841C4[] $VALUES;
    public static final EnumC5841C4 End;
    public static final EnumC5841C4 Neutral;
    public static final EnumC5841C4 Start;

    static {
        EnumC5841C4 enumC5841C4 = new EnumC5841C4("Start", 0);
        Start = enumC5841C4;
        EnumC5841C4 enumC5841C5 = new EnumC5841C4("Neutral", 1);
        Neutral = enumC5841C5;
        EnumC5841C4 enumC5841C6 = new EnumC5841C4("End", 2);
        End = enumC5841C6;
        EnumC5841C4[] enumC5841C4Arr = {enumC5841C4, enumC5841C5, enumC5841C6};
        $VALUES = enumC5841C4Arr;
        $ENTRIES = C17167h0.m21477e(enumC5841C4Arr);
    }

    public EnumC5841C4() {
        throw null;
    }

    public static EnumC5841C4 valueOf(String str) {
        return (EnumC5841C4) Enum.valueOf(EnumC5841C4.class, str);
    }

    public static EnumC5841C4[] values() {
        return (EnumC5841C4[]) $VALUES.clone();
    }
}
