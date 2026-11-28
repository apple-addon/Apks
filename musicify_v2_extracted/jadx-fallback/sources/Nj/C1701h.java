package Nj;

/* JADX INFO: renamed from: Nj.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1701h implements Nj.InterfaceC1703i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.ScheduledFuture f13630a;

    public C1701h(java.util.concurrent.ScheduledFuture r1) {
            r0 = this;
            r0.<init>()
            r0.f13630a = r1
            return
    }

    @Override // Nj.InterfaceC1703i
    public final void a(java.lang.Throwable r1) {
            r0 = this;
            java.util.concurrent.ScheduledFuture r0 = r0.f13630a
            r1 = 0
            r0.cancel(r1)
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CancelFutureOnCancel["
            r0.<init>(r1)
            java.util.concurrent.ScheduledFuture r2 = r2.f13630a
            r0.append(r2)
            r2 = 93
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
