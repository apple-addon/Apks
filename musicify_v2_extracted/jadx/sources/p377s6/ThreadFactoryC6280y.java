package p377s6;

import com.android.billingclient.api.b;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: s6.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC6280y implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadFactory f75319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicInteger f75320b;

    public ThreadFactoryC6280y(b bVar) {
        Objects.requireNonNull(bVar);
        this.f75319a = Executors.defaultThreadFactory();
        this.f75320b = new AtomicInteger(1);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        AtomicInteger atomicInteger = this.f75320b;
        Thread threadNewThread = this.f75319a.newThread(runnable);
        threadNewThread.setName("PlayBillingLibrary-" + atomicInteger.getAndIncrement());
        return threadNewThread;
    }
}
