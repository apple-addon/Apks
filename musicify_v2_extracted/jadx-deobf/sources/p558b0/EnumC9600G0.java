package p558b0;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: b0.G0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC9600G0 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC9600G0[] $VALUES;
    public static final EnumC9600G0 Cursor;
    public static final EnumC9600G0 None;
    public static final EnumC9600G0 Selection;

    static {
        EnumC9600G0 enumC9600G0 = new EnumC9600G0("None", 0);
        None = enumC9600G0;
        EnumC9600G0 enumC9600G1 = new EnumC9600G0("Selection", 1);
        Selection = enumC9600G1;
        EnumC9600G0 enumC9600G2 = new EnumC9600G0("Cursor", 2);
        Cursor = enumC9600G2;
        EnumC9600G0[] enumC9600G0Arr = {enumC9600G0, enumC9600G1, enumC9600G2};
        $VALUES = enumC9600G0Arr;
        $ENTRIES = C17167h0.m21477e(enumC9600G0Arr);
    }

    public EnumC9600G0() {
        throw null;
    }

    public static EnumC9600G0 valueOf(String str) {
        return (EnumC9600G0) Enum.valueOf(EnumC9600G0.class, str);
    }

    public static EnumC9600G0[] values() {
        return (EnumC9600G0[]) $VALUES.clone();
    }
}
