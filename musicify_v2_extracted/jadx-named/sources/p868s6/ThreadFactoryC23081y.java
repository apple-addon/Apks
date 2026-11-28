package p868s6;

import com.android.billingclient.api.C10474b;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: s6.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC23081y implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final ThreadFactory f77047a;

    /* JADX INFO: renamed from: b */
    public final AtomicInteger f77048b;

    public ThreadFactoryC23081y(C10474b c10474b) {
        Objects.requireNonNull(c10474b);
        this.f77047a = Executors.defaultThreadFactory();
        this.f77048b = new AtomicInteger(1);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        AtomicInteger atomicInteger = this.f77048b;
        Thread threadNewThread = this.f77047a.newThread(runnable);
        threadNewThread.setName("PlayBillingLibrary-" + atomicInteger.getAndIncrement());
        return threadNewThread;
    }
}
