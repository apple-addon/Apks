package p912v7;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: v7.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC23682G {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC23682G[] $VALUES;
    public static final EnumC23682G Compact;
    public static final EnumC23682G Wide;

    static {
        EnumC23682G enumC23682G = new EnumC23682G("Compact", 0);
        Compact = enumC23682G;
        EnumC23682G enumC23682G2 = new EnumC23682G("Wide", 1);
        Wide = enumC23682G2;
        EnumC23682G[] enumC23682GArr = {enumC23682G, enumC23682G2};
        $VALUES = enumC23682GArr;
        $ENTRIES = C17167h0.m21477e(enumC23682GArr);
    }

    public EnumC23682G() {
        throw null;
    }

    public static EnumC23682G valueOf(String str) {
        return (EnumC23682G) Enum.valueOf(EnumC23682G.class, str);
    }

    public static EnumC23682G[] values() {
        return (EnumC23682G[]) $VALUES.clone();
    }
}
