package p558b0;

import p089E1.C0964Y;
import p293O.EnumC4150D0;
import p419U0.C6544d;
import p757m1.AbstractC20556y0;
import p985z1.C25659Q;

/* JADX INFO: renamed from: b0.H1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9604H1 {

    /* JADX INFO: renamed from: b0.H1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f34775a;

        static {
            int[] iArr = new int[EnumC4150D0.values().length];
            try {
                iArr[EnumC4150D0.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4150D0.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f34775a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final C6544d m13969a(AbstractC20556y0.a aVar, int i10, C0964Y c0964y, C25659Q c25659q, boolean z10, int i11) {
        C6544d c6544dM31972c = c25659q != null ? c25659q.m31972c(c0964y.f3109b.mo1645b(i10)) : C6544d.f22020e;
        int iMo6324x0 = aVar.mo6324x0(C9712q1.f35171a);
        float f10 = c6544dM31972c.f22021a;
        return C6544d.m8819b(c6544dM31972c, z10 ? (i11 - f10) - iMo6324x0 : f10, z10 ? i11 - f10 : iMo6324x0 + f10, 10);
    }
}
