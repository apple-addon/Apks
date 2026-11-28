package Kc;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n<R> implements fd.a.d {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final c f10874Z = new c();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f10875H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public v<?> f10876L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Ic.a f10877M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f10878Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public q f10879T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f10880U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public p<?> f10881V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public j<R> f10882W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public volatile boolean f10883X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f10884Y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f10885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final fd.d.a f10886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f10887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final fd.a.c f10888d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f10889e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m f10890f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Nc.a f10891g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Nc.a f10892h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Nc.a f10893j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicInteger f10894k;
    public o l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f10895x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f10896y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p015ad.i f10897a;

        public a(p015ad.i iVar) {
            this.f10897a = iVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            p015ad.i iVar = this.f10897a;
            iVar.f29022a.a();
            synchronized (iVar.f29023b) {
                synchronized (n.this) {
                    try {
                        e eVar = n.this.f10885a;
                        p015ad.i iVar2 = this.f10897a;
                        eVar.getClass();
                        if (eVar.f10903a.contains(new d(iVar2, p103ed.e.f57229b))) {
                            n nVar = n.this;
                            p015ad.i iVar3 = this.f10897a;
                            nVar.getClass();
                            try {
                                iVar3.h(nVar.f10879T, 5);
                            } catch (Throwable th2) {
                                throw new Kc.d(th2);
                            }
                        }
                        n.this.c();
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p015ad.i f10899a;

        public b(p015ad.i iVar) {
            this.f10899a = iVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            p015ad.i iVar = this.f10899a;
            iVar.f29022a.a();
            synchronized (iVar.f29023b) {
                synchronized (n.this) {
                    try {
                        e eVar = n.this.f10885a;
                        p015ad.i iVar2 = this.f10899a;
                        eVar.getClass();
                        if (eVar.f10903a.contains(new d(iVar2, p103ed.e.f57229b))) {
                            n.this.f10881V.a();
                            n nVar = n.this;
                            p015ad.i iVar3 = this.f10899a;
                            nVar.getClass();
                            try {
                                iVar3.i(nVar.f10881V, nVar.f10877M, nVar.f10884Y);
                                n.this.h(this.f10899a);
                            } catch (Throwable th2) {
                                throw new Kc.d(th2);
                            }
                        }
                        n.this.c();
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p015ad.i f10901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Executor f10902b;

        public d(p015ad.i iVar, Executor executor) {
            this.f10901a = iVar;
            this.f10902b = executor;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.f10901a.equals(((d) obj).f10901a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f10901a.hashCode();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements Iterable<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f10903a;

        public e(ArrayList arrayList) {
            this.f10903a = arrayList;
        }

        @Override // java.lang.Iterable
        public final Iterator<d> iterator() {
            return this.f10903a.iterator();
        }
    }

    public n() {
        throw null;
    }

    public n(Nc.a aVar, Nc.a aVar2, Nc.a aVar3, Nc.a aVar4, m mVar, m mVar2, fd.a.c cVar) {
        c cVar2 = f10874Z;
        this.f10885a = new e(new ArrayList(2));
        this.f10886b = new fd.d.a();
        this.f10894k = new AtomicInteger();
        this.f10891g = aVar;
        this.f10892h = aVar2;
        this.f10893j = aVar4;
        this.f10890f = mVar;
        this.f10887c = mVar2;
        this.f10888d = cVar;
        this.f10889e = cVar2;
    }

    public final synchronized void a(p015ad.i iVar, Executor executor) {
        try {
            this.f10886b.a();
            e eVar = this.f10885a;
            eVar.getClass();
            eVar.f10903a.add(new d(iVar, executor));
            if (this.f10878Q) {
                d(1);
                executor.execute(new b(iVar));
            } else if (this.f10880U) {
                d(1);
                executor.execute(new a(iVar));
            } else {
                P0.o.f("Cannot add callbacks to a cancelled EngineJob", !this.f10883X);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void b() {
        if (f()) {
            return;
        }
        this.f10883X = true;
        j<R> jVar = this.f10882W;
        jVar.f10822f0 = true;
        h hVar = jVar.f10818d0;
        if (hVar != null) {
            hVar.cancel();
        }
        m mVar = this.f10890f;
        o oVar = this.l;
        synchronized (mVar) {
            s sVar = mVar.f10850a;
            sVar.getClass();
            HashMap map = (HashMap) (this.f10875H ? sVar.f10929b : sVar.f10928a);
            if (equals(map.get(oVar))) {
                map.remove(oVar);
            }
        }
    }

    public final void c() {
        p<?> pVar;
        synchronized (this) {
            try {
                this.f10886b.a();
                P0.o.f("Not yet complete!", f());
                int iDecrementAndGet = this.f10894k.decrementAndGet();
                P0.o.f("Can't decrement below 0", iDecrementAndGet >= 0);
                if (iDecrementAndGet == 0) {
                    pVar = this.f10881V;
                    g();
                } else {
                    pVar = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (pVar != null) {
            pVar.d();
        }
    }

    public final synchronized void d(int i10) {
        p<?> pVar;
        P0.o.f("Not yet complete!", f());
        if (this.f10894k.getAndAdd(i10) == 0 && (pVar = this.f10881V) != null) {
            pVar.a();
        }
    }

    @Override // fd.a.d
    public final fd.d.a e() {
        return this.f10886b;
    }

    public final boolean f() {
        return this.f10880U || this.f10878Q || this.f10883X;
    }

    public final synchronized void g() {
        boolean zA;
        if (this.l == null) {
            throw new IllegalArgumentException();
        }
        this.f10885a.f10903a.clear();
        this.l = null;
        this.f10881V = null;
        this.f10876L = null;
        this.f10880U = false;
        this.f10883X = false;
        this.f10878Q = false;
        this.f10884Y = false;
        j<R> jVar = this.f10882W;
        j.d dVar = jVar.f10823g;
        synchronized (dVar) {
            dVar.f10838a = true;
            zA = dVar.a();
        }
        if (zA) {
            jVar.t();
        }
        this.f10882W = null;
        this.f10879T = null;
        this.f10877M = null;
        this.f10888d.b(this);
    }

    public final synchronized void h(p015ad.i iVar) {
        try {
            this.f10886b.a();
            e eVar = this.f10885a;
            eVar.f10903a.remove(new d(iVar, p103ed.e.f57229b));
            if (this.f10885a.f10903a.isEmpty()) {
                b();
                if (this.f10878Q || this.f10880U) {
                    if (this.f10894k.get() == 0) {
                        g();
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
