package J4;

import F.C1093a;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import p509z3.C7054q;

/* JADX INFO: renamed from: J4.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1419k<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WeakReference<G2> f8654d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1093a<T, C1452q2.e> f8652b = new C1093a<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C1093a<C1452q2.e, b<T>> f8653c = new C1093a<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8651a = new Object();

    /* JADX INFO: renamed from: J4.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        Zf.q<Void> run();
    }

    /* JADX INFO: renamed from: J4.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f8655a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final q4 f8656b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public s4 f8658d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public z3.F.a f8659e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public z3.F.a f8660f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f8661g;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayDeque f8657c = new ArrayDeque();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public z3.F.a f8662h = z3.F.a.f86457b;

        public b(T t9, q4 q4Var, s4 s4Var, z3.F.a aVar) {
            this.f8655a = t9;
            this.f8656b = q4Var;
            this.f8658d = s4Var;
            this.f8659e = aVar;
        }
    }

    public C1419k(G2 g10) {
        this.f8654d = new WeakReference<>(g10);
    }

    public final void a(T t9, C1452q2.e eVar, s4 s4Var, z3.F.a aVar) {
        synchronized (this.f8651a) {
            try {
                C1452q2.e eVarG = g(t9);
                if (eVarG == null) {
                    this.f8652b.put(t9, eVar);
                    this.f8653c.put(eVar, new b<>(t9, new q4(), s4Var, aVar));
                } else {
                    b<T> bVar = this.f8653c.get(eVarG);
                    bVar.getClass();
                    bVar.f8658d = s4Var;
                    bVar.f8659e = aVar;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b(C1452q2.e eVar, int i10, a aVar) {
        synchronized (this.f8651a) {
            try {
                b<T> bVar = this.f8653c.get(eVar);
                if (bVar != null) {
                    z3.F.a aVar2 = bVar.f8662h;
                    aVar2.getClass();
                    C7054q.a aVar3 = new C7054q.a();
                    aVar3.b(aVar2.f86459a);
                    aVar3.a(i10);
                    bVar.f8662h = new z3.F.a(aVar3.d());
                    bVar.f8657c.add(aVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c(b<T> bVar) {
        G2 g10 = this.f8654d.get();
        if (g10 == null) {
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        while (atomicBoolean.get()) {
            atomicBoolean.set(false);
            final a aVar = (a) bVar.f8657c.poll();
            if (aVar == null) {
                bVar.f8661g = false;
                return;
            }
            final AtomicBoolean atomicBoolean2 = new AtomicBoolean(true);
            final C1419k<T> c1419k = this;
            final b<T> bVar2 = bVar;
            C3.d0.S(g10.l, new A2(g10, this.g(bVar.f8655a), new Runnable() { // from class: J4.i
                @Override // java.lang.Runnable
                public final void run() {
                    final C1419k c1419k2 = this.f8613a;
                    c1419k2.getClass();
                    Zf.q<Void> qVarRun = aVar.run();
                    final AtomicBoolean atomicBoolean3 = atomicBoolean2;
                    final C1419k.b bVar3 = bVar2;
                    final AtomicBoolean atomicBoolean4 = atomicBoolean;
                    qVarRun.o(new Runnable() { // from class: J4.j
                        @Override // java.lang.Runnable
                        public final void run() {
                            C1419k c1419k3 = c1419k2;
                            AtomicBoolean atomicBoolean5 = atomicBoolean3;
                            C1419k.b bVar4 = bVar3;
                            AtomicBoolean atomicBoolean6 = atomicBoolean4;
                            synchronized (c1419k3.f8651a) {
                                try {
                                    if (atomicBoolean5.get()) {
                                        atomicBoolean6.set(true);
                                    } else {
                                        c1419k3.c(bVar4);
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                    }, Zf.h.INSTANCE);
                }
            }));
            atomicBoolean2.set(false);
            this = c1419k;
            bVar = bVar2;
        }
    }

    public final void d(final C1452q2.e eVar) {
        synchronized (this.f8651a) {
            try {
                b<T> bVar = this.f8653c.get(eVar);
                if (bVar == null) {
                    return;
                }
                final z3.F.a aVar = bVar.f8662h;
                bVar.f8662h = z3.F.a.f86457b;
                bVar.f8657c.add(new a() { // from class: J4.h
                    @Override // J4.C1419k.a
                    public final Zf.q run() {
                        G2 g10 = this.f8592a.f8654d.get();
                        if (g10 != null) {
                            g10.w(eVar, aVar);
                        }
                        return Zf.o.f28426b;
                    }
                });
                if (bVar.f8661g) {
                    return;
                }
                bVar.f8661g = true;
                c(bVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final z3.F.a e(C1452q2.e eVar) {
        synchronized (this.f8651a) {
            try {
                b<T> bVar = this.f8653c.get(eVar);
                if (bVar == null) {
                    return null;
                }
                return bVar.f8659e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final Uf.E<C1452q2.e> f() {
        Uf.E<C1452q2.e> eY;
        synchronized (this.f8651a) {
            eY = Uf.E.y(this.f8652b.values());
        }
        return eY;
    }

    public final C1452q2.e g(T t9) {
        C1452q2.e eVar;
        synchronized (this.f8651a) {
            eVar = this.f8652b.get(t9);
        }
        return eVar;
    }

    public final p509z3.D h(C1452q2.e eVar) {
        synchronized (this.f8651a) {
            try {
                return this.f8653c.get(eVar) != null ? null : null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final m4 i(C1452q2.e eVar) {
        synchronized (this.f8651a) {
            try {
                return this.f8653c.get(eVar) != null ? null : null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final q4 j(C1452q2.e eVar) {
        b<T> bVar;
        synchronized (this.f8651a) {
            bVar = this.f8653c.get(eVar);
        }
        if (bVar != null) {
            return bVar.f8656b;
        }
        return null;
    }

    public final boolean k(C1452q2.e eVar) {
        boolean z10;
        synchronized (this.f8651a) {
            z10 = this.f8653c.get(eVar) != null;
        }
        return z10;
    }

    public final boolean l(C1452q2.e eVar, int i10) {
        b<T> bVar;
        synchronized (this.f8651a) {
            bVar = this.f8653c.get(eVar);
        }
        G2 g10 = this.f8654d.get();
        return bVar != null && bVar.f8659e.a(i10) && g10 != null && g10.f8095t.L().a(i10);
    }

    public final boolean m(C1452q2.e eVar, int i10) {
        b<T> bVar;
        synchronized (this.f8651a) {
            bVar = this.f8653c.get(eVar);
        }
        if (bVar == null) {
            return false;
        }
        s4 s4Var = bVar.f8658d;
        s4Var.getClass();
        boolean z10 = false;
        F3.m.m("Use contains(Command) for custom command", i10 != 0);
        Iterator<r4> it = s4Var.f9002a.iterator();
        while (it.hasNext()) {
            if (it.next().f8989a == i10) {
                z10 = true;
                break;
            }
        }
        return z10;
    }

    public final boolean n(C1452q2.e eVar, r4 r4Var) {
        b<T> bVar;
        synchronized (this.f8651a) {
            bVar = this.f8653c.get(eVar);
        }
        if (bVar == null) {
            return false;
        }
        s4 s4Var = bVar.f8658d;
        s4Var.getClass();
        r4Var.getClass();
        return s4Var.f9002a.contains(r4Var) || C1394f.n(r4Var.f8990b);
    }

    public final void o(C1452q2.e eVar) {
        synchronized (this.f8651a) {
            try {
                b<T> bVarRemove = this.f8653c.remove(eVar);
                if (bVarRemove == null) {
                    return;
                }
                this.f8652b.remove(bVarRemove.f8655a);
                bVarRemove.f8656b.c();
                G2 g10 = this.f8654d.get();
                if (g10 == null || g10.p()) {
                    return;
                }
                C3.d0.S(g10.l, new RunnableC1399g(g10, 0, eVar));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void p(C1452q2.e eVar, s4 s4Var, z3.F.a aVar) {
        synchronized (this.f8651a) {
            try {
                b<T> bVar = this.f8653c.get(eVar);
                if (bVar != null) {
                    bVar.f8658d = s4Var;
                    if (bVar.f8660f != null) {
                        bVar.f8660f = aVar;
                    } else {
                        bVar.f8659e = aVar;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
