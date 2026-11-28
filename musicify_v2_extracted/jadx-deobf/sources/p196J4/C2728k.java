package p196J4;

import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import p047C3.C0519d0;
import p108F.C1199a;
import p112F3.C1255m;
import p434Uf.AbstractC6765E;
import p533Zf.C8295o;
import p533Zf.EnumC8288h;
import p533Zf.InterfaceFutureC8297q;
import p987z3.C25703D;
import p987z3.C25738q;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2728k<T> {

    /* JADX INFO: renamed from: d */
    public final WeakReference<C2572G2> f8753d;

    /* JADX INFO: renamed from: b */
    public final C1199a<T, C2767q2.e> f8751b = new C1199a<>();

    /* JADX INFO: renamed from: c */
    public final C1199a<C2767q2.e, b<T>> f8752c = new C1199a<>();

    /* JADX INFO: renamed from: a */
    public final Object f8750a = new Object();

    /* JADX INFO: renamed from: J4.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        InterfaceFutureC8297q<Void> run();
    }

    /* JADX INFO: renamed from: J4.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> {

        /* JADX INFO: renamed from: a */
        public final T f8754a;

        /* JADX INFO: renamed from: b */
        public final C2769q4 f8755b;

        /* JADX INFO: renamed from: d */
        public C2781s4 f8757d;

        /* JADX INFO: renamed from: e */
        public InterfaceC25705F.a f8758e;

        /* JADX INFO: renamed from: f */
        public InterfaceC25705F.a f8759f;

        /* JADX INFO: renamed from: g */
        public boolean f8760g;

        /* JADX INFO: renamed from: c */
        public final ArrayDeque f8756c = new ArrayDeque();

        /* JADX INFO: renamed from: h */
        public InterfaceC25705F.a f8761h = InterfaceC25705F.a.f88375b;

        public b(T t9, C2769q4 c2769q4, C2781s4 c2781s4, InterfaceC25705F.a aVar) {
            this.f8754a = t9;
            this.f8755b = c2769q4;
            this.f8757d = c2781s4;
            this.f8758e = aVar;
        }
    }

    public C2728k(C2572G2 c2572g2) {
        this.f8753d = new WeakReference<>(c2572g2);
    }

    /* JADX INFO: renamed from: a */
    public final void m4459a(T t9, C2767q2.e eVar, C2781s4 c2781s4, InterfaceC25705F.a aVar) {
        synchronized (this.f8750a) {
            try {
                C2767q2.e eVarM4465g = m4465g(t9);
                if (eVarM4465g == null) {
                    this.f8751b.put(t9, eVar);
                    this.f8752c.put(eVar, new b<>(t9, new C2769q4(), c2781s4, aVar));
                } else {
                    b<T> bVar = this.f8752c.get(eVarM4465g);
                    bVar.getClass();
                    bVar.f8757d = c2781s4;
                    bVar.f8758e = aVar;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4460b(C2767q2.e eVar, int i10, a aVar) {
        synchronized (this.f8750a) {
            try {
                b<T> bVar = this.f8752c.get(eVar);
                if (bVar != null) {
                    InterfaceC25705F.a aVar2 = bVar.f8761h;
                    aVar2.getClass();
                    C25738q.a aVar3 = new C25738q.a();
                    aVar3.m32151b(aVar2.f88377a);
                    aVar3.m32150a(i10);
                    bVar.f8761h = new InterfaceC25705F.a(aVar3.m32153d());
                    bVar.f8756c.add(aVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4461c(b<T> bVar) {
        C2572G2 c2572g2 = this.f8753d.get();
        if (c2572g2 == null) {
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        while (atomicBoolean.get()) {
            atomicBoolean.set(false);
            final a aVar = (a) bVar.f8756c.poll();
            if (aVar == null) {
                bVar.f8760g = false;
                return;
            }
            final AtomicBoolean atomicBoolean2 = new AtomicBoolean(true);
            final C2728k<T> c2728k = this;
            final b<T> bVar2 = bVar;
            C0519d0.m974S(c2572g2.f8179l, new RunnableC2542A2(c2572g2, this.m4465g(bVar.f8754a), new Runnable() { // from class: J4.i
                @Override // java.lang.Runnable
                public final void run() {
                    final C2728k c2728k2 = this.f8711a;
                    c2728k2.getClass();
                    InterfaceFutureC8297q<Void> interfaceFutureC8297qRun = aVar.run();
                    final AtomicBoolean atomicBoolean3 = atomicBoolean2;
                    final C2728k.b bVar3 = bVar2;
                    final AtomicBoolean atomicBoolean4 = atomicBoolean;
                    interfaceFutureC8297qRun.mo8594o(new Runnable() { // from class: J4.j
                        @Override // java.lang.Runnable
                        public final void run() {
                            C2728k c2728k3 = c2728k2;
                            AtomicBoolean atomicBoolean5 = atomicBoolean3;
                            C2728k.b bVar4 = bVar3;
                            AtomicBoolean atomicBoolean6 = atomicBoolean4;
                            synchronized (c2728k3.f8750a) {
                                try {
                                    if (atomicBoolean5.get()) {
                                        atomicBoolean6.set(true);
                                    } else {
                                        c2728k3.m4461c(bVar4);
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                    }, EnumC8288h.INSTANCE);
                }
            }));
            atomicBoolean2.set(false);
            this = c2728k;
            bVar = bVar2;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m4462d(final C2767q2.e eVar) {
        synchronized (this.f8750a) {
            try {
                b<T> bVar = this.f8752c.get(eVar);
                if (bVar == null) {
                    return;
                }
                final InterfaceC25705F.a aVar = bVar.f8761h;
                bVar.f8761h = InterfaceC25705F.a.f88375b;
                bVar.f8756c.add(new a() { // from class: J4.h
                    @Override // p196J4.C2728k.a
                    public final InterfaceFutureC8297q run() {
                        C2572G2 c2572g2 = this.f8690a.f8753d.get();
                        if (c2572g2 != null) {
                            c2572g2.m4232w(eVar, aVar);
                        }
                        return C8295o.f28833b;
                    }
                });
                if (bVar.f8760g) {
                    return;
                }
                bVar.f8760g = true;
                m4461c(bVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC25705F.a m4463e(C2767q2.e eVar) {
        synchronized (this.f8750a) {
            try {
                b<T> bVar = this.f8752c.get(eVar);
                if (bVar == null) {
                    return null;
                }
                return bVar.f8758e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC6765E<C2767q2.e> m4464f() {
        AbstractC6765E<C2767q2.e> abstractC6765EM9125y;
        synchronized (this.f8750a) {
            abstractC6765EM9125y = AbstractC6765E.m9125y(this.f8751b.values());
        }
        return abstractC6765EM9125y;
    }

    /* JADX INFO: renamed from: g */
    public final C2767q2.e m4465g(T t9) {
        C2767q2.e eVar;
        synchronized (this.f8750a) {
            eVar = this.f8751b.get(t9);
        }
        return eVar;
    }

    /* JADX INFO: renamed from: h */
    public final C25703D m4466h(C2767q2.e eVar) {
        synchronized (this.f8750a) {
            try {
                return this.f8752c.get(eVar) != null ? null : null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final C2745m4 m4467i(C2767q2.e eVar) {
        synchronized (this.f8750a) {
            try {
                return this.f8752c.get(eVar) != null ? null : null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final C2769q4 m4468j(C2767q2.e eVar) {
        b<T> bVar;
        synchronized (this.f8750a) {
            bVar = this.f8752c.get(eVar);
        }
        if (bVar != null) {
            return bVar.f8755b;
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m4469k(C2767q2.e eVar) {
        boolean z10;
        synchronized (this.f8750a) {
            z10 = this.f8752c.get(eVar) != null;
        }
        return z10;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m4470l(C2767q2.e eVar, int i10) {
        b<T> bVar;
        synchronized (this.f8750a) {
            bVar = this.f8752c.get(eVar);
        }
        C2572G2 c2572g2 = this.f8753d.get();
        return bVar != null && bVar.f8758e.m32077a(i10) && c2572g2 != null && c2572g2.f8187t.mo4081L().m32077a(i10);
    }

    /* JADX INFO: renamed from: m */
    public final boolean m4471m(C2767q2.e eVar, int i10) {
        b<T> bVar;
        synchronized (this.f8750a) {
            bVar = this.f8752c.get(eVar);
        }
        if (bVar == null) {
            return false;
        }
        C2781s4 c2781s4 = bVar.f8757d;
        c2781s4.getClass();
        boolean z10 = false;
        C1255m.m2199m("Use contains(Command) for custom command", i10 != 0);
        Iterator<C2775r4> it = c2781s4.f9110a.iterator();
        while (it.hasNext()) {
            if (it.next().f9097a == i10) {
                z10 = true;
                break;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m4472n(C2767q2.e eVar, C2775r4 c2775r4) {
        b<T> bVar;
        synchronized (this.f8750a) {
            bVar = this.f8752c.get(eVar);
        }
        if (bVar == null) {
            return false;
        }
        C2781s4 c2781s4 = bVar.f8757d;
        c2781s4.getClass();
        c2775r4.getClass();
        return c2781s4.f9110a.contains(c2775r4) || C2698f.m4366n(c2775r4.f9098b);
    }

    /* JADX INFO: renamed from: o */
    public final void m4473o(C2767q2.e eVar) {
        synchronized (this.f8750a) {
            try {
                b<T> bVarRemove = this.f8752c.remove(eVar);
                if (bVarRemove == null) {
                    return;
                }
                this.f8751b.remove(bVarRemove.f8754a);
                bVarRemove.f8755b.m4608c();
                C2572G2 c2572g2 = this.f8753d.get();
                if (c2572g2 == null || c2572g2.m4226p()) {
                    return;
                }
                C0519d0.m974S(c2572g2.f8179l, new RunnableC2704g(c2572g2, 0, eVar));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m4474p(C2767q2.e eVar, C2781s4 c2781s4, InterfaceC25705F.a aVar) {
        synchronized (this.f8750a) {
            try {
                b<T> bVar = this.f8752c.get(eVar);
                if (bVar != null) {
                    bVar.f8757d = c2781s4;
                    if (bVar.f8759f != null) {
                        bVar.f8759f = aVar;
                    } else {
                        bVar.f8758e = aVar;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
