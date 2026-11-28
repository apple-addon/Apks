package M0;

import Ck.J;
import kotlin.Unit;
import p024b0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f11880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f11881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11883d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static g a() {
            return n.f11907b.a();
        }

        public static g b(g gVar) {
            if (gVar instanceof A) {
                A a10 = (A) gVar;
                if (a10.f11856t == F2.a.e()) {
                    a10.f11854r = null;
                    return gVar;
                }
            }
            if (gVar instanceof B) {
                B b10 = (B) gVar;
                if (b10.f11861i == F2.a.e()) {
                    b10.f11860h = null;
                    return gVar;
                }
            }
            g gVarG = n.g(gVar, null, false);
            gVarG.j();
            return gVarG;
        }

        public static Object c(J0 j10, p308oi.a aVar) {
            g a10;
            g gVarA = n.f11907b.a();
            if (gVarA instanceof A) {
                A a11 = (A) gVarA;
                if (a11.f11856t == F2.a.e()) {
                    p308oi.l<Object, Unit> lVar = a11.f11854r;
                    p308oi.l<Object, Unit> lVar2 = a11.f11855s;
                    try {
                        ((A) gVarA).f11854r = n.k(j10, lVar, true);
                        ((A) gVarA).f11855s = lVar2;
                        return aVar.invoke();
                    } finally {
                        a11.f11854r = lVar;
                        a11.f11855s = lVar2;
                    }
                }
            }
            if (gVarA == null || (gVarA instanceof C1640b)) {
                a10 = new A(gVarA instanceof C1640b ? (C1640b) gVarA : null, j10, null, true, false);
            } else {
                a10 = gVarA.u(j10);
            }
            try {
                g gVarJ = a10.j();
                try {
                    Object objInvoke = aVar.invoke();
                    g.q(gVarJ);
                    a10.c();
                    return objInvoke;
                } catch (Throwable th2) {
                    g.q(gVarJ);
                    throw th2;
                }
            } catch (Throwable th3) {
                a10.c();
                throw th3;
            }
        }

        public static void d(g gVar, g gVar2, p308oi.l lVar) {
            if (gVar != gVar2) {
                gVar2.getClass();
                g.q(gVar);
                gVar2.c();
            } else if (gVar instanceof A) {
                ((A) gVar).f11854r = lVar;
            } else if (gVar instanceof B) {
                ((B) gVar).f11860h = lVar;
            } else {
                throw new IllegalStateException(("Non-transparent snapshot was reused: " + gVar).toString());
            }
        }
    }

    public g(long j10, l lVar) {
        int iA;
        int iNumberOfTrailingZeros;
        this.f11880a = lVar;
        this.f11881b = j10;
        J j11 = n.f11906a;
        if (j10 != 0) {
            l lVarD = d();
            long[] jArr = lVarD.f11896d;
            if (jArr != null) {
                j10 = jArr[0];
            } else {
                long j12 = lVarD.f11894b;
                long j13 = lVarD.f11895c;
                if (j12 != 0) {
                    iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j12);
                } else {
                    long j14 = lVarD.f11893a;
                    if (j14 != 0) {
                        j13 += (long) 64;
                        iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j14);
                    }
                }
                j10 = ((long) iNumberOfTrailingZeros) + j13;
            }
            synchronized (n.f11908c) {
                iA = n.f11911f.a(j10);
            }
        } else {
            iA = -1;
        }
        this.f11883d = iA;
    }

    public static void q(g gVar) {
        n.f11907b.b(gVar);
    }

    public final void a() {
        synchronized (n.f11908c) {
            b();
            p();
            Unit unit = Unit.f62964a;
        }
    }

    public void b() {
        n.f11909d = n.f11909d.e(g());
    }

    public void c() {
        this.f11882c = true;
        synchronized (n.f11908c) {
            o();
            Unit unit = Unit.f62964a;
        }
    }

    public l d() {
        return this.f11880a;
    }

    public abstract p308oi.l<Object, Unit> e();

    public abstract boolean f();

    public long g() {
        return this.f11881b;
    }

    public int h() {
        return 0;
    }

    public abstract p308oi.l<Object, Unit> i();

    public final g j() {
        H0.p<g> pVar = n.f11907b;
        g gVarA = pVar.a();
        pVar.b(this);
        return gVarA;
    }

    public abstract void k();

    public abstract void l();

    public abstract void m();

    public abstract void n(w wVar);

    public final void o() {
        int i10 = this.f11883d;
        if (i10 >= 0) {
            n.u(i10);
            this.f11883d = -1;
        }
    }

    public void p() {
        o();
    }

    public void r(l lVar) {
        this.f11880a = lVar;
    }

    public void s(long j10) {
        this.f11881b = j10;
    }

    public void t(int i10) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    public abstract g u(p308oi.l<Object, Unit> lVar);
}
