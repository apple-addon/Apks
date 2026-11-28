package p196J4;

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
import p006A6.C0081g;
import p047C3.C0519d0;
import p047C3.C0550x;
import p047C3.InterfaceC0524g;
import p112F3.C1255m;
import p174I3.C2186F;
import p217K4.C3202A;
import p434Uf.AbstractC6765E;
import p434Uf.C6761A;
import p434Uf.C6809l0;
import p434Uf.C6811m0;
import p434Uf.C6824t;
import p533Zf.C8293m;
import p533Zf.C8302v;
import p533Zf.EnumC8288h;
import p533Zf.InterfaceFutureC8297q;
import p987z3.C25744w;
import p987z3.C25746y;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.b2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2677b2 extends C2572G2 {

    /* JADX INFO: renamed from: G */
    public final AbstractServiceC2541A1.b f8534G;

    /* JADX INFO: renamed from: H */
    public final AbstractServiceC2541A1.b.InterfaceC25967b f8535H;

    /* JADX INFO: renamed from: I */
    public final C6761A<String, C2767q2.e> f8536I;

    /* JADX INFO: renamed from: J */
    public final C6761A<C2767q2.d, String> f8537J;

    /* JADX INFO: renamed from: K */
    public final int f8538K;

    public C2677b2(AbstractServiceC2541A1.b bVar, Context context, String str, InterfaceC25705F interfaceC25705F, PendingIntent pendingIntent, C6809l0 c6809l0, C6809l0 c6809l1, C6809l0 c6809l2, AbstractServiceC2541A1.b.InterfaceC25967b interfaceC25967b, Bundle bundle, Bundle bundle2, InterfaceC0524g interfaceC0524g, boolean z10, boolean z11) {
        super(bVar, context, str, interfaceC25705F, pendingIntent, c6809l0, c6809l1, c6809l2, interfaceC25967b, bundle, bundle2, interfaceC0524g, z10, z11);
        this.f8534G = bVar;
        this.f8535H = interfaceC25967b;
        this.f8538K = 2;
        this.f8536I = new C6761A<>();
        this.f8537J = new C6761A<>();
    }

    /* JADX INFO: renamed from: C */
    public static C2788u m4311C(AbstractServiceC2541A1.a aVar, C2767q2.f fVar) {
        if (fVar.f9070a.isEmpty()) {
            return new C2788u(-2, SystemClock.elapsedRealtime(), aVar, new C2787t4("no error message provided", -2, Bundle.EMPTY), null, 4);
        }
        AbstractC6765E<C25744w> abstractC6765E = fVar.f9070a;
        return C2788u.m4648d(AbstractC6765E.m9119E(abstractC6765E.get(Math.max(0, Math.min(fVar.f9071b, abstractC6765E.size() - 1)))), aVar);
    }

    /* JADX INFO: renamed from: D */
    public static void m4312D(C2677b2 c2677b2, Runnable runnable) {
        C0519d0.m974S(c2677b2.f8179l, runnable);
    }

    /* JADX INFO: renamed from: J */
    public static <T> T m4313J(Future<T> future) {
        C1255m.m2211y(future.isDone());
        try {
            return future.get();
        } catch (InterruptedException | CancellationException | ExecutionException e10) {
            C0550x.m1063h("Library operation failed", e10);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: K */
    public static void m4314K(int i10, C2788u c2788u) {
        if (c2788u.f9132a == 0) {
            AbstractC6765E abstractC6765E = (AbstractC6765E) c2788u.f9134c;
            abstractC6765E.getClass();
            if (abstractC6765E.size() <= i10) {
                return;
            }
            throw new IllegalStateException("Invalid size=" + abstractC6765E.size() + ", pageSize=" + i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0045 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0047  */
    /* JADX INFO: renamed from: E */
    public final void m4315E(C2767q2.e eVar, C2788u<?> c2788u) {
        int i10 = this.f8538K;
        if (i10 == 0 || eVar.f9066b != 0) {
            return;
        }
        int i11 = c2788u.f9132a;
        C2672a3 c2672a3 = this.f8175h;
        if (i11 == -102 || i11 == -105) {
            boolean z10 = i10 == 1;
            c2672a3.getClass();
            int iM4624g = C2782t.m4624g(i11);
            C2672a3.e eVar2 = c2672a3.f8496t;
            if (eVar2 == null || eVar2.f8519b != iM4624g) {
                C2787t4 c2787t4 = c2788u.f9137f;
                String str = c2787t4 != null ? c2787t4.f9124b : "no error message provided";
                Bundle bundle = Bundle.EMPTY;
                AbstractServiceC2541A1.a aVar = c2788u.f9136e;
                if (aVar != null) {
                    Bundle bundle2 = aVar.f8076a;
                    if (bundle2.containsKey("android.media.extras.ERROR_RESOLUTION_ACTION_INTENT")) {
                        bundle = bundle2;
                    } else if (c2787t4 != null) {
                        bundle = c2787t4.f9125c;
                    }
                } else if (c2787t4 != null) {
                    bundle = c2787t4.f9125c;
                }
                c2672a3.f8496t = new C2672a3.e(z10, iM4624g, str, bundle);
                c2672a3.m4267N(c2672a3.f8482f.f8187t);
            }
        }
        if (i11 != 0 || c2672a3.f8496t == null) {
            return;
        }
        c2672a3.f8496t = null;
        c2672a3.m4267N(c2672a3.f8482f.f8187t);
    }

    /* JADX INFO: renamed from: F */
    public final InterfaceFutureC8297q<C2788u<AbstractC6765E<C25744w>>> m4316F(final C2767q2.e eVar, String str, int i10, final int i11, AbstractServiceC2541A1.a aVar) {
        C2767q2.e eVarM4219i;
        int i12 = 1;
        if (!Objects.equals(str, "androidx.media3.session.recent.root")) {
            final InterfaceFutureC8297q<C2788u<AbstractC6765E<C25744w>>> interfaceFutureC8297qMo4065n = this.f8535H.mo4065n(this.f8534G, m4235z(eVar), str, i10, i11, aVar);
            interfaceFutureC8297qMo4065n.mo8594o(new Runnable() { // from class: J4.S1
                @Override // java.lang.Runnable
                public final void run() {
                    C2677b2 c2677b2 = this.f8352a;
                    c2677b2.getClass();
                    C2788u<?> c2788u = (C2788u) C2677b2.m4313J(interfaceFutureC8297qMo4065n);
                    if (c2788u != null) {
                        c2677b2.m4315E(eVar, c2788u);
                        C2677b2.m4314K(i11, c2788u);
                    }
                }
            }, new ExecutorC2640U1(this));
            return interfaceFutureC8297qMo4065n;
        }
        if (this.f8175h.f8490n == null) {
            return C8293m.m10849j1(C2788u.m4646b(-6));
        }
        if (this.f8187t.getPlaybackState() == 1) {
            if (this.f8164A && (eVarM4219i = m4219i()) != null) {
                eVar = eVarM4219i;
            }
            InterfaceFutureC8297q interfaceFutureC8297qM4596b = this.f8535H.m4596b((C2767q2) this.f8534G, eVar);
            C2186F c2186f = new C2186F(aVar, i12);
            EnumC8288h enumC8288h = EnumC8288h.INSTANCE;
            return C8293m.m10847h1(C8293m.m10850k1(interfaceFutureC8297qM4596b, c2186f, enumC8288h), new C0081g(aVar, 4), enumC8288h);
        }
        C25744w.c.a aVar2 = new C25744w.c.a();
        C6811m0 c6811m0 = C6811m0.f23115g;
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        C6809l0 c6809l0 = C6809l0.f23112e;
        List list = Collections.EMPTY_LIST;
        C6809l0 c6809l1 = C6809l0.f23112e;
        C25744w.f.a aVar3 = new C25744w.f.a();
        C25744w.h hVar = C25744w.h.f89030d;
        C25746y.a aVar4 = new C25746y.a();
        aVar4.f89163r = Boolean.FALSE;
        aVar4.f89164s = Boolean.TRUE;
        return C8293m.m10849j1(C2788u.m4648d(AbstractC6765E.m9119E(new C25744w("androidx.media3.session.recent.item", new C25744w.d(aVar2), null, new C25744w.f(aVar3), new C25746y(aVar4), hVar)), aVar));
    }

    /* JADX INFO: renamed from: G */
    public final InterfaceFutureC8297q<C2788u<C25744w>> m4317G(C2767q2.e eVar, AbstractServiceC2541A1.a aVar) {
        if (aVar == null || !aVar.f8077b || !C2572G2.m4210q(eVar)) {
            return this.f8535H.mo4064m(this.f8534G, m4235z(eVar), aVar);
        }
        if (this.f8175h.f8490n == null) {
            return C8293m.m10849j1(C2788u.m4646b(-6));
        }
        C25744w.c.a aVar2 = new C25744w.c.a();
        C6811m0 c6811m0 = C6811m0.f23115g;
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        C6809l0 c6809l0 = C6809l0.f23112e;
        List list = Collections.EMPTY_LIST;
        C6809l0 c6809l1 = C6809l0.f23112e;
        C25744w.f.a aVar3 = new C25744w.f.a();
        C25744w.h hVar = C25744w.h.f89030d;
        C25746y.a aVar4 = new C25746y.a();
        aVar4.f89163r = Boolean.TRUE;
        aVar4.f89164s = Boolean.FALSE;
        return C8293m.m10849j1(C2788u.m4647c(new C25744w("androidx.media3.session.recent.root", new C25744w.d(aVar2), null, new C25744w.f(aVar3), new C25746y(aVar4), hVar), aVar));
    }

    /* JADX INFO: renamed from: H */
    public final InterfaceFutureC8297q<C2788u<Void>> m4318H(final C2767q2.e eVar, final String str, AbstractServiceC2541A1.a aVar) {
        C2767q2.d dVar = eVar.f9068d;
        dVar.getClass();
        synchronized (this) {
            this.f8537J.m9166j(dVar, str);
            this.f8536I.m9166j(str, eVar);
        }
        final C8302v c8302vMo4062g = this.f8535H.mo4062g(aVar, this.f8534G, m4235z(eVar), str);
        c8302vMo4062g.mo8594o(new Runnable() { // from class: J4.V1
            @Override // java.lang.Runnable
            public final void run() {
                C2677b2 c2677b2 = this.f8396a;
                c2677b2.getClass();
                C2788u c2788u = (C2788u) C2677b2.m4313J(c8302vMo4062g);
                if (c2788u == null || c2788u.f9132a != 0) {
                    c2677b2.m4319I(eVar, str);
                }
            }
        }, new ExecutorC2640U1(this));
        return c8302vMo4062g;
    }

    /* JADX INFO: renamed from: I */
    public final synchronized void m4319I(C2767q2.e eVar, String str) {
        C2767q2.d dVar = eVar.f9068d;
        dVar.getClass();
        this.f8536I.remove(str, eVar);
        this.f8537J.remove(dVar, str);
    }

    @Override // p196J4.C2572G2
    /* JADX INFO: renamed from: c */
    public final ServiceC2750n3 mo4214c(C3202A.h hVar) {
        ServiceC2625R1 serviceC2625R1 = new ServiceC2625R1(this);
        serviceC2625R1.m4522l(hVar);
        return serviceC2625R1;
    }

    @Override // p196J4.C2572G2
    /* JADX INFO: renamed from: h */
    public final C6809l0 mo4218h() {
        ServiceC2750n3 serviceC2750n3;
        C6809l0 c6809l0Mo4218h = super.mo4218h();
        synchronized (this.f8168a) {
            serviceC2750n3 = this.f8191x;
        }
        ServiceC2625R1 serviceC2625R1 = (ServiceC2625R1) serviceC2750n3;
        if (serviceC2625R1 == null) {
            return c6809l0Mo4218h;
        }
        AbstractC6765E<C2767q2.e> abstractC6765EM4464f = serviceC2625R1.f8938l.m4464f();
        AbstractC6765E.a aVarM9124u = AbstractC6765E.m9124u(abstractC6765EM4464f.size() + c6809l0Mo4218h.f23114d);
        aVarM9124u.m9113e(c6809l0Mo4218h);
        aVarM9124u.m9113e(abstractC6765EM4464f);
        return aVarM9124u.m9128g();
    }

    @Override // p196J4.C2572G2
    /* JADX INFO: renamed from: n */
    public final boolean mo4224n(C2767q2.e eVar) {
        ServiceC2750n3 serviceC2750n3;
        if (super.mo4224n(eVar)) {
            return true;
        }
        synchronized (this.f8168a) {
            serviceC2750n3 = this.f8191x;
        }
        ServiceC2625R1 serviceC2625R1 = (ServiceC2625R1) serviceC2750n3;
        return serviceC2625R1 != null && serviceC2625R1.f8938l.m4469k(eVar);
    }

    @Override // p196J4.C2572G2
    /* JADX INFO: renamed from: u */
    public final void mo4230u(C2767q2.e eVar) {
        Set setUnmodifiableSet;
        C2767q2.d dVar = eVar.f9068d;
        dVar.getClass();
        synchronized (this) {
            try {
                C6761A<C2767q2.d, String> c6761a = this.f8537J;
                Collection<String> collectionRemove = c6761a.f23034e.remove(dVar);
                if (collectionRemove == null) {
                    setUnmodifiableSet = Collections.EMPTY_SET;
                } else {
                    C6824t c6824tM9219d = C6824t.m9219d(c6761a.f22955g);
                    c6824tM9219d.addAll(collectionRemove);
                    c6761a.f23035f -= collectionRemove.size();
                    collectionRemove.clear();
                    setUnmodifiableSet = Collections.unmodifiableSet(c6824tM9219d);
                }
                Iterator it = setUnmodifiableSet.iterator();
                while (it.hasNext()) {
                    this.f8536I.remove((String) it.next(), eVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        super.mo4230u(eVar);
    }
}
