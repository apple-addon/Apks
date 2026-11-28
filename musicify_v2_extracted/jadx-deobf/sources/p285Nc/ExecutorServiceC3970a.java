package p285Nc;

import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: Nc.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorServiceC3970a implements ExecutorService {

    /* JADX INFO: renamed from: b */
    public static final long f13541b = TimeUnit.SECONDS.toMillis(10);

    /* JADX INFO: renamed from: c */
    public static volatile int f13542c;

    /* JADX INFO: renamed from: a */
    public final ThreadPoolExecutor f13543a;

    /* JADX INFO: renamed from: Nc.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements ThreadFactory {

        /* JADX INFO: renamed from: Nc.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C25989a extends Thread {
            @Override // java.lang.Thread, java.lang.Runnable
            public final void run() {
                Process.setThreadPriority(9);
                super.run();
            }
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new C25989a(runnable);
        }
    }

    /* JADX INFO: renamed from: Nc.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        public final a f13544a;

        /* JADX INFO: renamed from: b */
        public final String f13545b;

        /* JADX INFO: renamed from: c */
        public final c.a f13546c;

        /* JADX INFO: renamed from: d */
        public final boolean f13547d;

        /* JADX INFO: renamed from: e */
        public final AtomicInteger f13548e;

        /* JADX INFO: renamed from: Nc.a$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Runnable f13549a;

            public a(Runnable runnable) {
                this.f13549a = runnable;
            }

            @Override // java.lang.Runnable
            public final void run() {
                b bVar = b.this;
                if (bVar.f13547d) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    this.f13549a.run();
                } catch (Throwable unused) {
                    bVar.f13546c.getClass();
                    Log.isLoggable("GlideExecutor", 6);
                }
            }
        }

        public b(a aVar, String str, boolean z10) {
            c.a aVar2 = c.f13551a;
            this.f13548e = new AtomicInteger();
            this.f13544a = aVar;
            this.f13545b = str;
            this.f13546c = aVar2;
            this.f13547d = z10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            a aVar = new a(runnable);
            this.f13544a.getClass();
            a.C25989a c25989a = new a.C25989a(aVar);
            c25989a.setName("glide-" + this.f13545b + "-thread-" + this.f13548e.getAndIncrement());
            return c25989a;
        }
    }

    /* JADX INFO: renamed from: Nc.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {

        /* JADX INFO: renamed from: a */
        public static final a f13551a = new a();

        /* JADX INFO: renamed from: Nc.a$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements c {
        }
    }

    public ExecutorServiceC3970a(ThreadPoolExecutor threadPoolExecutor) {
        this.f13543a = threadPoolExecutor;
    }

    /* JADX INFO: renamed from: a */
    public static ExecutorServiceC3970a m6059a() {
        return new ExecutorServiceC3970a(new ThreadPoolExecutor(0, com.google.android.exoplayer2.util.Log.LOG_LEVEL_OFF, f13541b, TimeUnit.MILLISECONDS, new SynchronousQueue(), new b(new a(), "source-unlimited", false)));
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long j10, TimeUnit timeUnit) throws InterruptedException {
        return this.f13543a.awaitTermination(j10, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f13543a.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) throws InterruptedException {
        return this.f13543a.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> T invokeAny(Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
        return (T) this.f13543a.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return this.f13543a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return this.f13543a.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        this.f13543a.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final List<Runnable> shutdownNow() {
        return this.f13543a.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future<?> submit(Runnable runnable) {
        return this.f13543a.submit(runnable);
    }

    public final String toString() {
        return this.f13543a.toString();
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) throws InterruptedException {
        return this.f13543a.invokeAll(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> T invokeAny(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return (T) this.f13543a.invokeAny(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> Future<T> submit(Runnable runnable, T t9) {
        return this.f13543a.submit(runnable, t9);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> Future<T> submit(Callable<T> callable) {
        return this.f13543a.submit(callable);
    }
}
