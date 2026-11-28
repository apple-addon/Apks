package p840r;

import android.os.Handler;
import android.os.Looper;
import de.AbstractC18125f;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: r.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C22897d extends AbstractC18125f {

    /* JADX INFO: renamed from: b */
    public final Object f76371b;

    /* JADX INFO: renamed from: c */
    public final ExecutorService f76372c;

    /* JADX INFO: renamed from: d */
    public volatile Handler f76373d;

    /* JADX INFO: renamed from: r.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        public final AtomicInteger f76374a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("arch_disk_io_" + this.f76374a.getAndIncrement());
            return thread;
        }
    }

    public C22897d() {
        super(24);
        this.f76371b = new Object();
        this.f76372c = Executors.newFixedThreadPool(4, new a());
    }

    /* JADX INFO: renamed from: h1 */
    public final boolean m29225h1() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }
}
