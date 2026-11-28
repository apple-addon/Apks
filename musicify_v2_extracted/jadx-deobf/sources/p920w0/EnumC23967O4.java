package p920w0;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: w0.O4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC23967O4 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC23967O4[] $VALUES;
    public static final EnumC23967O4 Indefinite;
    public static final EnumC23967O4 Long;
    public static final EnumC23967O4 Short;

    static {
        EnumC23967O4 enumC23967O4 = new EnumC23967O4("Short", 0);
        Short = enumC23967O4;
        EnumC23967O4 enumC23967O5 = new EnumC23967O4("Long", 1);
        Long = enumC23967O5;
        EnumC23967O4 enumC23967O6 = new EnumC23967O4("Indefinite", 2);
        Indefinite = enumC23967O6;
        EnumC23967O4[] enumC23967O4Arr = {enumC23967O4, enumC23967O5, enumC23967O6};
        $VALUES = enumC23967O4Arr;
        $ENTRIES = C17167h0.m21477e(enumC23967O4Arr);
    }

    public EnumC23967O4() {
        throw null;
    }

    public static EnumC23967O4 valueOf(String str) {
        return (EnumC23967O4) Enum.valueOf(EnumC23967O4.class, str);
    }

    public static EnumC23967O4[] values() {
        return (EnumC23967O4[]) $VALUES.clone();
    }
}
