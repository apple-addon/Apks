package p292Nj;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: renamed from: Nj.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4103h implements InterfaceC4105i {

    /* JADX INFO: renamed from: a */
    public final ScheduledFuture f13804a;

    public C4103h(ScheduledFuture scheduledFuture) {
        this.f13804a = scheduledFuture;
    }

    @Override // p292Nj.InterfaceC4105i
    /* JADX INFO: renamed from: a */
    public final void mo6206a(Throwable th2) {
        this.f13804a.cancel(false);
    }

    public final String toString() {
        return "CancelFutureOnCancel[" + this.f13804a + ']';
    }
}
