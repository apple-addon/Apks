package p379S1;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: S1.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC5696U {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC5696U[] $VALUES;
    public static final EnumC5696U Inherit;
    public static final EnumC5696U SecureOff;
    public static final EnumC5696U SecureOn;

    static {
        EnumC5696U enumC5696U = new EnumC5696U("Inherit", 0);
        Inherit = enumC5696U;
        EnumC5696U enumC5696U2 = new EnumC5696U("SecureOn", 1);
        SecureOn = enumC5696U2;
        EnumC5696U enumC5696U3 = new EnumC5696U("SecureOff", 2);
        SecureOff = enumC5696U3;
        EnumC5696U[] enumC5696UArr = {enumC5696U, enumC5696U2, enumC5696U3};
        $VALUES = enumC5696UArr;
        $ENTRIES = C17167h0.m21477e(enumC5696UArr);
    }

    public EnumC5696U() {
        throw null;
    }

    public static EnumC5696U valueOf(String str) {
        return (EnumC5696U) Enum.valueOf(EnumC5696U.class, str);
    }

    public static EnumC5696U[] values() {
        return (EnumC5696U[]) $VALUES.clone();
    }
}
