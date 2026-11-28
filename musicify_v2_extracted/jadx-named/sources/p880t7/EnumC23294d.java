package p880t7;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: t7.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC23294d {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC23294d[] $VALUES;
    public static final EnumC23294d Artwork;
    public static final EnumC23294d ExtendGradient;
    public static final EnumC23294d PageBackground;

    static {
        EnumC23294d enumC23294d = new EnumC23294d("PageBackground", 0);
        PageBackground = enumC23294d;
        EnumC23294d enumC23294d2 = new EnumC23294d("Artwork", 1);
        Artwork = enumC23294d2;
        EnumC23294d enumC23294d3 = new EnumC23294d("ExtendGradient", 2);
        ExtendGradient = enumC23294d3;
        EnumC23294d[] enumC23294dArr = {enumC23294d, enumC23294d2, enumC23294d3};
        $VALUES = enumC23294dArr;
        $ENTRIES = C17167h0.m21477e(enumC23294dArr);
    }

    public EnumC23294d() {
        throw null;
    }

    public static EnumC23294d valueOf(String str) {
        return (EnumC23294d) Enum.valueOf(EnumC23294d.class, str);
    }

    public static EnumC23294d[] values() {
        return (EnumC23294d[]) $VALUES.clone();
    }
}
