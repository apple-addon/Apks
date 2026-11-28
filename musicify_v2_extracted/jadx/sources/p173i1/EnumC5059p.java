package p173i1;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: i1.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC5059p {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC5059p[] $VALUES;
    public static final EnumC5059p Final;
    public static final EnumC5059p Initial;
    public static final EnumC5059p Main;

    static {
        EnumC5059p enumC5059p = new EnumC5059p("Initial", 0);
        Initial = enumC5059p;
        EnumC5059p enumC5059p2 = new EnumC5059p("Main", 1);
        Main = enumC5059p2;
        EnumC5059p enumC5059p3 = new EnumC5059p("Final", 2);
        Final = enumC5059p3;
        EnumC5059p[] enumC5059pArr = {enumC5059p, enumC5059p2, enumC5059p3};
        $VALUES = enumC5059pArr;
        $ENTRIES = C4609h0.e(enumC5059pArr);
    }

    public EnumC5059p() {
        throw null;
    }

    public static EnumC5059p valueOf(String str) {
        return (EnumC5059p) Enum.valueOf(EnumC5059p.class, str);
    }

    public static EnumC5059p[] values() {
        return (EnumC5059p[]) $VALUES.clone();
    }
}
