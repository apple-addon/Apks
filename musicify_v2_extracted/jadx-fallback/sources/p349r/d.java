package p349r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends p082de.AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f74653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.ExecutorService f74654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile android.os.Handler f74655d;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.util.concurrent.ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicInteger f74656a;

        public a() {
                r2 = this;
                r2.<init>()
                java.util.concurrent.atomic.AtomicInteger r0 = new java.util.concurrent.atomic.AtomicInteger
                r1 = 0
                r0.<init>(r1)
                r2.f74656a = r0
                return
        }

        @Override // java.util.concurrent.ThreadFactory
        public final java.lang.Thread newThread(java.lang.Runnable r3) {
                r2 = this;
                java.lang.Thread r0 = new java.lang.Thread
                r0.<init>(r3)
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r1 = "arch_disk_io_"
                r3.<init>(r1)
                java.util.concurrent.atomic.AtomicInteger r2 = r2.f74656a
                int r2 = r2.getAndIncrement()
                r3.append(r2)
                java.lang.String r2 = r3.toString()
                r0.setName(r2)
                return r0
        }
    }

    public d() {
            r2 = this;
            r0 = 24
            r2.<init>(r0)
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r2.f74653b = r0
            r.d$a r0 = new r.d$a
            r0.<init>()
            r1 = 4
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newFixedThreadPool(r1, r0)
            r2.f74654c = r0
            return
    }

    public final boolean h1() {
            r1 = this;
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            java.lang.Thread r1 = r1.getThread()
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            if (r1 != r0) goto L10
            r1 = 1
            return r1
        L10:
            r1 = 0
            return r1
    }
}
