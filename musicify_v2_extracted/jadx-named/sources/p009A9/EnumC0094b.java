package p009A9;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: A9.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC0094b {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC0094b[] $VALUES;
    public static final EnumC0094b OFF;
    public static final EnumC0094b ON_PAGE_LOADED;
    public static final EnumC0094b ON_PAGE_LOADING;
    public static final EnumC0094b ON_PAGE_LOADING_ERROR;

    static {
        EnumC0094b enumC0094b = new EnumC0094b("OFF", 0);
        OFF = enumC0094b;
        EnumC0094b enumC0094b2 = new EnumC0094b("ON_PAGE_LOADING", 1);
        ON_PAGE_LOADING = enumC0094b2;
        EnumC0094b enumC0094b3 = new EnumC0094b("ON_PAGE_LOADED", 2);
        ON_PAGE_LOADED = enumC0094b3;
        EnumC0094b enumC0094b4 = new EnumC0094b("ON_PAGE_LOADING_ERROR", 3);
        ON_PAGE_LOADING_ERROR = enumC0094b4;
        EnumC0094b[] enumC0094bArr = {enumC0094b, enumC0094b2, enumC0094b3, enumC0094b4};
        $VALUES = enumC0094bArr;
        $ENTRIES = C17167h0.m21477e(enumC0094bArr);
    }

    public EnumC0094b() {
        throw null;
    }

    public static EnumC0094b valueOf(String str) {
        return (EnumC0094b) Enum.valueOf(EnumC0094b.class, str);
    }

    public static EnumC0094b[] values() {
        return (EnumC0094b[]) $VALUES.clone();
    }
}
