package p225Kc;

import ad.C8489i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import p183Ic.EnumC2356a;
import p285Nc.ExecutorServiceC3970a;
import p315P0.C4569o;
import p622ed.C18272e;
import p642fd.AbstractC18458d;
import p642fd.C18455a;

/* JADX INFO: renamed from: Kc.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3273n<R> implements C18455a.d {

    /* JADX INFO: renamed from: Z */
    public static final c f10998Z = new c();

    /* JADX INFO: renamed from: H */
    public boolean f10999H;

    /* JADX INFO: renamed from: L */
    public InterfaceC3281v<?> f11000L;

    /* JADX INFO: renamed from: M */
    public EnumC2356a f11001M;

    /* JADX INFO: renamed from: Q */
    public boolean f11002Q;

    /* JADX INFO: renamed from: T */
    public C3276q f11003T;

    /* JADX INFO: renamed from: U */
    public boolean f11004U;

    /* JADX INFO: renamed from: V */
    public C3275p<?> f11005V;

    /* JADX INFO: renamed from: W */
    public RunnableC3269j<R> f11006W;

    /* JADX INFO: renamed from: X */
    public volatile boolean f11007X;

    /* JADX INFO: renamed from: Y */
    public boolean f11008Y;

    /* JADX INFO: renamed from: a */
    public final e f11009a;

    /* JADX INFO: renamed from: b */
    public final AbstractC18458d.a f11010b;

    /* JADX INFO: renamed from: c */
    public final C3272m f11011c;

    /* JADX INFO: renamed from: d */
    public final C18455a.c f11012d;

    /* JADX INFO: renamed from: e */
    public final c f11013e;

    /* JADX INFO: renamed from: f */
    public final C3272m f11014f;

    /* JADX INFO: renamed from: g */
    public final ExecutorServiceC3970a f11015g;

    /* JADX INFO: renamed from: h */
    public final ExecutorServiceC3970a f11016h;

    /* JADX INFO: renamed from: j */
    public final ExecutorServiceC3970a f11017j;

    /* JADX INFO: renamed from: k */
    public final AtomicInteger f11018k;

    /* JADX INFO: renamed from: l */
    public C3274o f11019l;

    /* JADX INFO: renamed from: x */
    public boolean f11020x;

    /* JADX INFO: renamed from: y */
    public boolean f11021y;

    /* JADX INFO: renamed from: Kc.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final C8489i f11022a;

        public a(C8489i c8489i) {
            this.f11022a = c8489i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C8489i c8489i = this.f11022a;
            c8489i.f29434a.m24596a();
            synchronized (c8489i.f29435b) {
                synchronized (C3273n.this) {
                    try {
                        e eVar = C3273n.this.f11009a;
                        C8489i c8489i2 = this.f11022a;
                        eVar.getClass();
                        if (eVar.f11028a.contains(new d(c8489i2, C18272e.f58746b))) {
                            C3273n c3273n = C3273n.this;
                            C8489i c8489i3 = this.f11022a;
                            c3273n.getClass();
                            try {
                                c8489i3.m11007h(c3273n.f11003T, 5);
                            } catch (Throwable th2) {
                                throw new C3263d(th2);
                            }
                        }
                        C3273n.this.m5156c();
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: Kc.n$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final C8489i f11024a;

        public b(C8489i c8489i) {
            this.f11024a = c8489i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C8489i c8489i = this.f11024a;
            c8489i.f29434a.m24596a();
            synchronized (c8489i.f29435b) {
                synchronized (C3273n.this) {
                    try {
                        e eVar = C3273n.this.f11009a;
                        C8489i c8489i2 = this.f11024a;
                        eVar.getClass();
                        if (eVar.f11028a.contains(new d(c8489i2, C18272e.f58746b))) {
                            C3273n.this.f11005V.m5161a();
                            C3273n c3273n = C3273n.this;
                            C8489i c8489i3 = this.f11024a;
                            c3273n.getClass();
                            try {
                                c8489i3.m11008i(c3273n.f11005V, c3273n.f11001M, c3273n.f11008Y);
                                C3273n.this.m5160h(this.f11024a);
                            } catch (Throwable th2) {
                                throw new C3263d(th2);
                            }
                        }
                        C3273n.this.m5156c();
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: Kc.n$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {
    }

    /* JADX INFO: renamed from: Kc.n$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final C8489i f11026a;

        /* JADX INFO: renamed from: b */
        public final Executor f11027b;

        public d(C8489i c8489i, Executor executor) {
            this.f11026a = c8489i;
            this.f11027b = executor;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.f11026a.equals(((d) obj).f11026a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f11026a.hashCode();
        }
    }

    /* JADX INFO: renamed from: Kc.n$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements Iterable<d> {

        /* JADX INFO: renamed from: a */
        public final ArrayList f11028a;

        public e(ArrayList arrayList) {
            this.f11028a = arrayList;
        }

        @Override // java.lang.Iterable
        public final Iterator<d> iterator() {
            return this.f11028a.iterator();
        }
    }

    public C3273n() {
        throw null;
    }

    public C3273n(ExecutorServiceC3970a executorServiceC3970a, ExecutorServiceC3970a executorServiceC3970a2, ExecutorServiceC3970a executorServiceC3970a3, ExecutorServiceC3970a executorServiceC3970a4, C3272m c3272m, C3272m c3272m2, C18455a.c cVar) {
        c cVar2 = f10998Z;
        this.f11009a = new e(new ArrayList(2));
        this.f11010b = new AbstractC18458d.a();
        this.f11018k = new AtomicInteger();
        this.f11015g = executorServiceC3970a;
        this.f11016h = executorServiceC3970a2;
        this.f11017j = executorServiceC3970a4;
        this.f11014f = c3272m;
        this.f11011c = c3272m2;
        this.f11012d = cVar;
        this.f11013e = cVar2;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m5154a(C8489i c8489i, Executor executor) {
        try {
            this.f11010b.m24596a();
            e eVar = this.f11009a;
            eVar.getClass();
            eVar.f11028a.add(new d(c8489i, executor));
            if (this.f11002Q) {
                m5157d(1);
                executor.execute(new b(c8489i));
            } else if (this.f11004U) {
                m5157d(1);
                executor.execute(new a(c8489i));
            } else {
                C4569o.m6865f("Cannot add callbacks to a cancelled EngineJob", !this.f11007X);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5155b() {
        if (m5158f()) {
            return;
        }
        this.f11007X = true;
        RunnableC3269j<R> runnableC3269j = this.f11006W;
        runnableC3269j.f10945f0 = true;
        InterfaceC3267h interfaceC3267h = runnableC3269j.f10941d0;
        if (interfaceC3267h != null) {
            interfaceC3267h.cancel();
        }
        C3272m c3272m = this.f11014f;
        C3274o c3274o = this.f11019l;
        synchronized (c3272m) {
            C3278s c3278s = c3272m.f10974a;
            c3278s.getClass();
            HashMap map = (HashMap) (this.f10999H ? c3278s.f11054b : c3278s.f11053a);
            if (equals(map.get(c3274o))) {
                map.remove(c3274o);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m5156c() {
        C3275p<?> c3275p;
        synchronized (this) {
            try {
                this.f11010b.m24596a();
                C4569o.m6865f("Not yet complete!", m5158f());
                int iDecrementAndGet = this.f11018k.decrementAndGet();
                C4569o.m6865f("Can't decrement below 0", iDecrementAndGet >= 0);
                if (iDecrementAndGet == 0) {
                    c3275p = this.f11005V;
                    m5159g();
                } else {
                    c3275p = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c3275p != null) {
            c3275p.m5164d();
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m5157d(int i10) {
        C3275p<?> c3275p;
        C4569o.m6865f("Not yet complete!", m5158f());
        if (this.f11018k.getAndAdd(i10) == 0 && (c3275p = this.f11005V) != null) {
            c3275p.m5161a();
        }
    }

    @Override // p642fd.C18455a.d
    /* JADX INFO: renamed from: e */
    public final AbstractC18458d.a mo5127e() {
        return this.f11010b;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m5158f() {
        return this.f11004U || this.f11002Q || this.f11007X;
    }

    /* JADX INFO: renamed from: g */
    public final synchronized void m5159g() {
        boolean zM5139a;
        if (this.f11019l == null) {
            throw new IllegalArgumentException();
        }
        this.f11009a.f11028a.clear();
        this.f11019l = null;
        this.f11005V = null;
        this.f11000L = null;
        this.f11004U = false;
        this.f11007X = false;
        this.f11002Q = false;
        this.f11008Y = false;
        RunnableC3269j<R> runnableC3269j = this.f11006W;
        RunnableC3269j.d dVar = runnableC3269j.f10946g;
        synchronized (dVar) {
            dVar.f10962a = true;
            zM5139a = dVar.m5139a();
        }
        if (zM5139a) {
            runnableC3269j.m5134t();
        }
        this.f11006W = null;
        this.f11003T = null;
        this.f11001M = null;
        this.f11012d.m24595b(this);
    }

    /* JADX INFO: renamed from: h */
    public final synchronized void m5160h(C8489i c8489i) {
        try {
            this.f11010b.m24596a();
            e eVar = this.f11009a;
            eVar.f11028a.remove(new d(c8489i, C18272e.f58746b));
            if (this.f11009a.f11028a.isEmpty()) {
                m5155b();
                if (this.f11002Q || this.f11004U) {
                    if (this.f11018k.get() == 0) {
                        m5159g();
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
