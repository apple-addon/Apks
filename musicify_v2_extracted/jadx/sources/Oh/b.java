package Oh;

import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends p522zh.l implements m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0157b f15071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f15072e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f15073f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f15074g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference<C0157b> f15075c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends zh.l.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Eh.d f15076a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ah.a f15077b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Eh.d f15078c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final c f15079d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile boolean f15080e;

        public a(c cVar) {
            this.f15079d = cVar;
            Eh.d dVar = new Eh.d();
            this.f15076a = dVar;
            Ah.a aVar = new Ah.a();
            this.f15077b = aVar;
            Eh.d dVar2 = new Eh.d();
            this.f15078c = dVar2;
            dVar2.c(dVar);
            dVar2.c(aVar);
        }

        @Override // zh.l.b
        public final Ah.b b(Runnable runnable) {
            return this.f15080e ? Eh.c.INSTANCE : this.f15079d.f(runnable, 0L, TimeUnit.MILLISECONDS, this.f15076a);
        }

        @Override // zh.l.b
        public final Ah.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
            return this.f15080e ? Eh.c.INSTANCE : this.f15079d.f(runnable, j10, timeUnit, this.f15077b);
        }

        @Override // Ah.b
        public final void dispose() {
            if (this.f15080e) {
                return;
            }
            this.f15080e = true;
            this.f15078c.dispose();
        }

        @Override // Ah.b
        public final boolean e() {
            return this.f15080e;
        }
    }

    /* JADX INFO: renamed from: Oh.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0157b implements m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f15081a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c[] f15082b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f15083c;

        public C0157b(int i10, i iVar) {
            this.f15081a = i10;
            this.f15082b = new c[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                this.f15082b[i11] = new c(iVar);
            }
        }

        @Override // Oh.m
        public final void a(int i10, Lh.c.b bVar) {
            Lh.c cVar = Lh.c.this;
            zk.b<T>[] bVarArr = bVar.f11806b;
            zk.b<? super T>[] bVarArr2 = bVar.f11805a;
            int i11 = this.f15081a;
            if (i11 == 0) {
                for (int i12 = 0; i12 < i10; i12++) {
                    cVar.h1(i12, bVarArr2, bVarArr, b.f15074g);
                }
                return;
            }
            int i13 = ((int) this.f15083c) % i11;
            for (int i14 = 0; i14 < i10; i14++) {
                cVar.h1(i14, bVarArr2, bVarArr, new a(this.f15082b[i13]));
                i13++;
                if (i13 == i11) {
                    i13 = 0;
                }
            }
            this.f15083c = i13;
        }

        public final c b() {
            int i10 = this.f15081a;
            if (i10 == 0) {
                return b.f15074g;
            }
            long j10 = this.f15083c;
            this.f15083c = 1 + j10;
            return this.f15082b[(int) (j10 % ((long) i10))];
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends h {
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        int iIntValue = Integer.getInteger("rx3.computation-threads", 0).intValue();
        if (iIntValue > 0 && iIntValue <= iAvailableProcessors) {
            iAvailableProcessors = iIntValue;
        }
        f15073f = iAvailableProcessors;
        c cVar = new c(new i("RxComputationShutdown"));
        f15074g = cVar;
        cVar.dispose();
        i iVar = new i("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx3.computation-priority", 5).intValue())), true);
        f15072e = iVar;
        C0157b c0157b = new C0157b(0, iVar);
        f15071d = c0157b;
        for (c cVar2 : c0157b.f15082b) {
            cVar2.dispose();
        }
    }

    public b() {
        AtomicReference<C0157b> atomicReference;
        i iVar = f15072e;
        C0157b c0157b = f15071d;
        this.f15075c = new AtomicReference<>(c0157b);
        C0157b c0157b2 = new C0157b(f15073f, iVar);
        do {
            atomicReference = this.f15075c;
            if (atomicReference.compareAndSet(c0157b, c0157b2)) {
                return;
            }
        } while (atomicReference.get() == c0157b);
        c[] cVarArr = c0157b2.f15082b;
        for (c cVar : cVarArr) {
            cVar.dispose();
        }
    }

    @Override // Oh.m
    public final void a(int i10, Lh.c.b bVar) {
        com.apple.android.music.library3.librarypin.j.i(i10, "number > 0 required");
        this.f15075c.get().a(i10, bVar);
    }

    @Override // p522zh.l
    public final zh.l.b b() {
        return new a(this.f15075c.get().b());
    }

    @Override // p522zh.l
    public final Ah.b d(Runnable runnable, long j10, TimeUnit timeUnit) {
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        c cVarB = this.f15075c.get().b();
        cVarB.getClass();
        k kVar = new k(runnable, true);
        try {
            kVar.a(cVarB.f15127a.submit(kVar));
            return kVar;
        } catch (RejectedExecutionException e10) {
            Vh.a.a(e10);
            return Eh.c.INSTANCE;
        }
    }

    public final Ah.b e(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        c cVarB = this.f15075c.get().b();
        cVarB.getClass();
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = cVarB.f15127a;
        if (j11 > 0) {
            j jVar = new j(runnable, true);
            try {
                jVar.a(scheduledThreadPoolExecutor.scheduleAtFixedRate(jVar, j10, j11, timeUnit));
                return jVar;
            } catch (RejectedExecutionException e10) {
                Vh.a.a(e10);
                return Eh.c.INSTANCE;
            }
        }
        e eVar = new e(runnable, scheduledThreadPoolExecutor);
        try {
            Future<?> futureSubmit = j10 <= 0 ? scheduledThreadPoolExecutor.submit(eVar) : scheduledThreadPoolExecutor.schedule(eVar, j10, timeUnit);
            loop0: while (true) {
                AtomicReference<Future<?>> atomicReference = eVar.f15103c;
                Future<?> future = atomicReference.get();
                if (future != e.f15100f) {
                    while (!atomicReference.compareAndSet(future, futureSubmit)) {
                        if (atomicReference.get() != future) {
                        }
                    }
                    break loop0;
                }
                futureSubmit.cancel(eVar.f15105e != Thread.currentThread());
                break;
            }
            return eVar;
        } catch (RejectedExecutionException e11) {
            Vh.a.a(e11);
            return Eh.c.INSTANCE;
        }
    }
}
