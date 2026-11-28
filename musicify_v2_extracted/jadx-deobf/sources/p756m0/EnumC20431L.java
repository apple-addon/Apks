package p756m0;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: m0.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC20431L {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC20431L[] $VALUES;
    public static final EnumC20431L Cursor;
    public static final EnumC20431L None;
    public static final EnumC20431L Selection;

    static {
        EnumC20431L enumC20431L = new EnumC20431L("None", 0);
        None = enumC20431L;
        EnumC20431L enumC20431L2 = new EnumC20431L("Cursor", 1);
        Cursor = enumC20431L2;
        EnumC20431L enumC20431L3 = new EnumC20431L("Selection", 2);
        Selection = enumC20431L3;
        EnumC20431L[] enumC20431LArr = {enumC20431L, enumC20431L2, enumC20431L3};
        $VALUES = enumC20431LArr;
        $ENTRIES = C17167h0.m21477e(enumC20431LArr);
    }

    public EnumC20431L() {
        throw null;
    }

    public static EnumC20431L valueOf(String str) {
        return (EnumC20431L) Enum.valueOf(EnumC20431L.class, str);
    }

    public static EnumC20431L[] values() {
        return (EnumC20431L[]) $VALUES.clone();
    }
}
