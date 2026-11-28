package p395Si;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Si.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC6209b {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC6209b[] $VALUES;
    public static final EnumC6209b FLEXIBLE_LOWER_BOUND;
    public static final EnumC6209b FLEXIBLE_UPPER_BOUND;
    public static final EnumC6209b INFLEXIBLE;

    static {
        EnumC6209b enumC6209b = new EnumC6209b("INFLEXIBLE", 0);
        INFLEXIBLE = enumC6209b;
        EnumC6209b enumC6209b2 = new EnumC6209b("FLEXIBLE_UPPER_BOUND", 1);
        FLEXIBLE_UPPER_BOUND = enumC6209b2;
        EnumC6209b enumC6209b3 = new EnumC6209b("FLEXIBLE_LOWER_BOUND", 2);
        FLEXIBLE_LOWER_BOUND = enumC6209b3;
        EnumC6209b[] enumC6209bArr = {enumC6209b, enumC6209b2, enumC6209b3};
        $VALUES = enumC6209bArr;
        $ENTRIES = C17167h0.m21477e(enumC6209bArr);
    }

    public EnumC6209b() {
        throw null;
    }

    public static EnumC6209b valueOf(String str) {
        return (EnumC6209b) Enum.valueOf(EnumC6209b.class, str);
    }

    public static EnumC6209b[] values() {
        return (EnumC6209b[]) $VALUES.clone();
    }
}
