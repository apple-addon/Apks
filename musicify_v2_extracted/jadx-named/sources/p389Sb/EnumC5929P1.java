package p389Sb;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Sb.P1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC5929P1 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC5929P1[] $VALUES;
    public static final EnumC5929P1 Pause;
    public static final EnumC5929P1 Start;

    static {
        EnumC5929P1 enumC5929P1 = new EnumC5929P1("Start", 0);
        Start = enumC5929P1;
        EnumC5929P1 enumC5929P2 = new EnumC5929P1("Pause", 1);
        Pause = enumC5929P2;
        EnumC5929P1[] enumC5929P1Arr = {enumC5929P1, enumC5929P2};
        $VALUES = enumC5929P1Arr;
        $ENTRIES = C17167h0.m21477e(enumC5929P1Arr);
    }

    public EnumC5929P1() {
        throw null;
    }

    public static EnumC5929P1 valueOf(String str) {
        return (EnumC5929P1) Enum.valueOf(EnumC5929P1.class, str);
    }

    public static EnumC5929P1[] values() {
        return (EnumC5929P1[]) $VALUES.clone();
    }
}
