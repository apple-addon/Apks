package vg;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: vg.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ThreadFactoryC23769G implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AtomicLong f79527a;

    /* JADX INFO: renamed from: vg.G$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractRunnableC23785d {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Runnable f79528a;

        public a(Runnable runnable) {
            this.f79528a = runnable;
        }

        @Override // vg.AbstractRunnableC23785d
        /* JADX INFO: renamed from: a */
        public final void mo30128a() {
            this.f79528a.run();
        }
    }

    public ThreadFactoryC23769G(AtomicLong atomicLong) {
        this.f79527a = atomicLong;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = Executors.defaultThreadFactory().newThread(new a(runnable));
        threadNewThread.setName("awaitEvenIfOnMainThread task continuation executor" + this.f79527a.getAndIncrement());
        return threadNewThread;
    }
}
