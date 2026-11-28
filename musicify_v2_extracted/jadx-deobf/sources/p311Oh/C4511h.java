package p311Oh;

import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p017Ah.InterfaceC0136b;
import p017Ah.InterfaceC0137c;
import p1000zh.AbstractC25926l;
import p105Eh.EnumC1102c;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Oh.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4511h extends AbstractC25926l.b {

    /* JADX INFO: renamed from: a */
    public final ScheduledThreadPoolExecutor f15316a;

    /* JADX INFO: renamed from: b */
    public volatile boolean f15317b;

    public C4511h(ThreadFactoryC4512i threadFactoryC4512i) {
        boolean z10 = C4517n.f15327a;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, threadFactoryC4512i);
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(C4517n.f15327a);
        this.f15316a = scheduledThreadPoolExecutor;
    }

    @Override // p1000zh.AbstractC25926l.b
    /* JADX INFO: renamed from: b */
    public final InterfaceC0136b mo6837b(Runnable runnable) {
        return mo6838c(runnable, 0L, null);
    }

    @Override // p1000zh.AbstractC25926l.b
    /* JADX INFO: renamed from: c */
    public final InterfaceC0136b mo6838c(Runnable runnable, long j10, TimeUnit timeUnit) {
        return this.f15317b ? EnumC1102c.INSTANCE : m6841f(runnable, j10, timeUnit, null);
    }

    @Override // p017Ah.InterfaceC0136b
    public final void dispose() {
        if (this.f15317b) {
            return;
        }
        this.f15317b = true;
        this.f15316a.shutdownNow();
    }

    @Override // p017Ah.InterfaceC0136b
    /* JADX INFO: renamed from: e */
    public final boolean mo318e() {
        return this.f15317b;
    }

    /* JADX INFO: renamed from: f */
    public final RunnableC4515l m6841f(Runnable runnable, long j10, TimeUnit timeUnit, InterfaceC0137c interfaceC0137c) {
        RunnableC4515l runnableC4515l = new RunnableC4515l(runnable, interfaceC0137c, true);
        if (interfaceC0137c == null || interfaceC0137c.mo316c(runnableC4515l)) {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f15316a;
            try {
                runnableC4515l.m6842a(j10 <= 0 ? scheduledThreadPoolExecutor.submit((Callable) runnableC4515l) : scheduledThreadPoolExecutor.schedule((Callable) runnableC4515l, j10, timeUnit));
                return runnableC4515l;
            } catch (RejectedExecutionException e10) {
                if (interfaceC0137c != null) {
                    interfaceC0137c.mo314a(runnableC4515l);
                }
                C7220a.m9702a(e10);
            }
        }
        return runnableC4515l;
    }
}
