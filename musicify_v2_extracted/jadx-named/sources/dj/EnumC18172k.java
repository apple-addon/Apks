package dj;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: dj.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC18172k {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC18172k[] $VALUES;
    public static final EnumC18172k AFTER_DOT;
    public static final EnumC18172k BEGINNING;
    public static final EnumC18172k MIDDLE;

    static {
        EnumC18172k enumC18172k = new EnumC18172k("BEGINNING", 0);
        BEGINNING = enumC18172k;
        EnumC18172k enumC18172k2 = new EnumC18172k("MIDDLE", 1);
        MIDDLE = enumC18172k2;
        EnumC18172k enumC18172k3 = new EnumC18172k("AFTER_DOT", 2);
        AFTER_DOT = enumC18172k3;
        EnumC18172k[] enumC18172kArr = {enumC18172k, enumC18172k2, enumC18172k3};
        $VALUES = enumC18172kArr;
        $ENTRIES = C17167h0.m21477e(enumC18172kArr);
    }

    public EnumC18172k() {
        throw null;
    }

    public static EnumC18172k valueOf(String str) {
        return (EnumC18172k) Enum.valueOf(EnumC18172k.class, str);
    }

    public static EnumC18172k[] values() {
        return (EnumC18172k[]) $VALUES.clone();
    }
}
