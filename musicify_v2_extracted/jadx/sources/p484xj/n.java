package p484xj;

import p426uj.p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f84138a;

        static {
            int[] iArr = new int[p0.values().length];
            try {
                iArr[p0.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p0.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p0.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f84138a = iArr;
        }
    }

    public static final q a(p0 p0Var) {
        int i10 = a.f84138a[p0Var.ordinal()];
        if (i10 == 1) {
            return q.INV;
        }
        if (i10 == 2) {
            return q.IN;
        }
        if (i10 == 3) {
            return q.OUT;
        }
        throw new p020ai.n();
    }
}
