package p377s6;

/* JADX INFO: renamed from: s6.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC6280y implements java.util.concurrent.ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.ThreadFactory f75319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicInteger f75320b;

    public ThreadFactoryC6280y(com.android.billingclient.api.b r2) {
            r1 = this;
            java.util.Objects.requireNonNull(r2)
            r1.<init>()
            java.util.concurrent.ThreadFactory r2 = java.util.concurrent.Executors.defaultThreadFactory()
            r1.f75319a = r2
            java.util.concurrent.atomic.AtomicInteger r2 = new java.util.concurrent.atomic.AtomicInteger
            r0 = 1
            r2.<init>(r0)
            r1.f75320b = r2
            return
    }

    @Override // java.util.concurrent.ThreadFactory
    public final java.lang.Thread newThread(java.lang.Runnable r3) {
            r2 = this;
            java.util.concurrent.atomic.AtomicInteger r0 = r2.f75320b
            java.util.concurrent.ThreadFactory r2 = r2.f75319a
            java.lang.Thread r2 = r2.newThread(r3)
            int r3 = r0.getAndIncrement()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PlayBillingLibrary-"
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.setName(r3)
            return r2
    }
}
