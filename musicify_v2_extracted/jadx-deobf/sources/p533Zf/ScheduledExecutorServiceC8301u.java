package p533Zf;

import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p413Tf.C6478t;

/* JADX INFO: renamed from: Zf.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ScheduledExecutorServiceC8301u extends C8300t implements ScheduledExecutorService {

    /* JADX INFO: renamed from: b */
    public final ScheduledExecutorService f28842b;

    /* JADX INFO: renamed from: Zf.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<V> extends AbstractC8291k.a<V> implements ScheduledFuture {

        /* JADX INFO: renamed from: b */
        public final ScheduledFuture<?> f28843b;

        public a(AbstractC8282b abstractC8282b, ScheduledFuture scheduledFuture) {
            super(abstractC8282b);
            this.f28843b = scheduledFuture;
        }

        @Override // p533Zf.AbstractFutureC8290j, java.util.concurrent.Future
        public final boolean cancel(boolean z10) {
            boolean zCancel = super.cancel(z10);
            if (zCancel) {
                this.f28843b.cancel(z10);
            }
            return zCancel;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Delayed delayed) {
            return this.f28843b.compareTo(delayed);
        }

        @Override // java.util.concurrent.Delayed
        public final long getDelay(TimeUnit timeUnit) {
            return this.f28843b.getDelay(timeUnit);
        }
    }

    /* JADX INFO: renamed from: Zf.u$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC8282b.i<Void> implements Runnable {

        /* JADX INFO: renamed from: h */
        public final Runnable f28844h;

        public b(Runnable runnable) {
            runnable.getClass();
            this.f28844h = runnable;
        }

        @Override // p533Zf.AbstractC8282b
        /* JADX INFO: renamed from: j */
        public final String mo10823j() {
            String strValueOf = String.valueOf(this.f28844h);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 7);
            sb2.append("task=[");
            sb2.append(strValueOf);
            sb2.append("]");
            return sb2.toString();
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f28844h.run();
            } catch (Throwable th2) {
                m10834m(th2);
                Object obj = C6478t.f21781a;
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

    public ScheduledExecutorServiceC8301u(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.f28842b = scheduledExecutorService;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Callable callable, long j10, TimeUnit timeUnit) {
        RunnableFutureC8303w runnableFutureC8303w = new RunnableFutureC8303w(callable);
        return new a(runnableFutureC8303w, this.f28842b.schedule(runnableFutureC8303w, j10, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        b bVar = new b(runnable);
        return new a(bVar, this.f28842b.scheduleAtFixedRate(bVar, j10, j11, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        b bVar = new b(runnable);
        return new a(bVar, this.f28842b.scheduleWithFixedDelay(bVar, j10, j11, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j10, TimeUnit timeUnit) {
        RunnableFutureC8303w runnableFutureC8303w = new RunnableFutureC8303w(Executors.callable(runnable, null));
        return new a(runnableFutureC8303w, this.f28842b.schedule(runnableFutureC8303w, j10, timeUnit));
    }
}
