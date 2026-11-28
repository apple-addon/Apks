package p311Oh;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p017Ah.C0135a;
import p017Ah.InterfaceC0136b;
import p1000zh.AbstractC25926l;
import p105Eh.EnumC1102c;

/* JADX INFO: renamed from: Oh.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4509f extends AbstractC25926l {

    /* JADX INFO: renamed from: d */
    public static final ThreadFactoryC4512i f15295d;

    /* JADX INFO: renamed from: e */
    public static final ThreadFactoryC4512i f15296e;

    /* JADX INFO: renamed from: h */
    public static final c f15299h;

    /* JADX INFO: renamed from: i */
    public static final boolean f15300i;

    /* JADX INFO: renamed from: j */
    public static final a f15301j;

    /* JADX INFO: renamed from: c */
    public final AtomicReference<a> f15302c;

    /* JADX INFO: renamed from: g */
    public static final TimeUnit f15298g = TimeUnit.SECONDS;

    /* JADX INFO: renamed from: f */
    public static final long f15297f = Long.getLong("rx3.io-keep-alive-time", 60).longValue();

    /* JADX INFO: renamed from: Oh.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final long f15303a;

        /* JADX INFO: renamed from: b */
        public final ConcurrentLinkedQueue<c> f15304b;

        /* JADX INFO: renamed from: c */
        public final C0135a f15305c;

        /* JADX INFO: renamed from: d */
        public final ScheduledExecutorService f15306d;

        /* JADX INFO: renamed from: e */
        public final ScheduledFuture f15307e;

        /* JADX INFO: renamed from: f */
        public final ThreadFactoryC4512i f15308f;

        public a(long j10, TimeUnit timeUnit, ThreadFactoryC4512i threadFactoryC4512i) {
            a aVar;
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
            long nanos = timeUnit != null ? timeUnit.toNanos(j10) : 0L;
            this.f15303a = nanos;
            this.f15304b = new ConcurrentLinkedQueue<>();
            this.f15305c = new C0135a();
            this.f15308f = threadFactoryC4512i;
            if (timeUnit != null) {
                scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, C4509f.f15296e);
                aVar = this;
                scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(aVar, nanos, nanos, TimeUnit.NANOSECONDS);
            } else {
                aVar = this;
                scheduledExecutorServiceNewScheduledThreadPool = null;
                scheduledFutureScheduleWithFixedDelay = null;
            }
            aVar.f15306d = scheduledExecutorServiceNewScheduledThreadPool;
            aVar.f15307e = scheduledFutureScheduleWithFixedDelay;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ConcurrentLinkedQueue<c> concurrentLinkedQueue = this.f15304b;
            if (concurrentLinkedQueue.isEmpty()) {
                return;
            }
            long jNanoTime = System.nanoTime();
            for (c cVar : concurrentLinkedQueue) {
                if (cVar.f15313c > jNanoTime) {
                    return;
                }
                if (concurrentLinkedQueue.remove(cVar)) {
                    this.f15305c.mo314a(cVar);
                }
            }
        }
    }

    /* JADX INFO: renamed from: Oh.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC25926l.b implements Runnable {

        /* JADX INFO: renamed from: b */
        public final a f15310b;

        /* JADX INFO: renamed from: c */
        public final c f15311c;

        /* JADX INFO: renamed from: d */
        public final AtomicBoolean f15312d = new AtomicBoolean();

        /* JADX INFO: renamed from: a */
        public final C0135a f15309a = new C0135a();

        public b(a aVar) {
            c cVar;
            c cVar2;
            this.f15310b = aVar;
            if (aVar.f15305c.f464b) {
                cVar2 = C4509f.f15299h;
            } else {
                do {
                    if (aVar.f15304b.isEmpty()) {
                        cVar = new c(aVar.f15308f);
                        aVar.f15305c.mo316c(cVar);
                        break;
                    }
                    cVar = aVar.f15304b.poll();
                } while (cVar == null);
                cVar2 = cVar;
            }
            this.f15311c = cVar2;
        }

        @Override // p1000zh.AbstractC25926l.b
        /* JADX INFO: renamed from: c */
        public final InterfaceC0136b mo6838c(Runnable runnable, long j10, TimeUnit timeUnit) {
            return this.f15309a.f464b ? EnumC1102c.INSTANCE : this.f15311c.m6841f(runnable, j10, timeUnit, this.f15309a);
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            if (this.f15312d.compareAndSet(false, true)) {
                this.f15309a.dispose();
                if (C4509f.f15300i) {
                    this.f15311c.m6841f(this, 0L, TimeUnit.NANOSECONDS, null);
                    return;
                }
                a aVar = this.f15310b;
                aVar.getClass();
                long jNanoTime = System.nanoTime() + aVar.f15303a;
                c cVar = this.f15311c;
                cVar.f15313c = jNanoTime;
                aVar.f15304b.offer(cVar);
            }
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return this.f15312d.get();
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = this.f15310b;
            aVar.getClass();
            long jNanoTime = System.nanoTime() + aVar.f15303a;
            c cVar = this.f15311c;
            cVar.f15313c = jNanoTime;
            aVar.f15304b.offer(cVar);
        }
    }

    /* JADX INFO: renamed from: Oh.f$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends C4511h {

        /* JADX INFO: renamed from: c */
        public long f15313c;

        public c(ThreadFactoryC4512i threadFactoryC4512i) {
            super(threadFactoryC4512i);
            this.f15313c = 0L;
        }
    }

    static {
        c cVar = new c(new ThreadFactoryC4512i("RxCachedThreadSchedulerShutdown"));
        f15299h = cVar;
        cVar.dispose();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx3.io-priority", 5).intValue()));
        ThreadFactoryC4512i threadFactoryC4512i = new ThreadFactoryC4512i("RxCachedThreadScheduler", iMax, false);
        f15295d = threadFactoryC4512i;
        f15296e = new ThreadFactoryC4512i("RxCachedWorkerPoolEvictor", iMax, false);
        f15300i = Boolean.getBoolean("rx3.io-scheduled-release");
        a aVar = new a(0L, null, threadFactoryC4512i);
        f15301j = aVar;
        aVar.f15305c.dispose();
        ScheduledFuture scheduledFuture = aVar.f15307e;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = aVar.f15306d;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    public C4509f() {
        AtomicReference<a> atomicReference;
        ThreadFactoryC4512i threadFactoryC4512i = f15295d;
        a aVar = f15301j;
        this.f15302c = new AtomicReference<>(aVar);
        a aVar2 = new a(f15297f, f15298g, threadFactoryC4512i);
        do {
            atomicReference = this.f15302c;
            if (atomicReference.compareAndSet(aVar, aVar2)) {
                return;
            }
        } while (atomicReference.get() == aVar);
        aVar2.f15305c.dispose();
        ScheduledFuture scheduledFuture = aVar2.f15307e;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = aVar2.f15306d;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    @Override // p1000zh.AbstractC25926l
    /* JADX INFO: renamed from: b */
    public final AbstractC25926l.b mo6834b() {
        return new b(this.f15302c.get());
    }
}
