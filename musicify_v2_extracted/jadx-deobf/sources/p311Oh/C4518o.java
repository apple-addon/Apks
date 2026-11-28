package p311Oh;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p017Ah.C0135a;
import p017Ah.InterfaceC0136b;
import p1000zh.AbstractC25926l;
import p105Eh.EnumC1102c;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Oh.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4518o extends AbstractC25926l {

    /* JADX INFO: renamed from: d */
    public static final ThreadFactoryC4512i f15328d;

    /* JADX INFO: renamed from: c */
    public final AtomicReference<ScheduledExecutorService> f15329c;

    /* JADX INFO: renamed from: Oh.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC25926l.b {

        /* JADX INFO: renamed from: a */
        public final ScheduledExecutorService f15330a;

        /* JADX INFO: renamed from: b */
        public final C0135a f15331b = new C0135a();

        /* JADX INFO: renamed from: c */
        public volatile boolean f15332c;

        public a(ScheduledExecutorService scheduledExecutorService) {
            this.f15330a = scheduledExecutorService;
        }

        @Override // p1000zh.AbstractC25926l.b
        /* JADX INFO: renamed from: c */
        public final InterfaceC0136b mo6838c(Runnable runnable, long j10, TimeUnit timeUnit) {
            if (this.f15332c) {
                return EnumC1102c.INSTANCE;
            }
            RunnableC4515l runnableC4515l = new RunnableC4515l(runnable, this.f15331b, true);
            this.f15331b.mo316c(runnableC4515l);
            try {
                runnableC4515l.m6842a(j10 <= 0 ? this.f15330a.submit((Callable) runnableC4515l) : this.f15330a.schedule((Callable) runnableC4515l, j10, timeUnit));
                return runnableC4515l;
            } catch (RejectedExecutionException e10) {
                dispose();
                C7220a.m9702a(e10);
                return EnumC1102c.INSTANCE;
            }
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            if (this.f15332c) {
                return;
            }
            this.f15332c = true;
            this.f15331b.dispose();
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return this.f15332c;
        }
    }

    static {
        Executors.newScheduledThreadPool(0).shutdown();
        f15328d = new ThreadFactoryC4512i("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx3.single-priority", 5).intValue())), true);
    }

    public C4518o() {
        AtomicReference<ScheduledExecutorService> atomicReference = new AtomicReference<>();
        this.f15329c = atomicReference;
        boolean z10 = C4517n.f15327a;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, f15328d);
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(C4517n.f15327a);
        atomicReference.lazySet(scheduledThreadPoolExecutor);
    }

    @Override // p1000zh.AbstractC25926l
    /* JADX INFO: renamed from: b */
    public final AbstractC25926l.b mo6834b() {
        return new a(this.f15329c.get());
    }

    @Override // p1000zh.AbstractC25926l
    /* JADX INFO: renamed from: d */
    public final InterfaceC0136b mo6835d(Runnable runnable, long j10, TimeUnit timeUnit) {
        CallableC4514k callableC4514k = new CallableC4514k(runnable, true);
        AtomicReference<ScheduledExecutorService> atomicReference = this.f15329c;
        try {
            callableC4514k.m6832a(j10 <= 0 ? atomicReference.get().submit(callableC4514k) : atomicReference.get().schedule(callableC4514k, j10, timeUnit));
            return callableC4514k;
        } catch (RejectedExecutionException e10) {
            C7220a.m9702a(e10);
            return EnumC1102c.INSTANCE;
        }
    }
}
