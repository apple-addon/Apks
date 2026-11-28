package Oh;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends p522zh.l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i f15106d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f15107e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c f15110h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final boolean f15111i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f15112j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference<a> f15113c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final TimeUnit f15109g = TimeUnit.SECONDS;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f15108f = Long.getLong("rx3.io-keep-alive-time", 60).longValue();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f15114a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ConcurrentLinkedQueue<c> f15115b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Ah.a f15116c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ScheduledExecutorService f15117d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ScheduledFuture f15118e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final i f15119f;

        public a(long j10, TimeUnit timeUnit, i iVar) {
            a aVar;
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
            long nanos = timeUnit != null ? timeUnit.toNanos(j10) : 0L;
            this.f15114a = nanos;
            this.f15115b = new ConcurrentLinkedQueue<>();
            this.f15116c = new Ah.a();
            this.f15119f = iVar;
            if (timeUnit != null) {
                scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, f.f15107e);
                aVar = this;
                scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(aVar, nanos, nanos, TimeUnit.NANOSECONDS);
            } else {
                aVar = this;
                scheduledExecutorServiceNewScheduledThreadPool = null;
                scheduledFutureScheduleWithFixedDelay = null;
            }
            aVar.f15117d = scheduledExecutorServiceNewScheduledThreadPool;
            aVar.f15118e = scheduledFutureScheduleWithFixedDelay;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ConcurrentLinkedQueue<c> concurrentLinkedQueue = this.f15115b;
            if (concurrentLinkedQueue.isEmpty()) {
                return;
            }
            long jNanoTime = System.nanoTime();
            for (c cVar : concurrentLinkedQueue) {
                if (cVar.f15124c > jNanoTime) {
                    return;
                }
                if (concurrentLinkedQueue.remove(cVar)) {
                    this.f15116c.a(cVar);
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends zh.l.b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a f15121b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c f15122c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AtomicBoolean f15123d = new AtomicBoolean();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Ah.a f15120a = new Ah.a();

        public b(a aVar) {
            c cVar;
            c cVar2;
            this.f15121b = aVar;
            if (aVar.f15116c.f492b) {
                cVar2 = f.f15110h;
            } else {
                do {
                    if (aVar.f15115b.isEmpty()) {
                        cVar = new c(aVar.f15119f);
                        aVar.f15116c.c(cVar);
                        break;
                    }
                    cVar = aVar.f15115b.poll();
                } while (cVar == null);
                cVar2 = cVar;
            }
            this.f15122c = cVar2;
        }

        @Override // zh.l.b
        public final Ah.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
            return this.f15120a.f492b ? Eh.c.INSTANCE : this.f15122c.f(runnable, j10, timeUnit, this.f15120a);
        }

        @Override // Ah.b
        public final void dispose() {
            if (this.f15123d.compareAndSet(false, true)) {
                this.f15120a.dispose();
                if (f.f15111i) {
                    this.f15122c.f(this, 0L, TimeUnit.NANOSECONDS, null);
                    return;
                }
                a aVar = this.f15121b;
                aVar.getClass();
                long jNanoTime = System.nanoTime() + aVar.f15114a;
                c cVar = this.f15122c;
                cVar.f15124c = jNanoTime;
                aVar.f15115b.offer(cVar);
            }
        }

        @Override // Ah.b
        public final boolean e() {
            return this.f15123d.get();
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = this.f15121b;
            aVar.getClass();
            long jNanoTime = System.nanoTime() + aVar.f15114a;
            c cVar = this.f15122c;
            cVar.f15124c = jNanoTime;
            aVar.f15115b.offer(cVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f15124c;

        public c(i iVar) {
            super(iVar);
            this.f15124c = 0L;
        }
    }

    static {
        c cVar = new c(new i("RxCachedThreadSchedulerShutdown"));
        f15110h = cVar;
        cVar.dispose();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx3.io-priority", 5).intValue()));
        i iVar = new i("RxCachedThreadScheduler", iMax, false);
        f15106d = iVar;
        f15107e = new i("RxCachedWorkerPoolEvictor", iMax, false);
        f15111i = Boolean.getBoolean("rx3.io-scheduled-release");
        a aVar = new a(0L, null, iVar);
        f15112j = aVar;
        aVar.f15116c.dispose();
        ScheduledFuture scheduledFuture = aVar.f15118e;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = aVar.f15117d;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    public f() {
        AtomicReference<a> atomicReference;
        i iVar = f15106d;
        a aVar = f15112j;
        this.f15113c = new AtomicReference<>(aVar);
        a aVar2 = new a(f15108f, f15109g, iVar);
        do {
            atomicReference = this.f15113c;
            if (atomicReference.compareAndSet(aVar, aVar2)) {
                return;
            }
        } while (atomicReference.get() == aVar);
        aVar2.f15116c.dispose();
        ScheduledFuture scheduledFuture = aVar2.f15118e;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = aVar2.f15117d;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    @Override // p522zh.l
    public final zh.l.b b() {
        return new b(this.f15113c.get());
    }
}
