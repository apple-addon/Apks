package Oh;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends p522zh.l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f15085c;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f15086a;

        public a(b bVar) {
            this.f15086a = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            b bVar = this.f15086a;
            Eh.e eVar = bVar.f15089b;
            Ah.b bVarC = d.this.c(bVar);
            eVar.getClass();
            Eh.b.n(eVar, bVarC);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AtomicReference<Runnable> implements Runnable, Ah.b {
        private static final long serialVersionUID = -4101336210206799084L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Eh.e f15088a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Eh.e f15089b;

        public b(Runnable runnable) {
            super(runnable);
            this.f15088a = new Eh.e();
            this.f15089b = new Eh.e();
        }

        @Override // Ah.b
        public final void dispose() {
            if (getAndSet(null) != null) {
                Eh.e eVar = this.f15088a;
                eVar.getClass();
                Eh.b.a(eVar);
                Eh.e eVar2 = this.f15089b;
                eVar2.getClass();
                Eh.b.a(eVar2);
            }
        }

        @Override // Ah.b
        public final boolean e() {
            return get() == null;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Eh.e eVar = this.f15089b;
            Eh.e eVar2 = this.f15088a;
            Runnable runnable = get();
            if (runnable != null) {
                try {
                    try {
                        runnable.run();
                        lazySet(null);
                        eVar2.lazySet(Eh.b.DISPOSED);
                    } finally {
                        lazySet(null);
                        eVar2.lazySet(Eh.b.DISPOSED);
                        eVar.lazySet(Eh.b.DISPOSED);
                    }
                } catch (Throwable th2) {
                    Vh.a.a(th2);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends zh.l.b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Executor f15090a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile boolean f15092c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AtomicInteger f15093d = new AtomicInteger();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Ah.a f15094e = new Ah.a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Nh.a<Runnable> f15091b = new Nh.a<>();

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends AtomicBoolean implements Runnable, Ah.b {
            private static final long serialVersionUID = -2421395018820541164L;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Runnable f15095a;

            public a(Runnable runnable) {
                this.f15095a = runnable;
            }

            @Override // Ah.b
            public final void dispose() {
                lazySet(true);
            }

            @Override // Ah.b
            public final boolean e() {
                return get();
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (get()) {
                    return;
                }
                try {
                    this.f15095a.run();
                    lazySet(true);
                } catch (Throwable th2) {
                    try {
                        Vh.a.a(th2);
                        throw th2;
                    } catch (Throwable th3) {
                        lazySet(true);
                        throw th3;
                    }
                }
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public final class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Eh.e f15096a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final Runnable f15097b;

            public b(Eh.e eVar, Runnable runnable) {
                this.f15096a = eVar;
                this.f15097b = runnable;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Ah.b bVarB = c.this.b(this.f15097b);
                Eh.e eVar = this.f15096a;
                eVar.getClass();
                Eh.b.n(eVar, bVarB);
            }
        }

        public c(Executor executor) {
            this.f15090a = executor;
        }

        @Override // zh.l.b
        public final Ah.b b(Runnable runnable) {
            if (this.f15092c) {
                return Eh.c.INSTANCE;
            }
            a aVar = new a(runnable);
            this.f15091b.offer(aVar);
            if (this.f15093d.getAndIncrement() != 0) {
                return aVar;
            }
            try {
                this.f15090a.execute(this);
                return aVar;
            } catch (RejectedExecutionException e10) {
                this.f15092c = true;
                this.f15091b.clear();
                Vh.a.a(e10);
                return Eh.c.INSTANCE;
            }
        }

        @Override // zh.l.b
        public final Ah.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
            if (j10 <= 0) {
                return b(runnable);
            }
            if (this.f15092c) {
                return Eh.c.INSTANCE;
            }
            Eh.e eVar = new Eh.e();
            Eh.e eVar2 = new Eh.e(eVar);
            l lVar = new l(new b(eVar2, runnable), this.f15094e, false);
            this.f15094e.c(lVar);
            Executor executor = this.f15090a;
            if (executor instanceof ScheduledExecutorService) {
                try {
                    lVar.a(((ScheduledExecutorService) executor).schedule((Callable) lVar, j10, timeUnit));
                } catch (RejectedExecutionException e10) {
                    this.f15092c = true;
                    Vh.a.a(e10);
                    return Eh.c.INSTANCE;
                }
            } else {
                lVar.a(new Oh.c(C0158d.f15099a.d(lVar, j10, timeUnit)));
            }
            Eh.b.n(eVar, lVar);
            return eVar2;
        }

        @Override // Ah.b
        public final void dispose() {
            if (this.f15092c) {
                return;
            }
            this.f15092c = true;
            this.f15094e.dispose();
            if (this.f15093d.getAndIncrement() == 0) {
                this.f15091b.clear();
            }
        }

        @Override // Ah.b
        public final boolean e() {
            return this.f15092c;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Nh.a<Runnable> aVar = this.f15091b;
            int iAddAndGet = 1;
            while (!this.f15092c) {
                while (true) {
                    Runnable runnablePoll = aVar.poll();
                    if (runnablePoll == null) {
                        break;
                    }
                    runnablePoll.run();
                    if (this.f15092c) {
                        aVar.clear();
                        return;
                    }
                }
                if (this.f15092c) {
                    aVar.clear();
                    return;
                } else {
                    iAddAndGet = this.f15093d.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            aVar.clear();
        }
    }

    /* JADX INFO: renamed from: Oh.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0158d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final o f15099a = Wh.a.f25060a;
    }

    public d(Executor executor) {
        this.f15085c = executor;
    }

    @Override // p522zh.l
    public final zh.l.b b() {
        return new c(this.f15085c);
    }

    @Override // p522zh.l
    public final Ah.b c(Runnable runnable) {
        Executor executor = this.f15085c;
        try {
            if (executor instanceof ExecutorService) {
                k kVar = new k(runnable, false);
                kVar.a(((ExecutorService) executor).submit(kVar));
                return kVar;
            }
            c.a aVar = new c.a(runnable);
            executor.execute(aVar);
            return aVar;
        } catch (RejectedExecutionException e10) {
            Vh.a.a(e10);
            return Eh.c.INSTANCE;
        }
    }

    @Override // p522zh.l
    public final Ah.b d(Runnable runnable, long j10, TimeUnit timeUnit) {
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        Executor executor = this.f15085c;
        if (executor instanceof ScheduledExecutorService) {
            try {
                k kVar = new k(runnable, false);
                kVar.a(((ScheduledExecutorService) executor).schedule(kVar, 0L, timeUnit2));
                return kVar;
            } catch (RejectedExecutionException e10) {
                Vh.a.a(e10);
                return Eh.c.INSTANCE;
            }
        }
        b bVar = new b(runnable);
        Ah.b bVarD = C0158d.f15099a.d(new a(bVar), 0L, timeUnit2);
        Eh.e eVar = bVar.f15088a;
        eVar.getClass();
        Eh.b.n(eVar, bVarD);
        return bVar;
    }
}
