package p769n0;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: n0.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC20715b {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC20715b[] $VALUES;
    public static final EnumC20715b Delete;
    public static final EnumC20715b Insert;
    public static final EnumC20715b Replace;

    static {
        EnumC20715b enumC20715b = new EnumC20715b("Insert", 0);
        Insert = enumC20715b;
        EnumC20715b enumC20715b2 = new EnumC20715b("Delete", 1);
        Delete = enumC20715b2;
        EnumC20715b enumC20715b3 = new EnumC20715b("Replace", 2);
        Replace = enumC20715b3;
        EnumC20715b[] enumC20715bArr = {enumC20715b, enumC20715b2, enumC20715b3};
        $VALUES = enumC20715bArr;
        $ENTRIES = C17167h0.m21477e(enumC20715bArr);
    }

    public EnumC20715b() {
        throw null;
    }

    public static EnumC20715b valueOf(String str) {
        return (EnumC20715b) Enum.valueOf(EnumC20715b.class, str);
    }

    public static EnumC20715b[] values() {
        return (EnumC20715b[]) $VALUES.clone();
    }
}
