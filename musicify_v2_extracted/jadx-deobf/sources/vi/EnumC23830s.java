package vi;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: vi.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC23830s {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC23830s[] $VALUES;

    /* JADX INFO: renamed from: IN */
    public static final EnumC23830s f79655IN;
    public static final EnumC23830s INVARIANT;
    public static final EnumC23830s OUT;

    static {
        EnumC23830s enumC23830s = new EnumC23830s("INVARIANT", 0);
        INVARIANT = enumC23830s;
        EnumC23830s enumC23830s2 = new EnumC23830s("IN", 1);
        f79655IN = enumC23830s2;
        EnumC23830s enumC23830s3 = new EnumC23830s("OUT", 2);
        OUT = enumC23830s3;
        EnumC23830s[] enumC23830sArr = {enumC23830s, enumC23830s2, enumC23830s3};
        $VALUES = enumC23830sArr;
        $ENTRIES = C17167h0.m21477e(enumC23830sArr);
    }

    public EnumC23830s() {
        throw null;
    }

    public static EnumC23830s valueOf(String str) {
        return (EnumC23830s) Enum.valueOf(EnumC23830s.class, str);
    }

    public static EnumC23830s[] values() {
        return (EnumC23830s[]) $VALUES.clone();
    }
}
