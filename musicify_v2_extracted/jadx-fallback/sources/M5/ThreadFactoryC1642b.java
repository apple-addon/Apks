package M5;

/* JADX INFO: renamed from: M5.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC1642b implements java.util.concurrent.ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicInteger f12251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f12252b;

    public ThreadFactoryC1642b(boolean r2) {
            r1 = this;
            r1.<init>()
            r1.f12252b = r2
            java.util.concurrent.atomic.AtomicInteger r2 = new java.util.concurrent.atomic.AtomicInteger
            r0 = 0
            r2.<init>(r0)
            r1.f12251a = r2
            return
    }

    @Override // java.util.concurrent.ThreadFactory
    public final java.lang.Thread newThread(java.lang.Runnable r3) {
            r2 = this;
            java.lang.String r0 = "runnable"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = r2.f12252b
            if (r0 == 0) goto Lc
            java.lang.String r0 = "WM.task-"
            goto Le
        Lc:
            java.lang.String r0 = "androidx.work-"
        Le:
            java.lang.Thread r1 = new java.lang.Thread
            java.lang.StringBuilder r0 = G3.f.c(r0)
            java.util.concurrent.atomic.AtomicInteger r2 = r2.f12251a
            int r2 = r2.incrementAndGet()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            r1.<init>(r3, r2)
            return r1
    }
}
