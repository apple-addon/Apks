package Nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z implements Nj.InterfaceC1688a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.ScheduledFuture f13598a;

    public Z(java.util.concurrent.ScheduledFuture r1) {
            r0 = this;
            r0.<init>()
            r0.f13598a = r1
            return
    }

    @Override // Nj.InterfaceC1688a0
    public final void dispose() {
            r1 = this;
            java.util.concurrent.ScheduledFuture r1 = r1.f13598a
            r0 = 0
            r1.cancel(r0)
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DisposableFutureHandle["
            r0.<init>(r1)
            java.util.concurrent.ScheduledFuture r2 = r2.f13598a
            r0.append(r2)
            r2 = 93
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
