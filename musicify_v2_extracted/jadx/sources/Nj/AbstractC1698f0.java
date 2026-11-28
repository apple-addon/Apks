package Nj;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.Unit;
import p042bi.C3148l;

/* JADX INFO: renamed from: Nj.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1698f0 extends AbstractC1700g0 implements P {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f13621f = AtomicReferenceFieldUpdater.newUpdater(AbstractC1698f0.class, Object.class, "_queue$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f13622g = AtomicReferenceFieldUpdater.newUpdater(AbstractC1698f0.class, Object.class, "_delayed$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f13623h = AtomicIntegerFieldUpdater.newUpdater(AbstractC1698f0.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    /* JADX INFO: renamed from: Nj.f0$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C1709l f13624c;

        public a(long j10, C1709l c1709l) {
            super(j10);
            this.f13624c = c1709l;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f13624c.C(AbstractC1698f0.this, Unit.f62964a);
        }

        @Override // Nj.AbstractC1698f0.c
        public final String toString() {
            return super.toString() + this.f13624c;
        }
    }

    /* JADX INFO: renamed from: Nj.f0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Runnable f13626c;

        public b(Runnable runnable, long j10) {
            super(j10);
            this.f13626c = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f13626c.run();
        }

        @Override // Nj.AbstractC1698f0.c
        public final String toString() {
            return super.toString() + this.f13626c;
        }
    }

    /* JADX INFO: renamed from: Nj.f0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c implements Runnable, Comparable<c>, InterfaceC1688a0, Uj.G {
        private volatile Object _heap;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f13627a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f13628b = -1;

        public c(long j10) {
            this.f13627a = j10;
        }

        @Override // java.lang.Comparable
        public final int compareTo(c cVar) {
            long j10 = this.f13627a - cVar.f13627a;
            if (j10 > 0) {
                return 1;
            }
            return j10 < 0 ? -1 : 0;
        }

        @Override // Nj.InterfaceC1688a0
        public final void dispose() {
            synchronized (this) {
                try {
                    Object obj = this._heap;
                    Uj.y yVar = C1702h0.f13631a;
                    if (obj == yVar) {
                        return;
                    }
                    d dVar = obj instanceof d ? (d) obj : null;
                    if (dVar != null) {
                        synchronized (dVar) {
                            Object obj2 = this._heap;
                            if ((obj2 instanceof Uj.F ? (Uj.F) obj2 : null) != null) {
                                dVar.b(this.f13628b);
                            }
                        }
                    }
                    this._heap = yVar;
                    Unit unit = Unit.f62964a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // Uj.G
        public final void e(d dVar) {
            if (this._heap == C1702h0.f13631a) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            this._heap = dVar;
        }

        public final int g(long j10, d dVar, AbstractC1698f0 abstractC1698f0) {
            synchronized (this) {
                if (this._heap == C1702h0.f13631a) {
                    return 2;
                }
                synchronized (dVar) {
                    try {
                        Object[] objArr = dVar.f22914a;
                        c cVar = (c) (objArr != null ? objArr[0] : null);
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = AbstractC1698f0.f13621f;
                        abstractC1698f0.getClass();
                        if (AbstractC1698f0.f13623h.get(abstractC1698f0) == 1) {
                            return 1;
                        }
                        if (cVar == null) {
                            dVar.f13629c = j10;
                        } else {
                            long j11 = cVar.f13627a;
                            if (j11 - j10 < 0) {
                                j10 = j11;
                            }
                            if (j10 - dVar.f13629c > 0) {
                                dVar.f13629c = j10;
                            }
                        }
                        long j12 = this.f13627a;
                        long j13 = dVar.f13629c;
                        if (j12 - j13 < 0) {
                            this.f13627a = j13;
                        }
                        dVar.a(this);
                        return 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        @Override // Uj.G
        public final void setIndex(int i10) {
            this.f13628b = i10;
        }

        public String toString() {
            return "Delayed[nanos=" + this.f13627a + ']';
        }
    }

    /* JADX INFO: renamed from: Nj.f0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends Uj.F<c> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f13629c;
    }

    @Override // Nj.AbstractC1696e0
    public final long L0() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Uj.y yVar;
        Runnable runnable;
        Object obj;
        if (!M0()) {
            Q0();
            loop0: while (true) {
                atomicReferenceFieldUpdater = f13621f;
                Object obj2 = atomicReferenceFieldUpdater.get(this);
                yVar = C1702h0.f13632b;
                if (obj2 != null) {
                    if (obj2 instanceof Uj.o) {
                        Uj.o oVar = (Uj.o) obj2;
                        Object objD = oVar.d();
                        if (objD != Uj.o.f22949g) {
                            runnable = (Runnable) objD;
                            break;
                        }
                        Uj.o oVarC = oVar.c();
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, oVarC) && atomicReferenceFieldUpdater.get(this) == obj2) {
                        }
                    } else if (obj2 != yVar) {
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, null)) {
                                runnable = (Runnable) obj2;
                                break loop0;
                            }
                        } while (atomicReferenceFieldUpdater.get(this) == obj2);
                    }
                }
                runnable = null;
                break;
            }
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            C3148l<W<?>> c3148l = this.f13619d;
            if (((c3148l == null || c3148l.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object obj3 = atomicReferenceFieldUpdater.get(this);
                if (obj3 != null) {
                    if (obj3 instanceof Uj.o) {
                        long j10 = Uj.o.f22948f.get((Uj.o) obj3);
                        if (((int) (1073741823 & j10)) != ((int) ((j10 & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (obj3 == yVar) {
                        return Long.MAX_VALUE;
                    }
                }
                d dVar = (d) f13622g.get(this);
                if (dVar != null) {
                    synchronized (dVar) {
                        Object[] objArr = dVar.f22914a;
                        obj = objArr != null ? objArr[0] : null;
                    }
                    c cVar = (c) obj;
                    if (cVar != null) {
                        long jNanoTime = cVar.f13627a - System.nanoTime();
                        if (jNanoTime >= 0) {
                            return jNanoTime;
                        }
                    }
                }
                return Long.MAX_VALUE;
            }
        }
        return 0L;
    }

    public void P0(Runnable runnable) {
        Q0();
        if (!R0(runnable)) {
            L.f13571j.P0(runnable);
            return;
        }
        Thread threadN0 = N0();
        if (Thread.currentThread() != threadN0) {
            LockSupport.unpark(threadN0);
        }
    }

    public final void Q0() {
        c cVarB;
        d dVar = (d) f13622g.get(this);
        if (dVar == null || Uj.F.f22913b.get(dVar) == 0) {
            return;
        }
        long jNanoTime = System.nanoTime();
        do {
            synchronized (dVar) {
                try {
                    Object[] objArr = dVar.f22914a;
                    cVarB = null;
                    Object obj = objArr != null ? objArr[0] : null;
                    if (obj != null) {
                        c cVar = (c) obj;
                        cVarB = ((jNanoTime - cVar.f13627a) > 0L ? 1 : ((jNanoTime - cVar.f13627a) == 0L ? 0 : -1)) >= 0 ? R0(cVar) : false ? dVar.b(0) : null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } while (cVarB != null);
    }

    public final boolean R0(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13621f;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (f13623h.get(this) == 1) {
                break;
            }
            if (obj == null) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                    }
                }
                return true;
            }
            if (!(obj instanceof Uj.o)) {
                if (obj == C1702h0.f13632b) {
                    break;
                }
                Uj.o oVar = new Uj.o(8, true);
                oVar.a((Runnable) obj);
                oVar.a(runnable);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, oVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return true;
            }
            Uj.o oVar2 = (Uj.o) obj;
            int iA = oVar2.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                Uj.o oVarC = oVar2.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, oVarC) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            } else if (iA == 2) {
                break;
            }
        }
        return false;
    }

    public final boolean S0() {
        d dVar;
        C3148l<W<?>> c3148l = this.f13619d;
        if (!(c3148l != null ? c3148l.isEmpty() : true) || ((dVar = (d) f13622g.get(this)) != null && Uj.F.f22913b.get(dVar) != 0)) {
            return false;
        }
        Object obj = f13621f.get(this);
        if (obj != null) {
            if (obj instanceof Uj.o) {
                long j10 = Uj.o.f22948f.get((Uj.o) obj);
                return ((int) (1073741823 & j10)) == ((int) ((j10 & 1152921503533105152L) >> 30));
            }
            if (obj != C1702h0.f13632b) {
                return false;
            }
        }
        return true;
    }

    public final void T0(long j10, c cVar) {
        int iG;
        Thread threadN0;
        boolean z10 = f13623h.get(this) == 1;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13622g;
        Uj.G g10 = null;
        if (z10) {
            iG = 1;
        } else {
            d dVar = (d) atomicReferenceFieldUpdater.get(this);
            if (dVar == null) {
                d dVar2 = new d();
                dVar2.f13629c = j10;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, dVar2) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = atomicReferenceFieldUpdater.get(this);
                kotlin.jvm.internal.l.d(obj);
                dVar = (d) obj;
            }
            iG = cVar.g(j10, dVar, this);
        }
        if (iG != 0) {
            if (iG == 1) {
                O0(j10, cVar);
                return;
            } else {
                if (iG != 2) {
                    throw new IllegalStateException("unexpected result");
                }
                return;
            }
        }
        d dVar3 = (d) atomicReferenceFieldUpdater.get(this);
        if (dVar3 != null) {
            synchronized (dVar3) {
                Uj.G[] gArr = dVar3.f22914a;
                g10 = gArr != null ? gArr[0] : null;
            }
            g10 = (c) g10;
        }
        if (g10 != cVar || Thread.currentThread() == (threadN0 = N0())) {
            return;
        }
        LockSupport.unpark(threadN0);
    }

    @Override // Nj.C
    public final void c0(p108ei.e eVar, Runnable runnable) {
        P0(runnable);
    }

    public InterfaceC1688a0 h(long j10, Runnable runnable, p108ei.e eVar) {
        return M.f13573a.h(j10, runnable, eVar);
    }

    @Override // Nj.P
    public final void n(long j10, C1709l c1709l) {
        long j11 = 0;
        if (j10 > 0) {
            j11 = j10 >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j10;
        }
        if (j11 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            a aVar = new a(j11 + jNanoTime, c1709l);
            T0(jNanoTime, aVar);
            c1709l.v(new C1690b0(aVar));
        }
    }

    @Override // Nj.AbstractC1696e0
    public void shutdown() {
        c cVarB;
        N0.f13574a.set(null);
        f13623h.set(this, 1);
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13621f;
            Object obj = atomicReferenceFieldUpdater.get(this);
            Uj.y yVar = C1702h0.f13632b;
            if (obj == null) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, yVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == null);
            } else if (obj instanceof Uj.o) {
                ((Uj.o) obj).b();
                break;
            } else {
                if (obj == yVar) {
                    break;
                }
                Uj.o oVar = new Uj.o(8, true);
                oVar.a((Runnable) obj);
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, oVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj);
            }
        }
        while (L0() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            d dVar = (d) f13622g.get(this);
            if (dVar == null) {
                return;
            }
            synchronized (dVar) {
                cVarB = Uj.F.f22913b.get(dVar) > 0 ? dVar.b(0) : null;
            }
            c cVar = cVarB;
            if (cVar == null) {
                return;
            } else {
                O0(jNanoTime, cVar);
            }
        }
    }
}
