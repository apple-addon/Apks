package Oh;

import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class h extends zh.l.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f15127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f15128b;

    public h(i iVar) {
        boolean z10 = n.f15138a;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, iVar);
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(n.f15138a);
        this.f15127a = scheduledThreadPoolExecutor;
    }

    @Override // zh.l.b
    public final Ah.b b(Runnable runnable) {
        return c(runnable, 0L, null);
    }

    @Override // zh.l.b
    public final Ah.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
        return this.f15128b ? Eh.c.INSTANCE : f(runnable, j10, timeUnit, null);
    }

    @Override // Ah.b
    public final void dispose() {
        if (this.f15128b) {
            return;
        }
        this.f15128b = true;
        this.f15127a.shutdownNow();
    }

    @Override // Ah.b
    public final boolean e() {
        return this.f15128b;
    }

    public final l f(Runnable runnable, long j10, TimeUnit timeUnit, Ah.c cVar) {
        l lVar = new l(runnable, cVar, true);
        if (cVar == null || cVar.c(lVar)) {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f15127a;
            try {
                lVar.a(j10 <= 0 ? scheduledThreadPoolExecutor.submit((Callable) lVar) : scheduledThreadPoolExecutor.schedule((Callable) lVar, j10, timeUnit));
                return lVar;
            } catch (RejectedExecutionException e10) {
                if (cVar != null) {
                    cVar.a(lVar);
                }
                Vh.a.a(e10);
            }
        }
        return lVar;
    }
}
