package Nc;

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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements ExecutorService {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f13371b = TimeUnit.SECONDS.toMillis(10);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile int f13372c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadPoolExecutor f13373a;

    /* JADX INFO: renamed from: Nc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ThreadFactoryC0129a implements ThreadFactory {

        /* JADX INFO: renamed from: Nc.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0130a extends Thread {
            @Override // java.lang.Thread, java.lang.Runnable
            public final void run() {
                Process.setThreadPriority(9);
                super.run();
            }
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new C0130a(runnable);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ThreadFactoryC0129a f13374a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f13375b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c.C0132a f13376c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f13377d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AtomicInteger f13378e;

        /* JADX INFO: renamed from: Nc.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class RunnableC0131a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Runnable f13379a;

            public RunnableC0131a(Runnable runnable) {
                this.f13379a = runnable;
            }

            @Override // java.lang.Runnable
            public final void run() {
                b bVar = b.this;
                if (bVar.f13377d) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    this.f13379a.run();
                } catch (Throwable unused) {
                    bVar.f13376c.getClass();
                    Log.isLoggable("GlideExecutor", 6);
                }
            }
        }

        public b(ThreadFactoryC0129a threadFactoryC0129a, String str, boolean z10) {
            c.C0132a c0132a = c.f13381a;
            this.f13378e = new AtomicInteger();
            this.f13374a = threadFactoryC0129a;
            this.f13375b = str;
            this.f13376c = c0132a;
            this.f13377d = z10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            RunnableC0131a runnableC0131a = new RunnableC0131a(runnable);
            this.f13374a.getClass();
            ThreadFactoryC0129a.C0130a c0130a = new ThreadFactoryC0129a.C0130a(runnableC0131a);
            c0130a.setName("glide-" + this.f13375b + "-thread-" + this.f13378e.getAndIncrement());
            return c0130a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0132a f13381a = new C0132a();

        /* JADX INFO: renamed from: Nc.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0132a implements c {
        }
    }

    public a(ThreadPoolExecutor threadPoolExecutor) {
        this.f13373a = threadPoolExecutor;
    }

    public static a a() {
        return new a(new ThreadPoolExecutor(0, com.google.android.exoplayer2.util.Log.LOG_LEVEL_OFF, f13371b, TimeUnit.MILLISECONDS, new SynchronousQueue(), new b(new ThreadFactoryC0129a(), "source-unlimited", false)));
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long j10, TimeUnit timeUnit) throws InterruptedException {
        return this.f13373a.awaitTermination(j10, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f13373a.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) throws InterruptedException {
        return this.f13373a.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> T invokeAny(Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
        return (T) this.f13373a.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return this.f13373a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return this.f13373a.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        this.f13373a.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final List<Runnable> shutdownNow() {
        return this.f13373a.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future<?> submit(Runnable runnable) {
        return this.f13373a.submit(runnable);
    }

    public final String toString() {
        return this.f13373a.toString();
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) throws InterruptedException {
        return this.f13373a.invokeAll(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> T invokeAny(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return (T) this.f13373a.invokeAny(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> Future<T> submit(Runnable runnable, T t9) {
        return this.f13373a.submit(runnable, t9);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> Future<T> submit(Callable<T> callable) {
        return this.f13373a.submit(callable);
    }
}
