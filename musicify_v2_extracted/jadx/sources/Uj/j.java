package Uj;

import J3.C1366x;
import Nj.C1709l;
import Nj.InterfaceC1688a0;
import Nj.M;
import Nj.P;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends Nj.C implements P {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f22933h = AtomicIntegerFieldUpdater.newUpdater(j.class, "runningWorkers$volatile");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ P f22934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Nj.C f22935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f22936d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f22937e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n<Runnable> f22938f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f22939g;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Runnable f22940a;

        public a(Runnable runnable) {
            this.f22940a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i10 = 0;
            while (true) {
                try {
                    this.f22940a.run();
                } catch (Throwable th2) {
                    Nj.E.a(p108ei.f.f57341a, th2);
                }
                try {
                    Runnable runnableZ0 = j.this.z0();
                    if (runnableZ0 == null) {
                        return;
                    }
                    this.f22940a = runnableZ0;
                    i10++;
                    if (i10 >= 16) {
                        j jVar = j.this;
                        if (C2509h.c(jVar.f22935c, jVar)) {
                            j jVar2 = j.this;
                            C2509h.b(jVar2.f22935c, jVar2, this);
                            return;
                        }
                    }
                } catch (Throwable th3) {
                    j jVar3 = j.this;
                    synchronized (jVar3.f22939g) {
                        j.f22933h.decrementAndGet(jVar3);
                        throw th3;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public j(Nj.C c10, int i10, String str) {
        P p8 = c10 instanceof P ? (P) c10 : null;
        this.f22934b = p8 == null ? M.f13573a : p8;
        this.f22935c = c10;
        this.f22936d = i10;
        this.f22937e = str;
        this.f22938f = new n<>();
        this.f22939g = new Object();
    }

    public final boolean A0() {
        synchronized (this.f22939g) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f22933h;
            if (atomicIntegerFieldUpdater.get(this) >= this.f22936d) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // Nj.C
    public final void c0(p108ei.e eVar, Runnable runnable) {
        Runnable runnableZ0;
        this.f22938f.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f22933h;
        if (atomicIntegerFieldUpdater.get(this) >= this.f22936d || !A0() || (runnableZ0 = z0()) == null) {
            return;
        }
        try {
            C2509h.b(this.f22935c, this, new a(runnableZ0));
        } catch (Throwable th2) {
            atomicIntegerFieldUpdater.decrementAndGet(this);
            throw th2;
        }
    }

    @Override // Nj.P
    public final InterfaceC1688a0 h(long j10, Runnable runnable, p108ei.e eVar) {
        return this.f22934b.h(j10, runnable, eVar);
    }

    @Override // Nj.C
    public final void l0(p108ei.e eVar, Runnable runnable) {
        Runnable runnableZ0;
        this.f22938f.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f22933h;
        if (atomicIntegerFieldUpdater.get(this) >= this.f22936d || !A0() || (runnableZ0 = z0()) == null) {
            return;
        }
        try {
            this.f22935c.l0(this, new a(runnableZ0));
        } catch (Throwable th2) {
            atomicIntegerFieldUpdater.decrementAndGet(this);
            throw th2;
        }
    }

    @Override // Nj.P
    public final void n(long j10, C1709l c1709l) {
        this.f22934b.n(j10, c1709l);
    }

    @Override // Nj.C
    public final String toString() {
        String str = this.f22937e;
        if (str != null) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f22935c);
        sb2.append(".limitedParallelism(");
        return C1366x.d(sb2, this.f22936d, ')');
    }

    @Override // Nj.C
    public final Nj.C v0(int i10, String str) {
        G.b.f(i10);
        return i10 >= this.f22936d ? this : super.v0(i10, null);
    }

    public final Runnable z0() {
        while (true) {
            Runnable runnableD = this.f22938f.d();
            if (runnableD != null) {
                return runnableD;
            }
            synchronized (this.f22939g) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f22933h;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f22938f.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }
}
