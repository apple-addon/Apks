package S;

import F.C1100h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W f18615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f18616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f18618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f18619e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p252m1.Z f18620a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p252m1.y0 f18621b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f18622c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f18623d = true;

        public a(p252m1.Z z10, p252m1.y0 y0Var, long j10) {
            this.f18620a = z10;
            this.f18621b = y0Var;
            this.f18622c = j10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f18624a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f18625b;

        public b(boolean z10, boolean z11) {
            this.f18624a = z10;
            this.f18625b = z11;
        }
    }

    public M(W w, long j10, int i10, int i11, int i12) {
        this.f18615a = w;
        this.f18616b = j10;
        this.f18617c = i10;
        this.f18618d = i11;
        this.f18619e = i12;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0040  */
    public final a a(b bVar, boolean z10, int i10, int i11, int i12, int i13) {
        a aVar;
        p252m1.Z z11;
        C1100h c1100h;
        p252m1.y0 y0Var;
        if (bVar.f18625b) {
            W w = this.f18615a;
            w.getClass();
            int i14 = W.a.f18690a[w.f18683a.ordinal()];
            boolean z12 = true;
            if (i14 == 1 || i14 == 2) {
                aVar = null;
            } else {
                if (i14 != 3 && i14 != 4) {
                    throw new p020ai.n();
                }
                if (z10) {
                    z11 = w.f18684b;
                    c1100h = w.f18688f;
                    y0Var = w.f18685c;
                } else {
                    z11 = (i10 < -1 || i11 < 0) ? null : w.f18686d;
                    c1100h = w.f18689g;
                    y0Var = w.f18687e;
                }
                if (z11 == null) {
                    aVar = null;
                } else {
                    kotlin.jvm.internal.l.d(c1100h);
                    aVar = new a(z11, y0Var, c1100h.f3635a);
                }
            }
            if (aVar != null) {
                if (i10 < 0 || (i13 != 0 && (i12 - ((int) (aVar.f18622c >> 32)) < 0 || i13 >= Integer.MAX_VALUE))) {
                    z12 = false;
                }
                aVar.f18623d = z12;
                return aVar;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x005a, code lost:
    
        if ((((int) (r22 >> 32)) - ((int) (r12 >> 32))) < 0) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final S.M.b b(boolean r20, int r21, long r22, F.C1100h r24, int r25, int r26, int r27, boolean r28, boolean r29) {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: S.M.b(boolean, int, long, F.h, int, int, int, boolean, boolean):S.M$b");
    }
}
