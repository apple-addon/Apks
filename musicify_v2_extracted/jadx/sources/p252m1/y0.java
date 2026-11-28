package p252m1;

import O1.c;
import O1.j;
import O1.n;
import V0.M;
import Y0.e;
import kotlin.Unit;
import p291o1.Z;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class y0 implements InterfaceC5442e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f65019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f65020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f65021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f65022d = z0.f65028b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f65023e = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f65024a;

        /* JADX WARN: Multi-variable type inference failed */
        public static final void b(a aVar, y0 y0Var) {
            aVar.getClass();
            if (y0Var instanceof Z) {
                ((Z) y0Var).k(aVar.f65024a);
            }
        }

        public static void j(a aVar, y0 y0Var, long j10) {
            aVar.getClass();
            b(aVar, y0Var);
            y0Var.X(j.d(j10, y0Var.f65023e), 0.0f, null);
        }

        public static void k(a aVar, y0 y0Var, int i10, int i11) {
            long j10 = (((long) i10) << 32) | (((long) i11) & 4294967295L);
            if (aVar.f() == n.Ltr || aVar.g() == 0) {
                b(aVar, y0Var);
                y0Var.X(j.d(j10, y0Var.f65023e), 0.0f, null);
            } else {
                int iG = (aVar.g() - y0Var.f65019a) - ((int) (j10 >> 32));
                b(aVar, y0Var);
                y0Var.X(j.d((((long) iG) << 32) | (((long) ((int) (j10 & 4294967295L))) & 4294967295L), y0Var.f65023e), 0.0f, null);
            }
        }

        public static void l(a aVar, y0 y0Var, int i10, int i11) {
            z0.a aVar2 = z0.f65027a;
            long j10 = (((long) i10) << 32) | (((long) i11) & 4294967295L);
            if (aVar.f() == n.Ltr || aVar.g() == 0) {
                b(aVar, y0Var);
                y0Var.X(j.d(j10, y0Var.f65023e), 0.0f, aVar2);
            } else {
                int iG = (aVar.g() - y0Var.f65019a) - ((int) (j10 >> 32));
                b(aVar, y0Var);
                y0Var.X(j.d((((long) iG) << 32) | (((long) ((int) (j10 & 4294967295L))) & 4294967295L), y0Var.f65023e), 0.0f, aVar2);
            }
        }

        public static void m(a aVar, y0 y0Var, long j10) {
            z0.a aVar2 = z0.f65027a;
            if (aVar.f() == n.Ltr || aVar.g() == 0) {
                b(aVar, y0Var);
                y0Var.X(j.d(j10, y0Var.f65023e), 0.0f, aVar2);
            } else {
                int iG = (aVar.g() - y0Var.f65019a) - ((int) (j10 >> 32));
                b(aVar, y0Var);
                y0Var.X(j.d((((long) ((int) (j10 & 4294967295L))) & 4294967295L) | (((long) iG) << 32), y0Var.f65023e), 0.0f, aVar2);
            }
        }

        public static void n(a aVar, y0 y0Var, long j10, e eVar) {
            if (aVar.f() == n.Ltr || aVar.g() == 0) {
                b(aVar, y0Var);
                y0Var.W(j.d(j10, y0Var.f65023e), 0.0f, eVar);
            } else {
                int iG = (aVar.g() - y0Var.f65019a) - ((int) (j10 >> 32));
                b(aVar, y0Var);
                y0Var.W(j.d((((long) ((int) (j10 & 4294967295L))) & 4294967295L) | (((long) iG) << 32), y0Var.f65023e), 0.0f, eVar);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void p(a aVar, y0 y0Var, int i10, int i11, l lVar, int i12) {
            if ((i12 & 8) != 0) {
                lVar = z0.f65027a;
            }
            aVar.o(y0Var, i10, i11, 0.0f, lVar);
        }

        public static void q(a aVar, y0 y0Var, long j10) {
            z0.a aVar2 = z0.f65027a;
            aVar.getClass();
            b(aVar, y0Var);
            y0Var.X(j.d(j10, y0Var.f65023e), 0.0f, aVar2);
        }

        public float d(F0 f10) {
            return Float.NaN;
        }

        public abstract n f();

        public abstract int g();

        @Override // O1.c
        public float getDensity() {
            return 1.0f;
        }

        public final void h(y0 y0Var, int i10, int i11, float f10) {
            b(this, y0Var);
            y0Var.X(j.d((((long) i11) & 4294967295L) | (((long) i10) << 32), y0Var.f65023e), f10, null);
        }

        public final void o(y0 y0Var, int i10, int i11, float f10, l<? super M, Unit> lVar) {
            b(this, y0Var);
            y0Var.X(j.d((((long) i11) & 4294967295L) | (((long) i10) << 32), y0Var.f65023e), f10, lVar);
        }

        @Override // O1.c
        public float y1() {
            return 1.0f;
        }
    }

    public y0() {
        long j10 = 0;
        this.f65021c = (j10 & 4294967295L) | (j10 << 32);
    }

    public int Q() {
        return (int) (this.f65021c & 4294967295L);
    }

    public int T() {
        return (int) (this.f65021c >> 32);
    }

    public final void V() {
        this.f65019a = p425ui.j.h((int) (this.f65021c >> 32), O1.a.j(this.f65022d), O1.a.h(this.f65022d));
        int iH = p425ui.j.h((int) (this.f65021c & 4294967295L), O1.a.i(this.f65022d), O1.a.g(this.f65022d));
        this.f65020b = iH;
        int i10 = this.f65019a;
        long j10 = this.f65021c;
        this.f65023e = (((long) ((i10 - ((int) (j10 >> 32))) / 2)) << 32) | (4294967295L & ((long) ((iH - ((int) (j10 & 4294967295L))) / 2)));
    }

    public void W(long j10, float f10, e eVar) {
        X(j10, f10, null);
    }

    public abstract void X(long j10, float f10, l<? super M, Unit> lVar);

    public final void Y(long j10) {
        if (O1.l.b(this.f65021c, j10)) {
            return;
        }
        this.f65021c = j10;
        V();
    }

    public final void Z(long j10) {
        if (O1.a.b(this.f65022d, j10)) {
            return;
        }
        this.f65022d = j10;
        V();
    }
}
