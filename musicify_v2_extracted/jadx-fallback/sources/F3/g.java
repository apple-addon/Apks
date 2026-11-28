package F3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Tf.r {
    @Override // Tf.r
    public final java.lang.Object get() {
            r1 = this;
            java.util.concurrent.ExecutorService r1 = java.util.concurrent.Executors.newSingleThreadExecutor()
            boolean r0 = r1 instanceof Zf.r
            if (r0 == 0) goto Lb
            Zf.r r1 = (Zf.r) r1
            return r1
        Lb:
            boolean r0 = r1 instanceof java.util.concurrent.ScheduledExecutorService
            if (r0 == 0) goto L17
            Zf.u r0 = new Zf.u
            java.util.concurrent.ScheduledExecutorService r1 = (java.util.concurrent.ScheduledExecutorService) r1
            r0.<init>(r1)
            return r0
        L17:
            Zf.t r0 = new Zf.t
            r0.<init>(r1)
            return r0
    }
}
