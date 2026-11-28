package p504Y6;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Y6.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC7941a {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC7941a[] $VALUES;
    public static final EnumC7941a APPLE_SUBSCRIBE;
    public static final EnumC7941a CARRIER_CHECK;
    public static final EnumC7941a GOOGLE_SUBSCRIBE;
    public static final EnumC7941a NAVIGATE;
    public static final EnumC7941a OPEN_EXTERNAL_LINK;
    public static final EnumC7941a PLAY;
    public static final EnumC7941a REFRESH;
    public static final EnumC7941a SHARE;

    static {
        EnumC7941a enumC7941a = new EnumC7941a("NAVIGATE", 0);
        NAVIGATE = enumC7941a;
        EnumC7941a enumC7941a2 = new EnumC7941a("OPEN_EXTERNAL_LINK", 1);
        OPEN_EXTERNAL_LINK = enumC7941a2;
        EnumC7941a enumC7941a3 = new EnumC7941a("PLAY", 2);
        PLAY = enumC7941a3;
        EnumC7941a enumC7941a4 = new EnumC7941a("REFRESH", 3);
        REFRESH = enumC7941a4;
        EnumC7941a enumC7941a5 = new EnumC7941a("SHARE", 4);
        SHARE = enumC7941a5;
        EnumC7941a enumC7941a6 = new EnumC7941a("CARRIER_CHECK", 5);
        CARRIER_CHECK = enumC7941a6;
        EnumC7941a enumC7941a7 = new EnumC7941a("APPLE_SUBSCRIBE", 6);
        APPLE_SUBSCRIBE = enumC7941a7;
        EnumC7941a enumC7941a8 = new EnumC7941a("GOOGLE_SUBSCRIBE", 7);
        GOOGLE_SUBSCRIBE = enumC7941a8;
        EnumC7941a[] enumC7941aArr = {enumC7941a, enumC7941a2, enumC7941a3, enumC7941a4, enumC7941a5, enumC7941a6, enumC7941a7, enumC7941a8};
        $VALUES = enumC7941aArr;
        $ENTRIES = C17167h0.m21477e(enumC7941aArr);
    }

    public EnumC7941a() {
        throw null;
    }

    public static EnumC7941a valueOf(String str) {
        return (EnumC7941a) Enum.valueOf(EnumC7941a.class, str);
    }

    public static EnumC7941a[] values() {
        return (EnumC7941a[]) $VALUES.clone();
    }
}
