package p259M6;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: M6.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3649b {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC3649b[] $VALUES;
    public static final EnumC3649b ASSET;
    public static final EnumC3649b LYRICS;

    static {
        EnumC3649b enumC3649b = new EnumC3649b("ASSET", 0);
        ASSET = enumC3649b;
        EnumC3649b enumC3649b2 = new EnumC3649b("LYRICS", 1);
        LYRICS = enumC3649b2;
        EnumC3649b[] enumC3649bArr = {enumC3649b, enumC3649b2};
        $VALUES = enumC3649bArr;
        $ENTRIES = C17167h0.m21477e(enumC3649bArr);
    }

    public EnumC3649b() {
        throw null;
    }

    public static EnumC3649b valueOf(String str) {
        return (EnumC3649b) Enum.valueOf(EnumC3649b.class, str);
    }

    public static EnumC3649b[] values() {
        return (EnumC3649b[]) $VALUES.clone();
    }
}
