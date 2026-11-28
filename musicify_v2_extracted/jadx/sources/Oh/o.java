package Oh;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends p522zh.l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i f15139d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference<ScheduledExecutorService> f15140c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends zh.l.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ScheduledExecutorService f15141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ah.a f15142b = new Ah.a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile boolean f15143c;

        public a(ScheduledExecutorService scheduledExecutorService) {
            this.f15141a = scheduledExecutorService;
        }

        @Override // zh.l.b
        public final Ah.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
            if (this.f15143c) {
                return Eh.c.INSTANCE;
            }
            l lVar = new l(runnable, this.f15142b, true);
            this.f15142b.c(lVar);
            try {
                lVar.a(j10 <= 0 ? this.f15141a.submit((Callable) lVar) : this.f15141a.schedule((Callable) lVar, j10, timeUnit));
                return lVar;
            } catch (RejectedExecutionException e10) {
                dispose();
                Vh.a.a(e10);
                return Eh.c.INSTANCE;
            }
        }

        @Override // Ah.b
        public final void dispose() {
            if (this.f15143c) {
                return;
            }
            this.f15143c = true;
            this.f15142b.dispose();
        }

        @Override // Ah.b
        public final boolean e() {
            return this.f15143c;
        }
    }

    static {
        Executors.newScheduledThreadPool(0).shutdown();
        f15139d = new i("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx3.single-priority", 5).intValue())), true);
    }

    public o() {
        AtomicReference<ScheduledExecutorService> atomicReference = new AtomicReference<>();
        this.f15140c = atomicReference;
        boolean z10 = n.f15138a;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, f15139d);
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(n.f15138a);
        atomicReference.lazySet(scheduledThreadPoolExecutor);
    }

    @Override // p522zh.l
    public final zh.l.b b() {
        return new a(this.f15140c.get());
    }

    @Override // p522zh.l
    public final Ah.b d(Runnable runnable, long j10, TimeUnit timeUnit) {
        k kVar = new k(runnable, true);
        AtomicReference<ScheduledExecutorService> atomicReference = this.f15140c;
        try {
            kVar.a(j10 <= 0 ? atomicReference.get().submit(kVar) : atomicReference.get().schedule(kVar, j10, timeUnit));
            return kVar;
        } catch (RejectedExecutionException e10) {
            Vh.a.a(e10);
            return Eh.c.INSTANCE;
        }
    }
}
