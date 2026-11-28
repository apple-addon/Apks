package p311Oh;

import com.apple.android.music.library3.librarypin.C13012j;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p017Ah.C0135a;
import p017Ah.InterfaceC0136b;
import p1000zh.AbstractC25926l;
import p1003zk.InterfaceC25950b;
import p105Eh.C1103d;
import p105Eh.EnumC1102c;
import p250Lh.C3544c;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Oh.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4505b extends AbstractC25926l implements InterfaceC4516m {

    /* JADX INFO: renamed from: d */
    public static final b f15260d;

    /* JADX INFO: renamed from: e */
    public static final ThreadFactoryC4512i f15261e;

    /* JADX INFO: renamed from: f */
    public static final int f15262f;

    /* JADX INFO: renamed from: g */
    public static final c f15263g;

    /* JADX INFO: renamed from: c */
    public final AtomicReference<b> f15264c;

    /* JADX INFO: renamed from: Oh.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC25926l.b {

        /* JADX INFO: renamed from: a */
        public final C1103d f15265a;

        /* JADX INFO: renamed from: b */
        public final C0135a f15266b;

        /* JADX INFO: renamed from: c */
        public final C1103d f15267c;

        /* JADX INFO: renamed from: d */
        public final c f15268d;

        /* JADX INFO: renamed from: e */
        public volatile boolean f15269e;

        public a(c cVar) {
            this.f15268d = cVar;
            C1103d c1103d = new C1103d();
            this.f15265a = c1103d;
            C0135a c0135a = new C0135a();
            this.f15266b = c0135a;
            C1103d c1103d2 = new C1103d();
            this.f15267c = c1103d2;
            c1103d2.mo316c(c1103d);
            c1103d2.mo316c(c0135a);
        }

        @Override // p1000zh.AbstractC25926l.b
        /* JADX INFO: renamed from: b */
        public final InterfaceC0136b mo6837b(Runnable runnable) {
            return this.f15269e ? EnumC1102c.INSTANCE : this.f15268d.m6841f(runnable, 0L, TimeUnit.MILLISECONDS, this.f15265a);
        }

        @Override // p1000zh.AbstractC25926l.b
        /* JADX INFO: renamed from: c */
        public final InterfaceC0136b mo6838c(Runnable runnable, long j10, TimeUnit timeUnit) {
            return this.f15269e ? EnumC1102c.INSTANCE : this.f15268d.m6841f(runnable, j10, timeUnit, this.f15266b);
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            if (this.f15269e) {
                return;
            }
            this.f15269e = true;
            this.f15267c.dispose();
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return this.f15269e;
        }
    }

    /* JADX INFO: renamed from: Oh.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC4516m {

        /* JADX INFO: renamed from: a */
        public final int f15270a;

        /* JADX INFO: renamed from: b */
        public final c[] f15271b;

        /* JADX INFO: renamed from: c */
        public long f15272c;

        public b(int i10, ThreadFactoryC4512i threadFactoryC4512i) {
            this.f15270a = i10;
            this.f15271b = new c[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                this.f15271b[i11] = new c(threadFactoryC4512i);
            }
        }

        @Override // p311Oh.InterfaceC4516m
        /* JADX INFO: renamed from: a */
        public final void mo6833a(int i10, C3544c.b bVar) {
            C3544c c3544c = C3544c.this;
            InterfaceC25950b<T>[] interfaceC25950bArr = bVar.f11943b;
            InterfaceC25950b<? super T>[] interfaceC25950bArr2 = bVar.f11942a;
            int i11 = this.f15270a;
            if (i11 == 0) {
                for (int i12 = 0; i12 < i10; i12++) {
                    c3544c.m5475h1(i12, interfaceC25950bArr2, interfaceC25950bArr, C4505b.f15263g);
                }
                return;
            }
            int i13 = ((int) this.f15272c) % i11;
            for (int i14 = 0; i14 < i10; i14++) {
                c3544c.m5475h1(i14, interfaceC25950bArr2, interfaceC25950bArr, new a(this.f15271b[i13]));
                i13++;
                if (i13 == i11) {
                    i13 = 0;
                }
            }
            this.f15272c = i13;
        }

        /* JADX INFO: renamed from: b */
        public final c m6839b() {
            int i10 = this.f15270a;
            if (i10 == 0) {
                return C4505b.f15263g;
            }
            long j10 = this.f15272c;
            this.f15272c = 1 + j10;
            return this.f15271b[(int) (j10 % ((long) i10))];
        }
    }

    /* JADX INFO: renamed from: Oh.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends C4511h {
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        int iIntValue = Integer.getInteger("rx3.computation-threads", 0).intValue();
        if (iIntValue > 0 && iIntValue <= iAvailableProcessors) {
            iAvailableProcessors = iIntValue;
        }
        f15262f = iAvailableProcessors;
        c cVar = new c(new ThreadFactoryC4512i("RxComputationShutdown"));
        f15263g = cVar;
        cVar.dispose();
        ThreadFactoryC4512i threadFactoryC4512i = new ThreadFactoryC4512i("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx3.computation-priority", 5).intValue())), true);
        f15261e = threadFactoryC4512i;
        b bVar = new b(0, threadFactoryC4512i);
        f15260d = bVar;
        for (c cVar2 : bVar.f15271b) {
            cVar2.dispose();
        }
    }

    public C4505b() {
        AtomicReference<b> atomicReference;
        ThreadFactoryC4512i threadFactoryC4512i = f15261e;
        b bVar = f15260d;
        this.f15264c = new AtomicReference<>(bVar);
        b bVar2 = new b(f15262f, threadFactoryC4512i);
        do {
            atomicReference = this.f15264c;
            if (atomicReference.compareAndSet(bVar, bVar2)) {
                return;
            }
        } while (atomicReference.get() == bVar);
        c[] cVarArr = bVar2.f15271b;
        for (c cVar : cVarArr) {
            cVar.dispose();
        }
    }

    @Override // p311Oh.InterfaceC4516m
    /* JADX INFO: renamed from: a */
    public final void mo6833a(int i10, C3544c.b bVar) {
        C13012j.m16724i(i10, "number > 0 required");
        this.f15264c.get().mo6833a(i10, bVar);
    }

    @Override // p1000zh.AbstractC25926l
    /* JADX INFO: renamed from: b */
    public final AbstractC25926l.b mo6834b() {
        return new a(this.f15264c.get().m6839b());
    }

    @Override // p1000zh.AbstractC25926l
    /* JADX INFO: renamed from: d */
    public final InterfaceC0136b mo6835d(Runnable runnable, long j10, TimeUnit timeUnit) {
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        c cVarM6839b = this.f15264c.get().m6839b();
        cVarM6839b.getClass();
        CallableC4514k callableC4514k = new CallableC4514k(runnable, true);
        try {
            callableC4514k.m6832a(cVarM6839b.f15316a.submit(callableC4514k));
            return callableC4514k;
        } catch (RejectedExecutionException e10) {
            C7220a.m9702a(e10);
            return EnumC1102c.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC0136b m6836e(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        c cVarM6839b = this.f15264c.get().m6839b();
        cVarM6839b.getClass();
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = cVarM6839b.f15316a;
        if (j11 > 0) {
            RunnableC4513j runnableC4513j = new RunnableC4513j(runnable, true);
            try {
                runnableC4513j.m6832a(scheduledThreadPoolExecutor.scheduleAtFixedRate(runnableC4513j, j10, j11, timeUnit));
                return runnableC4513j;
            } catch (RejectedExecutionException e10) {
                C7220a.m9702a(e10);
                return EnumC1102c.INSTANCE;
            }
        }
        CallableC4508e callableC4508e = new CallableC4508e(runnable, scheduledThreadPoolExecutor);
        try {
            Future<?> futureSubmit = j10 <= 0 ? scheduledThreadPoolExecutor.submit(callableC4508e) : scheduledThreadPoolExecutor.schedule(callableC4508e, j10, timeUnit);
            loop0: while (true) {
                AtomicReference<Future<?>> atomicReference = callableC4508e.f15292c;
                Future<?> future = atomicReference.get();
                if (future != CallableC4508e.f15289f) {
                    while (!atomicReference.compareAndSet(future, futureSubmit)) {
                        if (atomicReference.get() != future) {
                        }
                    }
                    break loop0;
                }
                futureSubmit.cancel(callableC4508e.f15294e != Thread.currentThread());
                break;
            }
            return callableC4508e;
        } catch (RejectedExecutionException e11) {
            C7220a.m9702a(e11);
            return EnumC1102c.INSTANCE;
        }
    }
}
