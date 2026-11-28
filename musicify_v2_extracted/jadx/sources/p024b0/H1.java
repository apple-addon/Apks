package p024b0;

import E1.Y;
import O.D0;
import U0.d;
import p252m1.y0;
import p507z1.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H1 {

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34252a;

        static {
            int[] iArr = new int[D0.values().length];
            try {
                iArr[D0.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[D0.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f34252a = iArr;
        }
    }

    public static final d a(y0.a aVar, int i10, Y y10, Q q2, boolean z10, int i11) {
        d dVarC = q2 != null ? q2.c(y10.f3105b.b(i10)) : d.f21744e;
        int iX0 = aVar.x0(C3036q1.f34639a);
        float f10 = dVarC.f21745a;
        return d.b(dVarC, z10 ? (i11 - f10) - iX0 : f10, z10 ? i11 - f10 : iX0 + f10, 10);
    }
}
