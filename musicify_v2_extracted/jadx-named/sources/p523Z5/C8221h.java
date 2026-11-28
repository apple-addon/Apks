package p523Z5;

import ai.C8537n;
import p708j6.EnumC19320f;

/* JADX INFO: renamed from: Z5.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8221h {

    /* JADX INFO: renamed from: Z5.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f28567a;

        static {
            int[] iArr = new int[EnumC19320f.values().length];
            try {
                iArr[EnumC19320f.FILL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC19320f.FIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f28567a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final double m10761a(int i10, int i11, int i12, int i13, EnumC19320f enumC19320f) {
        double d10 = ((double) i12) / ((double) i10);
        double d11 = ((double) i13) / ((double) i11);
        int i14 = a.f28567a[enumC19320f.ordinal()];
        if (i14 == 1) {
            return Math.max(d10, d11);
        }
        if (i14 == 2) {
            return Math.min(d10, d11);
        }
        throw new C8537n();
    }
}
