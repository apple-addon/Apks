package p480X2;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: X2.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC7596G {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC7596G[] $VALUES;
    public static final EnumC7596G Gone;
    public static final EnumC7596G Invisible;
    public static final EnumC7596G Visible;

    static {
        EnumC7596G enumC7596G = new EnumC7596G("Visible", 0);
        Visible = enumC7596G;
        EnumC7596G enumC7596G2 = new EnumC7596G("Invisible", 1);
        Invisible = enumC7596G2;
        EnumC7596G enumC7596G3 = new EnumC7596G("Gone", 2);
        Gone = enumC7596G3;
        EnumC7596G[] enumC7596GArr = {enumC7596G, enumC7596G2, enumC7596G3};
        $VALUES = enumC7596GArr;
        $ENTRIES = C17167h0.m21477e(enumC7596GArr);
    }

    public EnumC7596G() {
        throw null;
    }

    public static EnumC7596G valueOf(String str) {
        return (EnumC7596G) Enum.valueOf(EnumC7596G.class, str);
    }

    public static EnumC7596G[] values() {
        return (EnumC7596G[]) $VALUES.clone();
    }
}
