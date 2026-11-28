package Nj;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: renamed from: Nj.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1701h implements InterfaceC1703i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScheduledFuture f13630a;

    public C1701h(ScheduledFuture scheduledFuture) {
        this.f13630a = scheduledFuture;
    }

    @Override // Nj.InterfaceC1703i
    public final void a(Throwable th2) {
        this.f13630a.cancel(false);
    }

    public final String toString() {
        return "CancelFutureOnCancel[" + this.f13630a + ']';
    }
}
