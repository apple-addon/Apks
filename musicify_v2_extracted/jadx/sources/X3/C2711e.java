package X3;

import C3.C1007z;
import C3.L;
import C3.Q;
import C3.T;
import I3.C1290k;
import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;
import p509z3.W;

/* JADX INFO: renamed from: X3.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2711e implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f25580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f25581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y f25582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayDeque f25583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Surface f25584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p509z3.r f25585f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f25586g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public J.a f25587h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Executor f25588i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public n f25589j;

    /* JADX INFO: renamed from: X3.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p509z3.r f25590a;

        public a() {
        }
    }

    public C2711e(o oVar, p pVar, Q q2) {
        this.f25580a = oVar;
        this.f25581b = pVar;
        oVar.l = q2;
        this.f25582c = new y(new a(), oVar, pVar);
        this.f25583d = new ArrayDeque();
        this.f25585f = new p509z3.r(new z3.r.a());
        this.f25586g = com.google.android.exoplayer2.C.TIME_UNSET;
        this.f25587h = J.a.f25574a;
        this.f25588i = new ExecutorC2708b();
        this.f25589j = new C2709c();
    }

    @Override // X3.J
    public final void b() {
        throw new UnsupportedOperationException();
    }

    @Override // X3.J
    public final Surface c() {
        Surface surface = this.f25584e;
        surface.getClass();
        return surface;
    }

    @Override // X3.J
    public final void e(long j10) {
        throw new UnsupportedOperationException();
    }

    @Override // X3.J
    public final void f() {
        y yVar = this.f25582c;
        if (yVar.f25777h == com.google.android.exoplayer2.C.TIME_UNSET) {
            yVar.f25777h = Long.MIN_VALUE;
            yVar.f25778i = Long.MIN_VALUE;
        }
        yVar.f25779j = yVar.f25777h;
    }

    @Override // X3.J
    public final void g(List<Object> list) {
        throw new UnsupportedOperationException();
    }

    @Override // X3.J
    public final boolean h(boolean z10) {
        return this.f25580a.b(z10);
    }

    @Override // X3.J
    public final void i() {
        o oVar = this.f25580a;
        if (oVar.f25729e == 0) {
            oVar.f25729e = 1;
        }
    }

    @Override // X3.J
    public final boolean isEnded() {
        y yVar = this.f25582c;
        long j10 = yVar.f25779j;
        return j10 != com.google.android.exoplayer2.C.TIME_UNSET && yVar.f25778i == j10;
    }

    @Override // X3.J
    public final boolean isInitialized() {
        return true;
    }

    @Override // X3.J
    public final void j(float f10) {
        this.f25580a.h(f10);
    }

    @Override // X3.J
    public final void k(p509z3.r rVar, long j10, int i10, List list) {
        F3.m.y(list.isEmpty());
        int i11 = rVar.f86922v;
        p509z3.r rVar2 = this.f25585f;
        int i12 = rVar2.f86922v;
        y yVar = this.f25582c;
        int i13 = rVar.w;
        if (i11 != i12 || i13 != rVar2.w) {
            long j11 = yVar.f25777h;
            yVar.f25773d.a(j11 == com.google.android.exoplayer2.C.TIME_UNSET ? 0L : j11 + 1, new W(i11, i13));
        }
        float f10 = this.f25585f.f86925z;
        float f11 = rVar.f86925z;
        if (f11 != f10) {
            this.f25580a.f(f11);
        }
        this.f25585f = rVar;
        if (j10 != this.f25586g) {
            if (yVar.f25775f.f1837c == 0) {
                yVar.f25771b.e(i10);
                yVar.l = j10;
            } else {
                long j12 = yVar.f25777h;
                yVar.f25774e.a(j12 == com.google.android.exoplayer2.C.TIME_UNSET ? -4611686018427387904L : j12 + 1, Long.valueOf(j10));
            }
            this.f25586g = j10;
        }
    }

    @Override // X3.J
    public final void l() {
        this.f25581b.b();
        o oVar = this.f25580a;
        oVar.f25728d = false;
        oVar.f25733i = com.google.android.exoplayer2.C.TIME_UNSET;
        q qVar = oVar.f25726b;
        qVar.f25748d = false;
        q.a aVar = qVar.f25747c;
        if (aVar != null) {
            aVar.b();
        }
        qVar.a();
    }

    @Override // X3.J
    public final void m() {
        this.f25581b.b();
        this.f25580a.d();
    }

    @Override // X3.J
    public final void n(int i10) {
        q qVar = this.f25580a.f25726b;
        if (qVar.f25754j == i10) {
            return;
        }
        qVar.f25754j = i10;
        qVar.d(true);
    }

    @Override // X3.J
    public final void o() {
        this.f25584e = null;
        this.f25580a.g(null);
    }

    @Override // X3.J
    public final void p(Surface surface, L l) {
        this.f25584e = surface;
        this.f25580a.g(surface);
    }

    @Override // X3.J
    public final void q(boolean z10) {
        if (z10) {
            o oVar = this.f25580a;
            oVar.f25726b.b();
            oVar.f25732h = com.google.android.exoplayer2.C.TIME_UNSET;
            oVar.f25730f = com.google.android.exoplayer2.C.TIME_UNSET;
            oVar.f25729e = Math.min(oVar.f25729e, 1);
            oVar.f25733i = com.google.android.exoplayer2.C.TIME_UNSET;
            oVar.f25737n = false;
        }
        this.f25581b.b();
        y yVar = this.f25582c;
        C1007z c1007z = yVar.f25775f;
        c1007z.f1835a = 0;
        c1007z.f1836b = -1;
        c1007z.f1837c = 0;
        yVar.f25777h = com.google.android.exoplayer2.C.TIME_UNSET;
        yVar.f25778i = com.google.android.exoplayer2.C.TIME_UNSET;
        yVar.f25779j = com.google.android.exoplayer2.C.TIME_UNSET;
        T<Long> t9 = yVar.f25774e;
        if (t9.h() > 0) {
            F3.m.n(t9.h() > 0);
            while (t9.h() > 1) {
                t9.e();
            }
            Long lE = t9.e();
            lE.getClass();
            yVar.l = lE.longValue();
        }
        T<W> t10 = yVar.f25773d;
        if (t10.h() > 0) {
            F3.m.n(t10.h() > 0);
            while (t10.h() > 1) {
                t10.e();
            }
            W wE = t10.e();
            wE.getClass();
            t10.a(0L, wE);
        }
        this.f25583d.clear();
    }

    @Override // X3.J
    public final boolean r(long j10, C2715i.a aVar) {
        this.f25583d.add(aVar);
        y yVar = this.f25582c;
        C1007z c1007z = yVar.f25775f;
        int i10 = c1007z.f1837c;
        long[] jArr = c1007z.f1838d;
        if (i10 == jArr.length) {
            int length = jArr.length << 1;
            if (length < 0) {
                throw new IllegalStateException();
            }
            long[] jArr2 = new long[length];
            int length2 = jArr.length;
            int i11 = c1007z.f1835a;
            int i12 = length2 - i11;
            System.arraycopy(jArr, i11, jArr2, 0, i12);
            System.arraycopy(c1007z.f1838d, 0, jArr2, i12, i11);
            c1007z.f1835a = 0;
            c1007z.f1836b = c1007z.f1837c - 1;
            c1007z.f1838d = jArr2;
            c1007z.f1839e = length - 1;
        }
        int i13 = (c1007z.f1836b + 1) & c1007z.f1839e;
        c1007z.f1836b = i13;
        c1007z.f1838d[i13] = j10;
        c1007z.f1837c++;
        yVar.f25777h = j10;
        yVar.f25779j = com.google.android.exoplayer2.C.TIME_UNSET;
        this.f25588i.execute(new RunnableC2710d(this, 0));
        return true;
    }

    @Override // X3.J
    public final void render(long j10, long j11) throws J.c {
        try {
            this.f25582c.a(j10, j11);
        } catch (C1290k e10) {
            throw new J.c(e10, this.f25585f);
        }
    }

    @Override // X3.J
    public final void s(C2714h c2714h, Zf.h hVar) {
        this.f25587h = c2714h;
        this.f25588i = hVar;
    }

    @Override // X3.J
    public final void t(n nVar) {
        this.f25589j = nVar;
    }

    @Override // X3.J
    public final boolean u(p509z3.r rVar) {
        return true;
    }

    @Override // X3.J
    public final void v(boolean z10) {
        this.f25580a.c(z10);
    }

    @Override // X3.J
    public final void release() {
    }
}
