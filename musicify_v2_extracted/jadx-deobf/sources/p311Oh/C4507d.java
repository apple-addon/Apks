package p311Oh;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p017Ah.C0135a;
import p017Ah.InterfaceC0136b;
import p1000zh.AbstractC25926l;
import p105Eh.C1104e;
import p105Eh.EnumC1101b;
import p105Eh.EnumC1102c;
import p290Nh.C4001a;
import p455Vh.C7220a;
import p475Wh.C7482a;

/* JADX INFO: renamed from: Oh.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4507d extends AbstractC25926l {

    /* JADX INFO: renamed from: c */
    public final Executor f15274c;

    /* JADX INFO: renamed from: Oh.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final b f15275a;

        public a(b bVar) {
            this.f15275a = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            b bVar = this.f15275a;
            C1104e c1104e = bVar.f15278b;
            InterfaceC0136b interfaceC0136bMo6840c = C4507d.this.mo6840c(bVar);
            c1104e.getClass();
            EnumC1101b.m1811n(c1104e, interfaceC0136bMo6840c);
        }
    }

    /* JADX INFO: renamed from: Oh.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AtomicReference<Runnable> implements Runnable, InterfaceC0136b {
        private static final long serialVersionUID = -4101336210206799084L;

        /* JADX INFO: renamed from: a */
        public final C1104e f15277a;

        /* JADX INFO: renamed from: b */
        public final C1104e f15278b;

        public b(Runnable runnable) {
            super(runnable);
            this.f15277a = new C1104e();
            this.f15278b = new C1104e();
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            if (getAndSet(null) != null) {
                C1104e c1104e = this.f15277a;
                c1104e.getClass();
                EnumC1101b.m1809a(c1104e);
                C1104e c1104e2 = this.f15278b;
                c1104e2.getClass();
                EnumC1101b.m1809a(c1104e2);
            }
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return get() == null;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C1104e c1104e = this.f15278b;
            C1104e c1104e2 = this.f15277a;
            Runnable runnable = get();
            if (runnable != null) {
                try {
                    try {
                        runnable.run();
                        lazySet(null);
                        c1104e2.lazySet(EnumC1101b.DISPOSED);
                    } finally {
                        lazySet(null);
                        c1104e2.lazySet(EnumC1101b.DISPOSED);
                        c1104e.lazySet(EnumC1101b.DISPOSED);
                    }
                } catch (Throwable th2) {
                    C7220a.m9702a(th2);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: Oh.d$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC25926l.b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final Executor f15279a;

        /* JADX INFO: renamed from: c */
        public volatile boolean f15281c;

        /* JADX INFO: renamed from: d */
        public final AtomicInteger f15282d = new AtomicInteger();

        /* JADX INFO: renamed from: e */
        public final C0135a f15283e = new C0135a();

        /* JADX INFO: renamed from: b */
        public final C4001a<Runnable> f15280b = new C4001a<>();

        /* JADX INFO: renamed from: Oh.d$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends AtomicBoolean implements Runnable, InterfaceC0136b {
            private static final long serialVersionUID = -2421395018820541164L;

            /* JADX INFO: renamed from: a */
            public final Runnable f15284a;

            public a(Runnable runnable) {
                this.f15284a = runnable;
            }

            @Override // p017Ah.InterfaceC0136b
            public final void dispose() {
                lazySet(true);
            }

            @Override // p017Ah.InterfaceC0136b
            /* JADX INFO: renamed from: e */
            public final boolean mo318e() {
                return get();
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (get()) {
                    return;
                }
                try {
                    this.f15284a.run();
                    lazySet(true);
                } catch (Throwable th2) {
                    try {
                        C7220a.m9702a(th2);
                        throw th2;
                    } catch (Throwable th3) {
                        lazySet(true);
                        throw th3;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: Oh.d$c$b */
        /* JADX INFO: compiled from: MusicApp */
        public final class b implements Runnable {

            /* JADX INFO: renamed from: a */
            public final C1104e f15285a;

            /* JADX INFO: renamed from: b */
            public final Runnable f15286b;

            public b(C1104e c1104e, Runnable runnable) {
                this.f15285a = c1104e;
                this.f15286b = runnable;
            }

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC0136b interfaceC0136bMo6837b = c.this.mo6837b(this.f15286b);
                C1104e c1104e = this.f15285a;
                c1104e.getClass();
                EnumC1101b.m1811n(c1104e, interfaceC0136bMo6837b);
            }
        }

        public c(Executor executor) {
            this.f15279a = executor;
        }

        @Override // p1000zh.AbstractC25926l.b
        /* JADX INFO: renamed from: b */
        public final InterfaceC0136b mo6837b(Runnable runnable) {
            if (this.f15281c) {
                return EnumC1102c.INSTANCE;
            }
            a aVar = new a(runnable);
            this.f15280b.offer(aVar);
            if (this.f15282d.getAndIncrement() != 0) {
                return aVar;
            }
            try {
                this.f15279a.execute(this);
                return aVar;
            } catch (RejectedExecutionException e10) {
                this.f15281c = true;
                this.f15280b.clear();
                C7220a.m9702a(e10);
                return EnumC1102c.INSTANCE;
            }
        }

        @Override // p1000zh.AbstractC25926l.b
        /* JADX INFO: renamed from: c */
        public final InterfaceC0136b mo6838c(Runnable runnable, long j10, TimeUnit timeUnit) {
            if (j10 <= 0) {
                return mo6837b(runnable);
            }
            if (this.f15281c) {
                return EnumC1102c.INSTANCE;
            }
            C1104e c1104e = new C1104e();
            C1104e c1104e2 = new C1104e(c1104e);
            RunnableC4515l runnableC4515l = new RunnableC4515l(new b(c1104e2, runnable), this.f15283e, false);
            this.f15283e.mo316c(runnableC4515l);
            Executor executor = this.f15279a;
            if (executor instanceof ScheduledExecutorService) {
                try {
                    runnableC4515l.m6842a(((ScheduledExecutorService) executor).schedule((Callable) runnableC4515l, j10, timeUnit));
                } catch (RejectedExecutionException e10) {
                    this.f15281c = true;
                    C7220a.m9702a(e10);
                    return EnumC1102c.INSTANCE;
                }
            } else {
                runnableC4515l.m6842a(new FutureC4506c(d.f15288a.mo6835d(runnableC4515l, j10, timeUnit)));
            }
            EnumC1101b.m1811n(c1104e, runnableC4515l);
            return c1104e2;
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            if (this.f15281c) {
                return;
            }
            this.f15281c = true;
            this.f15283e.dispose();
            if (this.f15282d.getAndIncrement() == 0) {
                this.f15280b.clear();
            }
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return this.f15281c;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C4001a<Runnable> c4001a = this.f15280b;
            int iAddAndGet = 1;
            while (!this.f15281c) {
                while (true) {
                    Runnable runnablePoll = c4001a.poll();
                    if (runnablePoll == null) {
                        break;
                    }
                    runnablePoll.run();
                    if (this.f15281c) {
                        c4001a.clear();
                        return;
                    }
                }
                if (this.f15281c) {
                    c4001a.clear();
                    return;
                } else {
                    iAddAndGet = this.f15282d.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            c4001a.clear();
        }
    }

    /* JADX INFO: renamed from: Oh.d$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public static final C4518o f15288a = C7482a.f25397a;
    }

    public C4507d(Executor executor) {
        this.f15274c = executor;
    }

    @Override // p1000zh.AbstractC25926l
    /* JADX INFO: renamed from: b */
    public final AbstractC25926l.b mo6834b() {
        return new c(this.f15274c);
    }

    @Override // p1000zh.AbstractC25926l
    /* JADX INFO: renamed from: c */
    public final InterfaceC0136b mo6840c(Runnable runnable) {
        Executor executor = this.f15274c;
        try {
            if (executor instanceof ExecutorService) {
                CallableC4514k callableC4514k = new CallableC4514k(runnable, false);
                callableC4514k.m6832a(((ExecutorService) executor).submit(callableC4514k));
                return callableC4514k;
            }
            c.a aVar = new c.a(runnable);
            executor.execute(aVar);
            return aVar;
        } catch (RejectedExecutionException e10) {
            C7220a.m9702a(e10);
            return EnumC1102c.INSTANCE;
        }
    }

    @Override // p1000zh.AbstractC25926l
    /* JADX INFO: renamed from: d */
    public final InterfaceC0136b mo6835d(Runnable runnable, long j10, TimeUnit timeUnit) {
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        Executor executor = this.f15274c;
        if (executor instanceof ScheduledExecutorService) {
            try {
                CallableC4514k callableC4514k = new CallableC4514k(runnable, false);
                callableC4514k.m6832a(((ScheduledExecutorService) executor).schedule(callableC4514k, 0L, timeUnit2));
                return callableC4514k;
            } catch (RejectedExecutionException e10) {
                C7220a.m9702a(e10);
                return EnumC1102c.INSTANCE;
            }
        }
        b bVar = new b(runnable);
        InterfaceC0136b interfaceC0136bMo6835d = d.f15288a.mo6835d(new a(bVar), 0L, timeUnit2);
        C1104e c1104e = bVar.f15277a;
        c1104e.getClass();
        EnumC1101b.m1811n(c1104e, interfaceC0136bMo6835d);
        return bVar;
    }
}
