package p994zb;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: zb.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC25778f {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC25778f[] $VALUES;
    public static final EnumC25778f Begin;
    public static final EnumC25778f Download;
    public static final EnumC25778f Renew;

    /* JADX INFO: renamed from: zb.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f89268a;

        static {
            int[] iArr = new int[EnumC25778f.values().length];
            try {
                iArr[EnumC25778f.Begin.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC25778f.Download.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC25778f.Renew.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f89268a = iArr;
        }
    }

    static {
        EnumC25778f enumC25778f = new EnumC25778f("Begin", 0);
        Begin = enumC25778f;
        EnumC25778f enumC25778f2 = new EnumC25778f("Download", 1);
        Download = enumC25778f2;
        EnumC25778f enumC25778f3 = new EnumC25778f("Renew", 2);
        Renew = enumC25778f3;
        EnumC25778f[] enumC25778fArr = {enumC25778f, enumC25778f2, enumC25778f3};
        $VALUES = enumC25778fArr;
        $ENTRIES = C17167h0.m21477e(enumC25778fArr);
    }

    public EnumC25778f() {
        throw null;
    }

    public static EnumC25778f valueOf(String str) {
        return (EnumC25778f) Enum.valueOf(EnumC25778f.class, str);
    }

    public static EnumC25778f[] values() {
        return (EnumC25778f[]) $VALUES.clone();
    }
}
