package vi;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: vi.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC23831t {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC23831t[] $VALUES;
    public static final EnumC23831t INTERNAL;
    public static final EnumC23831t PRIVATE;
    public static final EnumC23831t PROTECTED;
    public static final EnumC23831t PUBLIC;

    static {
        EnumC23831t enumC23831t = new EnumC23831t("PUBLIC", 0);
        PUBLIC = enumC23831t;
        EnumC23831t enumC23831t2 = new EnumC23831t("PROTECTED", 1);
        PROTECTED = enumC23831t2;
        EnumC23831t enumC23831t3 = new EnumC23831t("INTERNAL", 2);
        INTERNAL = enumC23831t3;
        EnumC23831t enumC23831t4 = new EnumC23831t("PRIVATE", 3);
        PRIVATE = enumC23831t4;
        EnumC23831t[] enumC23831tArr = {enumC23831t, enumC23831t2, enumC23831t3, enumC23831t4};
        $VALUES = enumC23831tArr;
        $ENTRIES = C17167h0.m21477e(enumC23831tArr);
    }

    public EnumC23831t() {
        throw null;
    }

    public static EnumC23831t valueOf(String str) {
        return (EnumC23831t) Enum.valueOf(EnumC23831t.class, str);
    }

    public static EnumC23831t[] values() {
        return (EnumC23831t[]) $VALUES.clone();
    }
}
