package Nj;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z implements InterfaceC1688a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScheduledFuture f13598a;

    public Z(ScheduledFuture scheduledFuture) {
        this.f13598a = scheduledFuture;
    }

    @Override // Nj.InterfaceC1688a0
    public final void dispose() {
        this.f13598a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.f13598a + ']';
    }
}
