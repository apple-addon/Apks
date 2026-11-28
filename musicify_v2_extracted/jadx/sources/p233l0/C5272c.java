package p233l0;

import Ba.a0;
import E1.B;
import E1.C1058q;
import E1.L;
import E5.c;
import Nj.C1699g;
import Nj.I;
import Nj.InterfaceC1721r0;
import Qj.i0;
import Qj.o0;
import Qj.q0;
import U0.d;
import android.graphics.Rect;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p024b0.C3038r1;
import p024b0.C3041s1;
import p347qi.a;
import p507z1.Q;
import p507z1.W;

/* JADX INFO: renamed from: l0.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5272c extends A0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC1721r0 f63189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0 f63190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public o0 f63191d;

    @Override // E1.E
    public final void a() {
        C5312w0 c5312w0 = this.f62992a;
        if (c5312w0 == null) {
            return;
        }
        this.f63189b = c5312w0.f14366H ? C1699g.c(c5312w0.f2(), null, I.UNDISPATCHED, new C5310v0(c5312w0, new C5270b(null, this, c5312w0, null), null), 1) : null;
    }

    @Override // E1.E
    public final void b(L l, B b10, Q q2, C3041s1 c3041s1, d dVar, d dVar2) {
        C0 c10 = this.f63190c;
        if (c10 != null) {
            C5318z0 c5318z0 = c10.f63022m;
            synchronized (c5318z0.f63391c) {
                try {
                    c5318z0.f63398j = l;
                    c5318z0.l = b10;
                    c5318z0.f63399k = q2;
                    c5318z0.f63400m = dVar;
                    c5318z0.f63401n = dVar2;
                    if (c5318z0.f63393e || c5318z0.f63392d) {
                        c5318z0.a();
                    }
                    Unit unit = Unit.f62964a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // E1.E
    public final void c() throws Throwable {
        InterfaceC1721r0 interfaceC1721r0 = this.f63189b;
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.a(null);
        }
        this.f63189b = null;
        i0<Unit> i0VarK = k();
        if (i0VarK != null) {
            ((o0) i0VarK).h();
        }
    }

    @Override // E1.E
    public final void d(L l, L l10) {
        C0 c10 = this.f63190c;
        if (c10 != null) {
            boolean z10 = (W.c(c10.f63018h.f3072b, l10.f3072b) && l.c(c10.f63018h.f3073c, l10.f3073c)) ? false : true;
            c10.f63018h = l10;
            int size = c10.f63020j.size();
            for (int i10 = 0; i10 < size; i10++) {
                F0 f10 = (F0) ((WeakReference) c10.f63020j.get(i10)).get();
                if (f10 != null) {
                    f10.f63041g = l10;
                }
            }
            C5318z0 c5318z0 = c10.f63022m;
            synchronized (c5318z0.f63391c) {
                c5318z0.f63398j = null;
                c5318z0.l = null;
                c5318z0.f63399k = null;
                c5318z0.f63400m = null;
                c5318z0.f63401n = null;
                Unit unit = Unit.f62964a;
            }
            if (l.c(l, l10)) {
                if (z10) {
                    C5306t0 c5306t0 = c10.f63012b;
                    int iG = W.g(l10.f3072b);
                    int iF = W.f(l10.f3072b);
                    W w = c10.f63018h.f3073c;
                    int iG2 = w != null ? W.g(w.f86329a) : -1;
                    W w10 = c10.f63018h.f3073c;
                    c5306t0.b(iG, iF, iG2, w10 != null ? W.f(w10.f86329a) : -1);
                    return;
                }
                return;
            }
            if (l != null && (!l.c(l.f3071a.f86347b, l10.f3071a.f86347b) || (W.c(l.f3072b, l10.f3072b) && !l.c(l.f3073c, l10.f3073c)))) {
                C5306t0 c5306t1 = c10.f63012b;
                c5306t1.a().restartInput(c5306t1.f63377a);
                return;
            }
            int size2 = c10.f63020j.size();
            for (int i11 = 0; i11 < size2; i11++) {
                F0 f11 = (F0) ((WeakReference) c10.f63020j.get(i11)).get();
                if (f11 != null) {
                    L l11 = c10.f63018h;
                    C5306t0 c5306t2 = c10.f63012b;
                    if (f11.f63045k) {
                        f11.f63041g = l11;
                        if (f11.f63043i) {
                            c5306t2.a().updateExtractedText(c5306t2.f63377a, f11.f63042h, c.c(l11));
                        }
                        W w11 = l11.f3073c;
                        int iG3 = w11 != null ? W.g(w11.f86329a) : -1;
                        W w12 = l11.f3073c;
                        int iF2 = w12 != null ? W.f(w12.f86329a) : -1;
                        long j10 = l11.f3072b;
                        c5306t2.b(W.g(j10), W.f(j10), iG3, iF2);
                    }
                }
            }
        }
    }

    @Override // E1.E
    public final void g(L l, C1058q c1058q, C3038r1 c3038r1, a0 a0Var) {
        C5268a c5268a = new C5268a(l, this, c1058q, c3038r1, a0Var);
        C5312w0 c5312w0 = this.f62992a;
        if (c5312w0 == null) {
            return;
        }
        this.f63189b = c5312w0.f14366H ? C1699g.c(c5312w0.f2(), null, I.UNDISPATCHED, new C5310v0(c5312w0, new C5270b(c5268a, this, c5312w0, null), null), 1) : null;
    }

    @Override // E1.E
    public final void h(d dVar) {
        Rect rect;
        C0 c10 = this.f63190c;
        if (c10 != null) {
            c10.l = new Rect(a.b(dVar.f21745a), a.b(dVar.f21746b), a.b(dVar.f21747c), a.b(dVar.f21748d));
            if (!c10.f63020j.isEmpty() || (rect = c10.l) == null) {
                return;
            }
            c10.f63011a.requestRectangleOnScreen(new Rect(rect));
        }
    }

    @Override // p233l0.A0
    public final void i() {
        i0<Unit> i0VarK = k();
        if (i0VarK != null) {
            ((o0) i0VarK).a(Unit.f62964a);
        }
    }

    public final i0<Unit> k() {
        o0 o0Var = this.f63191d;
        if (o0Var != null) {
            return o0Var;
        }
        if (!p192j0.d.f59979a) {
            return null;
        }
        o0 o0VarB = q0.b(1, 0, Pj.a.DROP_LATEST, 2);
        this.f63191d = o0VarB;
        return o0VarB;
    }
}
