package Ih;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n<T> extends Ih.b<T, T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p522zh.l f7757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7758d;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<T> extends Qh.a<T> implements p522zh.f<T>, Runnable {
        private static final long serialVersionUID = -8241002408341274697L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final zh.l.b f7759a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f7760b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f7761c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AtomicLong f7762d = new AtomicLong();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public zk.c f7763e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Th.g<T> f7764f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile boolean f7765g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public volatile boolean f7766h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Throwable f7767j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f7768k;
        public long l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public boolean f7769x;

        public a(zh.l.b bVar, int i10) {
            this.f7759a = bVar;
            this.f7760b = i10;
            this.f7761c = i10 - (i10 >> 2);
        }

        @Override // zk.b
        public final void b() {
            if (this.f7766h) {
                return;
            }
            this.f7766h = true;
            k();
        }

        @Override // zk.b
        public final void c(T t9) {
            if (this.f7766h) {
                return;
            }
            if (this.f7768k == 2) {
                k();
                return;
            }
            if (!this.f7764f.offer(t9)) {
                this.f7763e.cancel();
                this.f7767j = new Bh.f();
                this.f7766h = true;
            }
            k();
        }

        @Override // zk.c
        public final void cancel() {
            if (this.f7765g) {
                return;
            }
            this.f7765g = true;
            this.f7763e.cancel();
            this.f7759a.dispose();
            if (this.f7769x || getAndIncrement() != 0) {
                return;
            }
            this.f7764f.clear();
        }

        @Override // Th.g
        public final void clear() {
            this.f7764f.clear();
        }

        public final boolean e(boolean z10, boolean z11, zk.b<?> bVar) {
            if (this.f7765g) {
                clear();
                return true;
            }
            if (!z10) {
                return false;
            }
            Throwable th2 = this.f7767j;
            if (th2 != null) {
                this.f7765g = true;
                clear();
                bVar.onError(th2);
                this.f7759a.dispose();
                return true;
            }
            if (!z11) {
                return false;
            }
            this.f7765g = true;
            bVar.b();
            this.f7759a.dispose();
            return true;
        }

        @Override // Th.c
        public final int g(int i10) {
            this.f7769x = true;
            return 2;
        }

        public abstract void h();

        public abstract void i();

        @Override // Th.g
        public final boolean isEmpty() {
            return this.f7764f.isEmpty();
        }

        public abstract void j();

        public final void k() {
            if (getAndIncrement() != 0) {
                return;
            }
            this.f7759a.b(this);
        }

        @Override // zk.b
        public final void onError(Throwable th2) {
            if (this.f7766h) {
                Vh.a.a(th2);
                return;
            }
            this.f7767j = th2;
            this.f7766h = true;
            k();
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f7769x) {
                i();
            } else if (this.f7768k == 1) {
                j();
            } else {
                h();
            }
        }

        @Override // zk.c
        public final void s(long j10) {
            if (Qh.g.g(j10)) {
                com.apple.android.music.library3.librarypin.q.d(this.f7762d, j10);
                k();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> extends a<T> {
        private static final long serialVersionUID = 644624475404284533L;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public long f7770H;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final Th.a<? super T> f7771y;

        public b(Th.a aVar, zh.l.b bVar, int i10) {
            super(bVar, i10);
            this.f7771y = aVar;
        }

        @Override // zk.b
        public final void d(zk.c cVar) {
            if (Qh.g.n(this.f7763e, cVar)) {
                this.f7763e = cVar;
                if (cVar instanceof Th.d) {
                    Th.d dVar = (Th.d) cVar;
                    int iG = dVar.g(7);
                    if (iG == 1) {
                        this.f7768k = 1;
                        this.f7764f = dVar;
                        this.f7766h = true;
                        this.f7771y.d(this);
                        return;
                    }
                    if (iG == 2) {
                        this.f7768k = 2;
                        this.f7764f = dVar;
                        this.f7771y.d(this);
                        cVar.s(this.f7760b);
                        return;
                    }
                }
                this.f7764f = new Th.h(this.f7760b);
                this.f7771y.d(this);
                cVar.s(this.f7760b);
            }
        }

        @Override // Ih.n.a
        public final void h() {
            Th.a<? super T> aVar = this.f7771y;
            Th.g<T> gVar = this.f7764f;
            long j10 = this.l;
            long j11 = this.f7770H;
            int iAddAndGet = 1;
            do {
                long j12 = this.f7762d.get();
                while (j10 != j12) {
                    boolean z10 = this.f7766h;
                    try {
                        T tPoll = gVar.poll();
                        boolean z11 = tPoll == null;
                        if (e(z10, z11, aVar)) {
                            return;
                        }
                        if (z11) {
                            break;
                        }
                        if (aVar.f(tPoll)) {
                            j10++;
                        }
                        j11++;
                        if (j11 == this.f7761c) {
                            this.f7763e.s(j11);
                            j11 = 0;
                        }
                    } catch (Throwable th2) {
                        Bh.b.j(th2);
                        this.f7765g = true;
                        this.f7763e.cancel();
                        gVar.clear();
                        aVar.onError(th2);
                        this.f7759a.dispose();
                        return;
                    }
                }
                if (j10 == j12 && e(this.f7766h, gVar.isEmpty(), aVar)) {
                    return;
                }
                this.l = j10;
                this.f7770H = j11;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // Ih.n.a
        public final void i() {
            int iAddAndGet = 1;
            while (!this.f7765g) {
                boolean z10 = this.f7766h;
                this.f7771y.c(null);
                if (z10) {
                    this.f7765g = true;
                    Throwable th2 = this.f7767j;
                    if (th2 != null) {
                        this.f7771y.onError(th2);
                    } else {
                        this.f7771y.b();
                    }
                    this.f7759a.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // Ih.n.a
        public final void j() {
            Th.a<? super T> aVar = this.f7771y;
            Th.g<T> gVar = this.f7764f;
            long j10 = this.l;
            int iAddAndGet = 1;
            do {
                long j11 = this.f7762d.get();
                while (j10 != j11) {
                    try {
                        T tPoll = gVar.poll();
                        if (this.f7765g) {
                            return;
                        }
                        if (tPoll == null) {
                            this.f7765g = true;
                            aVar.b();
                            this.f7759a.dispose();
                            return;
                        } else if (aVar.f(tPoll)) {
                            j10++;
                        }
                    } catch (Throwable th2) {
                        Bh.b.j(th2);
                        this.f7765g = true;
                        this.f7763e.cancel();
                        aVar.onError(th2);
                        this.f7759a.dispose();
                        return;
                    }
                }
                if (this.f7765g) {
                    return;
                }
                if (gVar.isEmpty()) {
                    this.f7765g = true;
                    aVar.b();
                    this.f7759a.dispose();
                    return;
                }
                this.l = j10;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // Th.g
        public final T poll() throws Throwable {
            T tPoll = this.f7764f.poll();
            if (tPoll != null && this.f7768k != 1) {
                long j10 = this.f7770H + 1;
                if (j10 == this.f7761c) {
                    this.f7770H = 0L;
                    this.f7763e.s(j10);
                    return tPoll;
                }
                this.f7770H = j10;
            }
            return tPoll;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> extends a<T> {
        private static final long serialVersionUID = -4547113800637756442L;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final p522zh.f f7772y;

        public c(p522zh.f fVar, zh.l.b bVar, int i10) {
            super(bVar, i10);
            this.f7772y = fVar;
        }

        @Override // zk.b
        public final void d(zk.c cVar) {
            if (Qh.g.n(this.f7763e, cVar)) {
                this.f7763e = cVar;
                if (cVar instanceof Th.d) {
                    Th.d dVar = (Th.d) cVar;
                    int iG = dVar.g(7);
                    if (iG == 1) {
                        this.f7768k = 1;
                        this.f7764f = dVar;
                        this.f7766h = true;
                        this.f7772y.d(this);
                        return;
                    }
                    if (iG == 2) {
                        this.f7768k = 2;
                        this.f7764f = dVar;
                        this.f7772y.d(this);
                        cVar.s(this.f7760b);
                        return;
                    }
                }
                this.f7764f = new Th.h(this.f7760b);
                this.f7772y.d(this);
                cVar.s(this.f7760b);
            }
        }

        @Override // Ih.n.a
        public final void h() {
            p522zh.f fVar = this.f7772y;
            Th.g<T> gVar = this.f7764f;
            long j10 = this.l;
            int iAddAndGet = 1;
            while (true) {
                long jAddAndGet = this.f7762d.get();
                while (j10 != jAddAndGet) {
                    boolean z10 = this.f7766h;
                    try {
                        T tPoll = gVar.poll();
                        boolean z11 = tPoll == null;
                        if (e(z10, z11, fVar)) {
                            return;
                        }
                        if (z11) {
                            break;
                        }
                        fVar.c(tPoll);
                        j10++;
                        if (j10 == this.f7761c) {
                            if (jAddAndGet != Long.MAX_VALUE) {
                                jAddAndGet = this.f7762d.addAndGet(-j10);
                            }
                            this.f7763e.s(j10);
                            j10 = 0;
                        }
                    } catch (Throwable th2) {
                        Bh.b.j(th2);
                        this.f7765g = true;
                        this.f7763e.cancel();
                        gVar.clear();
                        fVar.onError(th2);
                        this.f7759a.dispose();
                        return;
                    }
                }
                if (j10 == jAddAndGet && e(this.f7766h, gVar.isEmpty(), fVar)) {
                    return;
                }
                int i10 = get();
                if (iAddAndGet == i10) {
                    this.l = j10;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i10;
                }
            }
        }

        @Override // Ih.n.a
        public final void i() {
            int iAddAndGet = 1;
            while (!this.f7765g) {
                boolean z10 = this.f7766h;
                this.f7772y.c(null);
                if (z10) {
                    this.f7765g = true;
                    Throwable th2 = this.f7767j;
                    if (th2 != null) {
                        this.f7772y.onError(th2);
                    } else {
                        this.f7772y.b();
                    }
                    this.f7759a.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // Ih.n.a
        public final void j() {
            p522zh.f fVar = this.f7772y;
            Th.g<T> gVar = this.f7764f;
            long j10 = this.l;
            int iAddAndGet = 1;
            do {
                long j11 = this.f7762d.get();
                while (j10 != j11) {
                    try {
                        T tPoll = gVar.poll();
                        if (this.f7765g) {
                            return;
                        }
                        if (tPoll == null) {
                            this.f7765g = true;
                            fVar.b();
                            this.f7759a.dispose();
                            return;
                        }
                        fVar.c(tPoll);
                        j10++;
                    } catch (Throwable th2) {
                        Bh.b.j(th2);
                        this.f7765g = true;
                        this.f7763e.cancel();
                        fVar.onError(th2);
                        this.f7759a.dispose();
                        return;
                    }
                }
                if (this.f7765g) {
                    return;
                }
                if (gVar.isEmpty()) {
                    this.f7765g = true;
                    fVar.b();
                    this.f7759a.dispose();
                    return;
                }
                this.l = j10;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // Th.g
        public final T poll() throws Throwable {
            T tPoll = this.f7764f.poll();
            if (tPoll != null && this.f7768k != 1) {
                long j10 = this.l + 1;
                if (j10 == this.f7761c) {
                    this.l = 0L;
                    this.f7763e.s(j10);
                    return tPoll;
                }
                this.l = j10;
            }
            return tPoll;
        }
    }

    public n(p522zh.c cVar, p522zh.l lVar, int i10) {
        super(cVar);
        this.f7757c = lVar;
        this.f7758d = i10;
    }

    @Override // p522zh.c
    public final void h(p522zh.f fVar) {
        zh.l.b bVarB = this.f7757c.b();
        boolean z10 = fVar instanceof Th.a;
        int i10 = this.f7758d;
        p522zh.c<T> cVar = this.f7640b;
        if (z10) {
            cVar.g(new b((Th.a) fVar, bVarB, i10));
        } else {
            cVar.g(new c(fVar, bVarB, i10));
        }
    }
}
