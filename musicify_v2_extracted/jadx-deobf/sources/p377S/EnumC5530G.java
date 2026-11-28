package p377S;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: S.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC5530G {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC5530G[] $VALUES;
    public static final EnumC5530G Both;
    public static final EnumC5530G Horizontal;
    public static final EnumC5530G Vertical;

    static {
        EnumC5530G enumC5530G = new EnumC5530G("Vertical", 0);
        Vertical = enumC5530G;
        EnumC5530G enumC5530G2 = new EnumC5530G("Horizontal", 1);
        Horizontal = enumC5530G2;
        EnumC5530G enumC5530G3 = new EnumC5530G("Both", 2);
        Both = enumC5530G3;
        EnumC5530G[] enumC5530GArr = {enumC5530G, enumC5530G2, enumC5530G3};
        $VALUES = enumC5530GArr;
        $ENTRIES = C17167h0.m21477e(enumC5530GArr);
    }

    public EnumC5530G() {
        throw null;
    }

    public static EnumC5530G valueOf(String str) {
        return (EnumC5530G) Enum.valueOf(EnumC5530G.class, str);
    }

    public static EnumC5530G[] values() {
        return (EnumC5530G[]) $VALUES.clone();
    }
}
