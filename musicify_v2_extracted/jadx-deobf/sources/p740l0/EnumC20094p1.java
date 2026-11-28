package p740l0;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: l0.p1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC20094p1 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC20094p1[] $VALUES;
    public static final EnumC20094p1 End;
    public static final EnumC20094p1 Start;

    static {
        EnumC20094p1 enumC20094p1 = new EnumC20094p1("Start", 0);
        Start = enumC20094p1;
        EnumC20094p1 enumC20094p2 = new EnumC20094p1("End", 1);
        End = enumC20094p2;
        EnumC20094p1[] enumC20094p1Arr = {enumC20094p1, enumC20094p2};
        $VALUES = enumC20094p1Arr;
        $ENTRIES = C17167h0.m21477e(enumC20094p1Arr);
    }

    public EnumC20094p1() {
        throw null;
    }

    public static EnumC20094p1 valueOf(String str) {
        return (EnumC20094p1) Enum.valueOf(EnumC20094p1.class, str);
    }

    public static EnumC20094p1[] values() {
        return (EnumC20094p1[]) $VALUES.clone();
    }
}
