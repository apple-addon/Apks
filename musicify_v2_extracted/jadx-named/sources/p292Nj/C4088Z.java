package p292Nj;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: renamed from: Nj.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4088Z implements InterfaceC4090a0 {

    /* JADX INFO: renamed from: a */
    public final ScheduledFuture f13772a;

    public C4088Z(ScheduledFuture scheduledFuture) {
        this.f13772a = scheduledFuture;
    }

    @Override // p292Nj.InterfaceC4090a0
    public final void dispose() {
        this.f13772a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.f13772a + ']';
    }
}
