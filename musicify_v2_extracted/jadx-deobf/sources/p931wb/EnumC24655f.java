package p931wb;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: wb.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC24655f {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC24655f[] $VALUES;

    /* JADX INFO: renamed from: V1 */
    public static final EnumC24655f f84097V1;
    public static final EnumC24655f V1_5_Allways;
    public static final EnumC24655f V1_5_Automatic;

    /* JADX INFO: renamed from: V3 */
    public static final EnumC24655f f84098V3;

    static {
        EnumC24655f enumC24655f = new EnumC24655f("V1", 0);
        f84097V1 = enumC24655f;
        EnumC24655f enumC24655f2 = new EnumC24655f("V1_5_Allways", 1);
        V1_5_Allways = enumC24655f2;
        EnumC24655f enumC24655f3 = new EnumC24655f("V1_5_Automatic", 2);
        V1_5_Automatic = enumC24655f3;
        EnumC24655f enumC24655f4 = new EnumC24655f("V3", 3);
        f84098V3 = enumC24655f4;
        EnumC24655f[] enumC24655fArr = {enumC24655f, enumC24655f2, enumC24655f3, enumC24655f4};
        $VALUES = enumC24655fArr;
        $ENTRIES = C17167h0.m21477e(enumC24655fArr);
    }

    public EnumC24655f() {
        throw null;
    }

    public static EnumC24655f valueOf(String str) {
        return (EnumC24655f) Enum.valueOf(EnumC24655f.class, str);
    }

    public static EnumC24655f[] values() {
        return (EnumC24655f[]) $VALUES.clone();
    }
}
