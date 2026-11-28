package p558b0;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: b0.F0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC9597F0 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC9597F0[] $VALUES;
    public static final EnumC9597F0 Cursor;
    public static final EnumC9597F0 SelectionEnd;
    public static final EnumC9597F0 SelectionStart;

    static {
        EnumC9597F0 enumC9597F0 = new EnumC9597F0("Cursor", 0);
        Cursor = enumC9597F0;
        EnumC9597F0 enumC9597F1 = new EnumC9597F0("SelectionStart", 1);
        SelectionStart = enumC9597F1;
        EnumC9597F0 enumC9597F2 = new EnumC9597F0("SelectionEnd", 2);
        SelectionEnd = enumC9597F2;
        EnumC9597F0[] enumC9597F0Arr = {enumC9597F0, enumC9597F1, enumC9597F2};
        $VALUES = enumC9597F0Arr;
        $ENTRIES = C17167h0.m21477e(enumC9597F0Arr);
    }

    public EnumC9597F0() {
        throw null;
    }

    public static EnumC9597F0 valueOf(String str) {
        return (EnumC9597F0) Enum.valueOf(EnumC9597F0.class, str);
    }

    public static EnumC9597F0[] values() {
        return (EnumC9597F0[]) $VALUES.clone();
    }
}
