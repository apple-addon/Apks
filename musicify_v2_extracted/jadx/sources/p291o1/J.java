package p291o1;

import com.google.android.gms.internal.measurement.C4625j2;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f66529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f66530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f66531c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f66533e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f66534f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f66535g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f66536h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f66537i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f66538j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f66539k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f66540m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f66541n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f66542o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public O f66544q;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public E.d f66532d = E.d.Idle;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final T f66543p = new T(this);

    public J(E e10) {
        this.f66529a = e10;
    }

    public final AbstractC5558d0 a() {
        return this.f66529a.f66494i0.f66678d;
    }

    public final void b() {
        E.d dVar = this.f66529a.f66496j0.f66532d;
        if (dVar == E.d.LayingOut || dVar == E.d.LookaheadLayingOut) {
            if (this.f66543p.f66635d0) {
                g(true);
            } else {
                f(true);
            }
        }
        if (dVar == E.d.LookaheadLayingOut) {
            O o10 = this.f66544q;
            if (o10 == null || !o10.f66585X) {
                h(true);
            } else {
                i(true);
            }
        }
    }

    public final void c(long j10) {
        O o10 = this.f66544q;
        if (o10 != null) {
            E.d dVar = E.d.LookaheadMeasuring;
            J j11 = o10.f66593f;
            j11.f66532d = dVar;
            j11.f66533e = false;
            o10.f66589b0 = j10;
            E e10 = j11.f66529a;
            A0 snapshotObserver = I.a(e10).getSnapshotObserver();
            snapshotObserver.f66444a.c(e10, snapshotObserver.f66445b, o10.f66590c0);
            j11.f66534f = true;
            j11.f66535g = true;
            boolean zE = C4625j2.e(e10);
            T t9 = j11.f66543p;
            if (zE) {
                t9.f66630Y = true;
                t9.f66631Z = true;
            } else {
                t9.f66629X = true;
            }
            j11.f66532d = E.d.Idle;
        }
    }

    public final void d(int i10) {
        int i11 = this.l;
        this.l = i10;
        if ((i11 == 0) != (i10 == 0)) {
            E eH = this.f66529a.H();
            J j10 = eH != null ? eH.f66496j0 : null;
            if (j10 != null) {
                if (i10 == 0) {
                    j10.d(j10.l - 1);
                } else {
                    j10.d(j10.l + 1);
                }
            }
        }
    }

    public final void e(int i10) {
        int i11 = this.f66542o;
        this.f66542o = i10;
        if ((i11 == 0) != (i10 == 0)) {
            E eH = this.f66529a.H();
            J j10 = eH != null ? eH.f66496j0 : null;
            if (j10 != null) {
                if (i10 == 0) {
                    j10.e(j10.f66542o - 1);
                } else {
                    j10.e(j10.f66542o + 1);
                }
            }
        }
    }

    public final void f(boolean z10) {
        if (this.f66539k != z10) {
            this.f66539k = z10;
            if (z10 && !this.f66538j) {
                d(this.l + 1);
            } else {
                if (z10 || this.f66538j) {
                    return;
                }
                d(this.l - 1);
            }
        }
    }

    public final void g(boolean z10) {
        if (this.f66538j != z10) {
            this.f66538j = z10;
            if (z10 && !this.f66539k) {
                d(this.l + 1);
            } else {
                if (z10 || this.f66539k) {
                    return;
                }
                d(this.l - 1);
            }
        }
    }

    public final void h(boolean z10) {
        if (this.f66541n != z10) {
            this.f66541n = z10;
            if (z10 && !this.f66540m) {
                e(this.f66542o + 1);
            } else {
                if (z10 || this.f66540m) {
                    return;
                }
                e(this.f66542o - 1);
            }
        }
    }

    public final void i(boolean z10) {
        if (this.f66540m != z10) {
            this.f66540m = z10;
            if (z10 && !this.f66541n) {
                e(this.f66542o + 1);
            } else {
                if (z10 || this.f66541n) {
                    return;
                }
                e(this.f66542o - 1);
            }
        }
    }

    public final void j() {
        T t9 = this.f66543p;
        Object obj = t9.f66626U;
        E e10 = this.f66529a;
        J j10 = t9.f66637f;
        if ((obj != null || j10.a().d() != null) && t9.f66625T) {
            t9.f66625T = false;
            t9.f66626U = j10.a().d();
            E eH = e10.H();
            if (eH != null) {
                E.g0(eH, false, 7);
            }
        }
        O o10 = this.f66544q;
        if (o10 != null) {
            Object obj2 = o10.f66588a0;
            J j11 = o10.f66593f;
            if (obj2 == null) {
                N nL1 = j11.a().l1();
                l.d(nL1);
                if (nL1.f66571M.d() == null) {
                    return;
                }
            }
            if (o10.f66587Z) {
                o10.f66587Z = false;
                N nL2 = j11.a().l1();
                l.d(nL2);
                o10.f66588a0 = nL2.f66571M.d();
                if (C4625j2.e(e10)) {
                    E eH2 = e10.H();
                    if (eH2 != null) {
                        E.g0(eH2, false, 7);
                        return;
                    }
                    return;
                }
                E eH3 = e10.H();
                if (eH3 != null) {
                    E.e0(eH3, false, 7);
                }
            }
        }
    }
}
