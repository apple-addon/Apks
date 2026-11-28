package Ih;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t<T> extends p522zh.c<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f7806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f7808d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AtomicReference<Ah.b> implements Runnable, Dh.e<Ah.b> {
        private static final long serialVersionUID = -4552101107598366241L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final t<?> f7809a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f7810b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f7811c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f7812d;

        public a(t<?> tVar) {
            this.f7809a = tVar;
        }

        @Override // Dh.e
        public final void accept(Ah.b bVar) throws Throwable {
            Eh.b.n(this, bVar);
            synchronized (this.f7809a) {
                try {
                    if (this.f7812d) {
                        this.f7809a.f7806b.j();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f7809a.j(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> extends AtomicBoolean implements p522zh.f<T>, zk.c {
        private static final long serialVersionUID = -7419642935409022375L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.f f7813a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final t<T> f7814b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f7815c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public zk.c f7816d;

        public b(p522zh.f fVar, t tVar, a aVar) {
            this.f7813a = fVar;
            this.f7814b = tVar;
            this.f7815c = aVar;
        }

        @Override // zk.b
        public final void b() {
            if (compareAndSet(false, true)) {
                this.f7814b.i(this.f7815c);
                this.f7813a.b();
            }
        }

        @Override // zk.b
        public final void c(T t9) {
            this.f7813a.c(t9);
        }

        @Override // zk.c
        public final void cancel() {
            this.f7816d.cancel();
            if (compareAndSet(false, true)) {
                t<T> tVar = this.f7814b;
                a aVar = this.f7815c;
                synchronized (tVar) {
                    try {
                        a aVar2 = tVar.f7808d;
                        if (aVar2 != null && aVar2 == aVar) {
                            long j10 = aVar.f7810b - 1;
                            aVar.f7810b = j10;
                            if (j10 == 0 && aVar.f7811c) {
                                tVar.j(aVar);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        @Override // zk.b
        public final void d(zk.c cVar) {
            if (Qh.g.n(this.f7816d, cVar)) {
                this.f7816d = cVar;
                this.f7813a.d(this);
            }
        }

        @Override // zk.b
        public final void onError(Throwable th2) {
            if (!compareAndSet(false, true)) {
                Vh.a.a(th2);
            } else {
                this.f7814b.i(this.f7815c);
                this.f7813a.onError(th2);
            }
        }

        @Override // zk.c
        public final void s(long j10) {
            this.f7816d.s(j10);
        }
    }

    public t(r rVar) {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        this.f7806b = rVar;
        this.f7807c = 1;
    }

    @Override // p522zh.c
    public final void h(p522zh.f fVar) {
        a aVar;
        boolean z10;
        synchronized (this) {
            try {
                aVar = this.f7808d;
                if (aVar == null) {
                    aVar = new a(this);
                    this.f7808d = aVar;
                }
                long j10 = aVar.f7810b + 1;
                aVar.f7810b = j10;
                if (aVar.f7811c || j10 != this.f7807c) {
                    z10 = false;
                } else {
                    z10 = true;
                    aVar.f7811c = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f7806b.g(new b(fVar, this, aVar));
        if (z10) {
            this.f7806b.i(aVar);
        }
    }

    public final void i(a aVar) {
        synchronized (this) {
            try {
                if (this.f7808d == aVar) {
                    aVar.getClass();
                    long j10 = aVar.f7810b - 1;
                    aVar.f7810b = j10;
                    if (j10 == 0) {
                        this.f7808d = null;
                        this.f7806b.j();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void j(a aVar) {
        synchronized (this) {
            try {
                if (aVar.f7810b == 0 && aVar == this.f7808d) {
                    this.f7808d = null;
                    Ah.b bVar = aVar.get();
                    Eh.b.a(aVar);
                    if (bVar == null) {
                        aVar.f7812d = true;
                    } else {
                        this.f7806b.j();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
