package p435Ui;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Ui.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC6839B {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC6839B[] $VALUES;
    public static final EnumC6839B BINARY;
    public static final EnumC6839B SOURCE;

    static {
        EnumC6839B enumC6839B = new EnumC6839B("SOURCE", 0);
        SOURCE = enumC6839B;
        EnumC6839B enumC6839B2 = new EnumC6839B("BINARY", 1);
        BINARY = enumC6839B2;
        EnumC6839B[] enumC6839BArr = {enumC6839B, enumC6839B2};
        $VALUES = enumC6839BArr;
        $ENTRIES = C17167h0.m21477e(enumC6839BArr);
    }

    public EnumC6839B() {
        throw null;
    }

    public static EnumC6839B valueOf(String str) {
        return (EnumC6839B) Enum.valueOf(EnumC6839B.class, str);
    }

    public static EnumC6839B[] values() {
        return (EnumC6839B[]) $VALUES.clone();
    }
}
