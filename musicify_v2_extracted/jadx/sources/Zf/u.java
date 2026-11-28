package Zf;

import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u extends t implements ScheduledExecutorService {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ScheduledExecutorService f28435b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<V> extends k.a<V> implements ScheduledFuture {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ScheduledFuture<?> f28436b;

        public a(Zf.b bVar, ScheduledFuture scheduledFuture) {
            super(bVar);
            this.f28436b = scheduledFuture;
        }

        @Override // Zf.j, java.util.concurrent.Future
        public final boolean cancel(boolean z10) {
            boolean zCancel = super.cancel(z10);
            if (zCancel) {
                this.f28436b.cancel(z10);
            }
            return zCancel;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Delayed delayed) {
            return this.f28436b.compareTo(delayed);
        }

        @Override // java.util.concurrent.Delayed
        public final long getDelay(TimeUnit timeUnit) {
            return this.f28436b.getDelay(timeUnit);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends Zf.b.i<Void> implements Runnable {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Runnable f28437h;

        public b(Runnable runnable) {
            runnable.getClass();
            this.f28437h = runnable;
        }

        @Override // Zf.b
        public final String j() {
            String strValueOf = String.valueOf(this.f28437h);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 7);
            sb2.append("task=[");
            sb2.append(strValueOf);
            sb2.append("]");
            return sb2.toString();
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f28437h.run();
            } catch (Throwable th2) {
                m(th2);
                Object obj = Tf.t.f21515a;
                if (th2 instanceof RuntimeException) {
                    throw ((RuntimeException) th2);
                }
                if (!(th2 instanceof Error)) {
                    throw new RuntimeException(th2);
                }
                throw ((Error) th2);
            }
        }
    }

    public u(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.f28435b = scheduledExecutorService;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Callable callable, long j10, TimeUnit timeUnit) {
        w wVar = new w(callable);
        return new a(wVar, this.f28435b.schedule(wVar, j10, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        b bVar = new b(runnable);
        return new a(bVar, this.f28435b.scheduleAtFixedRate(bVar, j10, j11, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        b bVar = new b(runnable);
        return new a(bVar, this.f28435b.scheduleWithFixedDelay(bVar, j10, j11, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j10, TimeUnit timeUnit) {
        w wVar = new w(Executors.callable(runnable, null));
        return new a(wVar, this.f28435b.schedule(wVar, j10, timeUnit));
    }
}
