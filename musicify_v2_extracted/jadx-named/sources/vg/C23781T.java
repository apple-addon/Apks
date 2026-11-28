package vg;

import android.os.Looper;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import p046C2.C0481g;
import p452Ve.AbstractC7201k;

/* JADX INFO: renamed from: vg.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23781T {

    /* JADX INFO: renamed from: a */
    public static final ExecutorService f79555a;

    static {
        ExecutorService executorServiceUnconfigurableExecutorService = Executors.unconfigurableExecutorService(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactoryC23769G(new AtomicLong(1L)), new ThreadPoolExecutor.DiscardPolicy()));
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Runtime.getRuntime().addShutdownHook(new Thread(new C23770H(executorServiceUnconfigurableExecutorService), "Crashlytics Shutdown Hook for awaitEvenIfOnMainThread task continuation executor"));
        f79555a = executorServiceUnconfigurableExecutorService;
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static void m30145a(AbstractC7201k abstractC7201k) throws InterruptedException, TimeoutException {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        abstractC7201k.mo9668h(f79555a, new C0481g(countDownLatch));
        if (Looper.getMainLooper() == Looper.myLooper()) {
            countDownLatch.await(3000L, TimeUnit.MILLISECONDS);
        } else {
            countDownLatch.await(4000L, TimeUnit.MILLISECONDS);
        }
        if (abstractC7201k.mo9675o()) {
            abstractC7201k.mo9671k();
        } else {
            if (abstractC7201k.mo9673m()) {
                throw new CancellationException("Task is already canceled");
            }
            if (!abstractC7201k.mo9674n()) {
                throw new TimeoutException();
            }
            throw new IllegalStateException(abstractC7201k.mo9670j());
        }
    }
}
