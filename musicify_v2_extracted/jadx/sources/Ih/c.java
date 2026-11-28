package Ih;

import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c<T, U extends Collection<? super T>> extends Ih.b<T, U> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f7642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TimeUnit f7643e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Oh.b f7644f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rh.b f7645g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f7646h;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, U extends Collection<? super T>> extends Ph.d<T, U, U> implements zk.c, Runnable, Ah.b {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public Ah.b f7647H;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public zk.c f7648L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public long f7649M;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public long f7650Q;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Rh.b f7651h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f7652j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final TimeUnit f7653k;
        public final int l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final zh.l.b f7654x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public U f7655y;

        public a(Yh.a aVar, Rh.b bVar, long j10, TimeUnit timeUnit, int i10, zh.l.b bVar2) {
            super(aVar, new Nh.a());
            this.f7651h = bVar;
            this.f7652j = j10;
            this.f7653k = timeUnit;
            this.l = i10;
            this.f7654x = bVar2;
        }

        @Override // zk.b
        public final void b() {
            U u9;
            synchronized (this) {
                u9 = this.f7655y;
                this.f7655y = null;
            }
            if (u9 != null) {
                this.f15479e.offer(u9);
                this.f15481g = true;
                if (t()) {
                    Qd.b.f(this.f15479e, this.f15478d, this, this);
                }
                this.f7654x.dispose();
            }
        }

        @Override // zk.b
        public final void c(T t9) {
            synchronized (this) {
                try {
                    U u9 = this.f7655y;
                    if (u9 == null) {
                        return;
                    }
                    u9.add(t9);
                    if (u9.size() < this.l) {
                        return;
                    }
                    this.f7655y = null;
                    this.f7649M++;
                    u(u9, this);
                    try {
                        this.f7651h.getClass();
                        ArrayList arrayList = new ArrayList();
                        synchronized (this) {
                            this.f7655y = arrayList;
                            this.f7650Q++;
                        }
                    } catch (Throwable th2) {
                        Bh.b.j(th2);
                        cancel();
                        this.f15478d.onError(th2);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        @Override // zk.c
        public final void cancel() {
            if (this.f15480f) {
                return;
            }
            this.f15480f = true;
            dispose();
        }

        @Override // zk.b
        public final void d(zk.c cVar) {
            Yh.a aVar = this.f15478d;
            if (Qh.g.n(this.f7648L, cVar)) {
                this.f7648L = cVar;
                try {
                    this.f7651h.getClass();
                    this.f7655y = new ArrayList();
                    aVar.d(this);
                    TimeUnit timeUnit = this.f7653k;
                    zh.l.b bVar = this.f7654x;
                    long j10 = this.f7652j;
                    this.f7647H = bVar.d(this, j10, j10, timeUnit);
                    cVar.s(Long.MAX_VALUE);
                } catch (Throwable th2) {
                    Bh.b.j(th2);
                    this.f7654x.dispose();
                    cVar.cancel();
                    Qh.d.a(th2, aVar);
                }
            }
        }

        @Override // Ah.b
        public final void dispose() {
            synchronized (this) {
                this.f7655y = null;
            }
            this.f7648L.cancel();
            this.f7654x.dispose();
        }

        @Override // Ah.b
        public final boolean e() {
            return this.f7654x.e();
        }

        @Override // zk.b
        public final void onError(Throwable th2) {
            synchronized (this) {
                this.f7655y = null;
            }
            this.f15478d.onError(th2);
            this.f7654x.dispose();
        }

        @Override // Ph.d
        public final void r(Yh.a aVar, Object obj) {
            aVar.c((Collection) obj);
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f7651h.getClass();
                ArrayList arrayList = new ArrayList();
                synchronized (this) {
                    U u9 = this.f7655y;
                    if (u9 != null && this.f7649M == this.f7650Q) {
                        this.f7655y = arrayList;
                        u(u9, this);
                    }
                }
            } catch (Throwable th2) {
                Bh.b.j(th2);
                cancel();
                this.f15478d.onError(th2);
            }
        }

        @Override // zk.c
        public final void s(long j10) {
            if (Qh.g.g(j10)) {
                com.apple.android.music.library3.librarypin.q.d(this.f15477c, j10);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T, U extends Collection<? super T>> extends Ph.d<T, U, U> implements zk.c, Runnable, Ah.b {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public final AtomicReference<Ah.b> f7656H;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Rh.b f7657h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f7658j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final TimeUnit f7659k;
        public final Oh.b l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public zk.c f7660x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public U f7661y;

        public b(Yh.a aVar, Rh.b bVar, long j10, TimeUnit timeUnit, Oh.b bVar2) {
            super(aVar, new Nh.a());
            this.f7656H = new AtomicReference<>();
            this.f7657h = bVar;
            this.f7658j = j10;
            this.f7659k = timeUnit;
            this.l = bVar2;
        }

        @Override // zk.b
        public final void b() {
            Eh.b.a(this.f7656H);
            synchronized (this) {
                try {
                    U u9 = this.f7661y;
                    if (u9 == null) {
                        return;
                    }
                    this.f7661y = null;
                    this.f15479e.offer(u9);
                    this.f15481g = true;
                    if (t()) {
                        Qd.b.f(this.f15479e, this.f15478d, null, this);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // zk.b
        public final void c(T t9) {
            synchronized (this) {
                try {
                    U u9 = this.f7661y;
                    if (u9 != null) {
                        u9.add(t9);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // zk.c
        public final void cancel() {
            this.f15480f = true;
            this.f7660x.cancel();
            Eh.b.a(this.f7656H);
        }

        @Override // zk.b
        public final void d(zk.c cVar) {
            if (Qh.g.n(this.f7660x, cVar)) {
                this.f7660x = cVar;
                try {
                    this.f7657h.getClass();
                    this.f7661y = new ArrayList();
                    this.f15478d.d(this);
                    if (this.f15480f) {
                        return;
                    }
                    cVar.s(Long.MAX_VALUE);
                    Oh.b bVar = this.l;
                    long j10 = this.f7658j;
                    Ah.b bVarE = bVar.e(this, j10, j10, this.f7659k);
                    AtomicReference<Ah.b> atomicReference = this.f7656H;
                    while (!atomicReference.compareAndSet(null, bVarE)) {
                        if (atomicReference.get() != null) {
                            bVarE.dispose();
                            return;
                        }
                    }
                } catch (Throwable th2) {
                    Bh.b.j(th2);
                    cancel();
                    Qh.d.a(th2, this.f15478d);
                }
            }
        }

        @Override // Ah.b
        public final void dispose() {
            cancel();
        }

        @Override // Ah.b
        public final boolean e() {
            return this.f7656H.get() == Eh.b.DISPOSED;
        }

        @Override // zk.b
        public final void onError(Throwable th2) {
            Eh.b.a(this.f7656H);
            synchronized (this) {
                this.f7661y = null;
            }
            this.f15478d.onError(th2);
        }

        @Override // Ph.d
        public final void r(Yh.a aVar, Object obj) {
            this.f15478d.c((Collection) obj);
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f7657h.getClass();
                ArrayList arrayList = new ArrayList();
                synchronized (this) {
                    try {
                        U u9 = this.f7661y;
                        if (u9 == null) {
                            return;
                        }
                        this.f7661y = arrayList;
                        AtomicInteger atomicInteger = this.f15476b;
                        boolean z10 = false;
                        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
                            z10 = true;
                        }
                        Yh.a aVar = this.f15478d;
                        Nh.a aVar2 = this.f15479e;
                        if (z10) {
                            long j10 = this.f15477c.get();
                            if (j10 == 0) {
                                cancel();
                                aVar.onError(new Bh.c("Could not emit value due to lack of requests"));
                                return;
                            } else {
                                r(aVar, u9);
                                if (j10 != Long.MAX_VALUE) {
                                    this.f15477c.addAndGet(-1L);
                                }
                                if (this.f15476b.addAndGet(-1) == 0) {
                                    return;
                                }
                            }
                        } else {
                            aVar2.offer(u9);
                            if (!t()) {
                                return;
                            }
                        }
                        Qd.b.f(aVar2, aVar, this, this);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                Bh.b.j(th3);
                cancel();
                this.f15478d.onError(th3);
            }
        }

        @Override // zk.c
        public final void s(long j10) {
            if (Qh.g.g(j10)) {
                com.apple.android.music.library3.librarypin.q.d(this.f15477c, j10);
            }
        }
    }

    /* JADX INFO: renamed from: Ih.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class RunnableC0069c<T, U extends Collection<? super T>> extends Ph.d<T, U, U> implements zk.c, Runnable {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public zk.c f7662H;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Rh.b f7663h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f7664j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final long f7665k;
        public final TimeUnit l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final zh.l.b f7666x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final LinkedList f7667y;

        /* JADX INFO: renamed from: Ih.c$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public final class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final U f7668a;

            public a(U u9) {
                this.f7668a = u9;
            }

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (RunnableC0069c.this) {
                    RunnableC0069c.this.f7667y.remove(this.f7668a);
                }
                RunnableC0069c runnableC0069c = RunnableC0069c.this;
                runnableC0069c.u(this.f7668a, runnableC0069c.f7666x);
            }
        }

        public RunnableC0069c(Yh.a aVar, Rh.b bVar, long j10, long j11, TimeUnit timeUnit, zh.l.b bVar2) {
            super(aVar, new Nh.a());
            this.f7663h = bVar;
            this.f7664j = j10;
            this.f7665k = j11;
            this.l = timeUnit;
            this.f7666x = bVar2;
            this.f7667y = new LinkedList();
        }

        @Override // zk.b
        public final void b() {
            ArrayList arrayList;
            synchronized (this) {
                arrayList = new ArrayList(this.f7667y);
                this.f7667y.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.f15479e.offer((Collection) it.next());
            }
            this.f15481g = true;
            if (t()) {
                Qd.b.f(this.f15479e, this.f15478d, this.f7666x, this);
            }
        }

        @Override // zk.b
        public final void c(T t9) {
            synchronized (this) {
                try {
                    Iterator it = this.f7667y.iterator();
                    while (it.hasNext()) {
                        ((Collection) it.next()).add(t9);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // zk.c
        public final void cancel() {
            this.f15480f = true;
            this.f7662H.cancel();
            this.f7666x.dispose();
            synchronized (this) {
                this.f7667y.clear();
            }
        }

        @Override // zk.b
        public final void d(zk.c cVar) {
            zh.l.b bVar = this.f7666x;
            Yh.a aVar = this.f15478d;
            if (Qh.g.n(this.f7662H, cVar)) {
                this.f7662H = cVar;
                try {
                    this.f7663h.getClass();
                    ArrayList arrayList = new ArrayList();
                    this.f7667y.add(arrayList);
                    aVar.d(this);
                    cVar.s(Long.MAX_VALUE);
                    TimeUnit timeUnit = this.l;
                    zh.l.b bVar2 = this.f7666x;
                    long j10 = this.f7665k;
                    bVar2.d(this, j10, j10, timeUnit);
                    bVar.c(new a(arrayList), this.f7664j, this.l);
                } catch (Throwable th2) {
                    Bh.b.j(th2);
                    bVar.dispose();
                    cVar.cancel();
                    Qh.d.a(th2, aVar);
                }
            }
        }

        @Override // zk.b
        public final void onError(Throwable th2) {
            this.f15481g = true;
            this.f7666x.dispose();
            synchronized (this) {
                this.f7667y.clear();
            }
            this.f15478d.onError(th2);
        }

        @Override // Ph.d
        public final void r(Yh.a aVar, Object obj) {
            aVar.c((Collection) obj);
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f15480f) {
                return;
            }
            try {
                this.f7663h.getClass();
                ArrayList arrayList = new ArrayList();
                synchronized (this) {
                    try {
                        if (this.f15480f) {
                            return;
                        }
                        this.f7667y.add(arrayList);
                        this.f7666x.c(new a(arrayList), this.f7664j, this.l);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                Bh.b.j(th3);
                cancel();
                this.f15478d.onError(th3);
            }
        }

        @Override // zk.c
        public final void s(long j10) {
            if (Qh.g.g(j10)) {
                com.apple.android.music.library3.librarypin.q.d(this.f15477c, j10);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(p522zh.c cVar, long j10, long j11, Oh.b bVar, Rh.b bVar2) {
        super(cVar);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f7641c = j10;
        this.f7642d = j11;
        this.f7643e = timeUnit;
        this.f7644f = bVar;
        this.f7645g = bVar2;
        this.f7646h = Log.LOG_LEVEL_OFF;
    }

    @Override // p522zh.c
    public final void h(p522zh.f fVar) {
        long j10 = this.f7641c;
        long j11 = this.f7642d;
        p522zh.c<T> cVar = this.f7640b;
        if (j10 == j11 && this.f7646h == Integer.MAX_VALUE) {
            cVar.g(new b(new Yh.a(fVar), this.f7645g, j10, this.f7643e, this.f7644f));
            return;
        }
        zh.l.b bVarB = this.f7644f.b();
        long j12 = this.f7641c;
        long j13 = this.f7642d;
        if (j12 == j13) {
            cVar.g(new a(new Yh.a(fVar), this.f7645g, j12, this.f7643e, this.f7646h, bVarB));
        } else {
            cVar.g(new RunnableC0069c(new Yh.a(fVar), this.f7645g, j12, j13, this.f7643e, bVarB));
        }
    }
}
