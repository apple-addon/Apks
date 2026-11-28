package J4;

import C3.C1005x;
import C3.InterfaceC0989g;
import Uf.C2493t;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import p509z3.C7059w;

/* JADX INFO: renamed from: J4.b2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1377b2 extends G2 {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final A1.b f8439G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final A1.b.InterfaceC0072b f8440H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final Uf.A<String, C1452q2.e> f8441I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final Uf.A<C1452q2.d, String> f8442J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final int f8443K;

    public C1377b2(A1.b bVar, Context context, String str, p509z3.F f10, PendingIntent pendingIntent, Uf.l0 l0Var, Uf.l0 l0Var2, Uf.l0 l0Var3, A1.b.InterfaceC0072b interfaceC0072b, Bundle bundle, Bundle bundle2, InterfaceC0989g interfaceC0989g, boolean z10, boolean z11) {
        super(bVar, context, str, f10, pendingIntent, l0Var, l0Var2, l0Var3, interfaceC0072b, bundle, bundle2, interfaceC0989g, z10, z11);
        this.f8439G = bVar;
        this.f8440H = interfaceC0072b;
        this.f8443K = 2;
        this.f8441I = new Uf.A<>();
        this.f8442J = new Uf.A<>();
    }

    public static C1468u C(A1.a aVar, C1452q2.f fVar) {
        if (fVar.f8962a.isEmpty()) {
            return new C1468u(-2, SystemClock.elapsedRealtime(), aVar, new t4("no error message provided", -2, Bundle.EMPTY), null, 4);
        }
        Uf.E<C7059w> e10 = fVar.f8962a;
        return C1468u.d(Uf.E.E(e10.get(Math.max(0, Math.min(fVar.f8963b, e10.size() - 1)))), aVar);
    }

    public static void D(C1377b2 c1377b2, Runnable runnable) {
        C3.d0.S(c1377b2.l, runnable);
    }

    public static <T> T J(Future<T> future) {
        F3.m.y(future.isDone());
        try {
            return future.get();
        } catch (InterruptedException | CancellationException | ExecutionException e10) {
            C1005x.h("Library operation failed", e10);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void K(int i10, C1468u c1468u) {
        if (c1468u.f9023a == 0) {
            Uf.E e10 = (Uf.E) c1468u.f9025c;
            e10.getClass();
            if (e10.size() <= i10) {
                return;
            }
            throw new IllegalStateException("Invalid size=" + e10.size() + ", pageSize=" + i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0045 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0047  */
    public final void E(C1452q2.e eVar, C1468u<?> c1468u) {
        int i10 = this.f8443K;
        if (i10 == 0 || eVar.f8958b != 0) {
            return;
        }
        int i11 = c1468u.f9023a;
        C1373a3 c1373a3 = this.f8084h;
        if (i11 == -102 || i11 == -105) {
            boolean z10 = i10 == 1;
            c1373a3.getClass();
            int iG = C1463t.g(i11);
            C1373a3.e eVar2 = c1373a3.f8402t;
            if (eVar2 == null || eVar2.f8424b != iG) {
                t4 t4Var = c1468u.f9028f;
                String str = t4Var != null ? t4Var.f9016b : "no error message provided";
                Bundle bundle = Bundle.EMPTY;
                A1.a aVar = c1468u.f9027e;
                if (aVar != null) {
                    Bundle bundle2 = aVar.f7985a;
                    if (bundle2.containsKey("android.media.extras.ERROR_RESOLUTION_ACTION_INTENT")) {
                        bundle = bundle2;
                    } else if (t4Var != null) {
                        bundle = t4Var.f9017c;
                    }
                } else if (t4Var != null) {
                    bundle = t4Var.f9017c;
                }
                c1373a3.f8402t = new C1373a3.e(z10, iG, str, bundle);
                c1373a3.N(c1373a3.f8389f.f8095t);
            }
        }
        if (i11 != 0 || c1373a3.f8402t == null) {
            return;
        }
        c1373a3.f8402t = null;
        c1373a3.N(c1373a3.f8389f.f8095t);
    }

    public final Zf.q<C1468u<Uf.E<C7059w>>> F(final C1452q2.e eVar, String str, int i10, final int i11, A1.a aVar) {
        C1452q2.e eVarI;
        int i12 = 1;
        if (!Objects.equals(str, "androidx.media3.session.recent.root")) {
            final Zf.q<C1468u<Uf.E<C7059w>>> qVarN = this.f8440H.n(this.f8439G, z(eVar), str, i10, i11, aVar);
            qVarN.o(new Runnable() { // from class: J4.S1
                @Override // java.lang.Runnable
                public final void run() {
                    C1377b2 c1377b2 = this.f8259a;
                    c1377b2.getClass();
                    C1468u<?> c1468u = (C1468u) C1377b2.J(qVarN);
                    if (c1468u != null) {
                        c1377b2.E(eVar, c1468u);
                        C1377b2.K(i11, c1468u);
                    }
                }
            }, new U1(this));
            return qVarN;
        }
        if (this.f8084h.f8396n == null) {
            return Zf.m.j1(C1468u.b(-6));
        }
        if (this.f8095t.getPlaybackState() == 1) {
            if (this.f8073A && (eVarI = i()) != null) {
                eVar = eVarI;
            }
            Zf.q qVarM5b = this.f8440H.m5b((C1452q2) this.f8439G, eVar);
            I3.F f10 = new I3.F(aVar, i12);
            Zf.h hVar = Zf.h.INSTANCE;
            return Zf.m.h1(Zf.m.k1(qVarM5b, f10, hVar), new A6.g(aVar, 4), hVar);
        }
        C7059w.c.a aVar2 = new C7059w.c.a();
        Uf.m0 m0Var = Uf.m0.f22823g;
        Uf.E.b bVar = Uf.E.f22670b;
        Uf.l0 l0Var = Uf.l0.f22820e;
        List list = Collections.EMPTY_LIST;
        Uf.l0 l0Var2 = Uf.l0.f22820e;
        C7059w.f.a aVar3 = new C7059w.f.a();
        C7059w.h hVar2 = C7059w.h.f87090d;
        z3.y.a aVar4 = new z3.y.a();
        aVar4.f87219r = Boolean.FALSE;
        aVar4.f87220s = Boolean.TRUE;
        return Zf.m.j1(C1468u.d(Uf.E.E(new C7059w("androidx.media3.session.recent.item", new C7059w.d(aVar2), null, new C7059w.f(aVar3), new p509z3.y(aVar4), hVar2)), aVar));
    }

    public final Zf.q<C1468u<C7059w>> G(C1452q2.e eVar, A1.a aVar) {
        if (aVar == null || !aVar.f7986b || !G2.q(eVar)) {
            return this.f8440H.m(this.f8439G, z(eVar), aVar);
        }
        if (this.f8084h.f8396n == null) {
            return Zf.m.j1(C1468u.b(-6));
        }
        C7059w.c.a aVar2 = new C7059w.c.a();
        Uf.m0 m0Var = Uf.m0.f22823g;
        Uf.E.b bVar = Uf.E.f22670b;
        Uf.l0 l0Var = Uf.l0.f22820e;
        List list = Collections.EMPTY_LIST;
        Uf.l0 l0Var2 = Uf.l0.f22820e;
        C7059w.f.a aVar3 = new C7059w.f.a();
        C7059w.h hVar = C7059w.h.f87090d;
        z3.y.a aVar4 = new z3.y.a();
        aVar4.f87219r = Boolean.TRUE;
        aVar4.f87220s = Boolean.FALSE;
        return Zf.m.j1(C1468u.c(new C7059w("androidx.media3.session.recent.root", new C7059w.d(aVar2), null, new C7059w.f(aVar3), new p509z3.y(aVar4), hVar), aVar));
    }

    public final Zf.q<C1468u<Void>> H(final C1452q2.e eVar, final String str, A1.a aVar) {
        C1452q2.d dVar = eVar.f8960d;
        dVar.getClass();
        synchronized (this) {
            this.f8442J.j(dVar, str);
            this.f8441I.j(str, eVar);
        }
        final Zf.v vVarG = this.f8440H.g(aVar, this.f8439G, z(eVar), str);
        vVarG.o(new Runnable() { // from class: J4.V1
            @Override // java.lang.Runnable
            public final void run() {
                C1377b2 c1377b2 = this.f8303a;
                c1377b2.getClass();
                C1468u c1468u = (C1468u) C1377b2.J(vVarG);
                if (c1468u == null || c1468u.f9023a != 0) {
                    c1377b2.I(eVar, str);
                }
            }
        }, new U1(this));
        return vVarG;
    }

    public final synchronized void I(C1452q2.e eVar, String str) {
        C1452q2.d dVar = eVar.f8960d;
        dVar.getClass();
        this.f8441I.remove(str, eVar);
        this.f8442J.remove(dVar, str);
    }

    @Override // J4.G2
    public final ServiceC1438n3 c(K4.A.h hVar) {
        R1 r10 = new R1(this);
        r10.l(hVar);
        return r10;
    }

    @Override // J4.G2
    public final Uf.l0 h() {
        ServiceC1438n3 serviceC1438n3;
        Uf.l0 l0VarH = super.h();
        synchronized (this.f8077a) {
            serviceC1438n3 = this.f8098x;
        }
        R1 r10 = (R1) serviceC1438n3;
        if (r10 == null) {
            return l0VarH;
        }
        Uf.E<C1452q2.e> eF = r10.l.f();
        Uf.E.a aVarU = Uf.E.u(eF.size() + l0VarH.f22822d);
        aVarU.e(l0VarH);
        aVarU.e(eF);
        return aVarU.g();
    }

    @Override // J4.G2
    public final boolean n(C1452q2.e eVar) {
        ServiceC1438n3 serviceC1438n3;
        if (super.n(eVar)) {
            return true;
        }
        synchronized (this.f8077a) {
            serviceC1438n3 = this.f8098x;
        }
        R1 r10 = (R1) serviceC1438n3;
        return r10 != null && r10.l.k(eVar);
    }

    @Override // J4.G2
    public final void u(C1452q2.e eVar) {
        Set setUnmodifiableSet;
        C1452q2.d dVar = eVar.f8960d;
        dVar.getClass();
        synchronized (this) {
            try {
                Uf.A<C1452q2.d, String> a10 = this.f8442J;
                Collection<String> collectionRemove = a10.f22742e.remove(dVar);
                if (collectionRemove == null) {
                    setUnmodifiableSet = Collections.EMPTY_SET;
                } else {
                    C2493t c2493tD = C2493t.d(a10.f22663g);
                    c2493tD.addAll(collectionRemove);
                    a10.f22743f -= collectionRemove.size();
                    collectionRemove.clear();
                    setUnmodifiableSet = Collections.unmodifiableSet(c2493tD);
                }
                Iterator it = setUnmodifiableSet.iterator();
                while (it.hasNext()) {
                    this.f8441I.remove((String) it.next(), eVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        super.u(eVar);
    }
}
