package p443vg;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicLong f77765a;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractRunnableC6349d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f77766a;

        public a(Runnable runnable) {
            this.f77766a = runnable;
        }

        @Override // p443vg.AbstractRunnableC6349d
        public final void a() {
            this.f77766a.run();
        }
    }

    public G(AtomicLong atomicLong) {
        this.f77765a = atomicLong;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = Executors.defaultThreadFactory().newThread(new a(runnable));
        threadNewThread.setName("awaitEvenIfOnMainThread task continuation executor" + this.f77765a.getAndIncrement());
        return threadNewThread;
    }
}
