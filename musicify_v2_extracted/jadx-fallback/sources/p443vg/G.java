package p443vg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G implements java.util.concurrent.ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.concurrent.atomic.AtomicLong f77765a;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends p443vg.AbstractRunnableC6349d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Runnable f77766a;

        public a(java.lang.Runnable r1) {
                r0 = this;
                r0.<init>()
                r0.f77766a = r1
                return
        }

        @Override // p443vg.AbstractRunnableC6349d
        public final void a() {
                r0 = this;
                java.lang.Runnable r0 = r0.f77766a
                r0.run()
                return
        }
    }

    public G(java.util.concurrent.atomic.AtomicLong r1) {
            r0 = this;
            r0.<init>()
            r0.f77765a = r1
            return
    }

    @Override // java.util.concurrent.ThreadFactory
    public final java.lang.Thread newThread(java.lang.Runnable r4) {
            r3 = this;
            java.util.concurrent.ThreadFactory r0 = java.util.concurrent.Executors.defaultThreadFactory()
            vg.G$a r1 = new vg.G$a
            r1.<init>(r4)
            java.lang.Thread r4 = r0.newThread(r1)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "awaitEvenIfOnMainThread task continuation executor"
            r0.<init>(r1)
            java.util.concurrent.atomic.AtomicLong r3 = r3.f77765a
            long r1 = r3.getAndIncrement()
            r0.append(r1)
            java.lang.String r3 = r0.toString()
            r4.setName(r3)
            return r4
    }
}
