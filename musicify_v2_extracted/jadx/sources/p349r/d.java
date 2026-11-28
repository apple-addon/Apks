package p349r;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import p082de.AbstractC4927f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f74653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ExecutorService f74654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile Handler f74655d;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicInteger f74656a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("arch_disk_io_" + this.f74656a.getAndIncrement());
            return thread;
        }
    }

    public d() {
        super(24);
        this.f74653b = new Object();
        this.f74654c = Executors.newFixedThreadPool(4, new a());
    }

    public final boolean h1() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }
}
