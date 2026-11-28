package p292Nj;

import bi.C10073l;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p436Uj.C6871F;
import p436Uj.C6888o;
import p436Uj.C6898y;
import p436Uj.InterfaceC6872G;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Nj.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4100f0 extends AbstractC4102g0 implements InterfaceC4070P {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f13795f = AtomicReferenceFieldUpdater.newUpdater(AbstractC4100f0.class, Object.class, "_queue$volatile");

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f13796g = AtomicReferenceFieldUpdater.newUpdater(AbstractC4100f0.class, Object.class, "_delayed$volatile");

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f13797h = AtomicIntegerFieldUpdater.newUpdater(AbstractC4100f0.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    /* JADX INFO: renamed from: Nj.f0$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends c {

        /* JADX INFO: renamed from: c */
        public final C4111l f13798c;

        public a(long j10, C4111l c4111l) {
            super(j10);
            this.f13798c = c4111l;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f13798c.m6236C(AbstractC4100f0.this, Unit.f64582a);
        }

        @Override // p292Nj.AbstractC4100f0.c
        public final String toString() {
            return super.toString() + this.f13798c;
        }
    }

    /* JADX INFO: renamed from: Nj.f0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends c {

        /* JADX INFO: renamed from: c */
        public final Runnable f13800c;

        public b(Runnable runnable, long j10) {
            super(j10);
            this.f13800c = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f13800c.run();
        }

        @Override // p292Nj.AbstractC4100f0.c
        public final String toString() {
            return super.toString() + this.f13800c;
        }
    }

    /* JADX INFO: renamed from: Nj.f0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c implements Runnable, Comparable<c>, InterfaceC4090a0, InterfaceC6872G {
        private volatile Object _heap;

        /* JADX INFO: renamed from: a */
        public long f13801a;

        /* JADX INFO: renamed from: b */
        public int f13802b = -1;

        public c(long j10) {
            this.f13801a = j10;
        }

        @Override // java.lang.Comparable
        public final int compareTo(c cVar) {
            long j10 = this.f13801a - cVar.f13801a;
            if (j10 > 0) {
                return 1;
            }
            return j10 < 0 ? -1 : 0;
        }

        @Override // p292Nj.InterfaceC4090a0
        public final void dispose() {
            synchronized (this) {
                try {
                    Object obj = this._heap;
                    C6898y c6898y = C4104h0.f13805a;
                    if (obj == c6898y) {
                        return;
                    }
                    d dVar = obj instanceof d ? (d) obj : null;
                    if (dVar != null) {
                        synchronized (dVar) {
                            Object obj2 = this._heap;
                            if ((obj2 instanceof C6871F ? (C6871F) obj2 : null) != null) {
                                dVar.m9241b(this.f13802b);
                            }
                        }
                    }
                    this._heap = c6898y;
                    Unit unit = Unit.f64582a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p436Uj.InterfaceC6872G
        /* JADX INFO: renamed from: e */
        public final void mo6217e(d dVar) {
            if (this._heap == C4104h0.f13805a) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            this._heap = dVar;
        }

        /* JADX INFO: renamed from: g */
        public final int m6218g(long j10, d dVar, AbstractC4100f0 abstractC4100f0) {
            synchronized (this) {
                if (this._heap == C4104h0.f13805a) {
                    return 2;
                }
                synchronized (dVar) {
                    try {
                        Object[] objArr = dVar.f23206a;
                        c cVar = (c) (objArr != null ? objArr[0] : null);
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = AbstractC4100f0.f13795f;
                        abstractC4100f0.getClass();
                        if (AbstractC4100f0.f13797h.get(abstractC4100f0) == 1) {
                            return 1;
                        }
                        if (cVar == null) {
                            dVar.f13803c = j10;
                        } else {
                            long j11 = cVar.f13801a;
                            if (j11 - j10 < 0) {
                                j10 = j11;
                            }
                            if (j10 - dVar.f13803c > 0) {
                                dVar.f13803c = j10;
                            }
                        }
                        long j12 = this.f13801a;
                        long j13 = dVar.f13803c;
                        if (j12 - j13 < 0) {
                            this.f13801a = j13;
                        }
                        dVar.m9240a(this);
                        return 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        @Override // p436Uj.InterfaceC6872G
        public final void setIndex(int i10) {
            this.f13802b = i10;
        }

        public String toString() {
            return "Delayed[nanos=" + this.f13801a + ']';
        }
    }

    /* JADX INFO: renamed from: Nj.f0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends C6871F<c> {

        /* JADX INFO: renamed from: c */
        public long f13803c;
    }

    @Override // p292Nj.AbstractC4098e0
    /* JADX INFO: renamed from: L0 */
    public final long mo6210L0() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C6898y c6898y;
        Runnable runnable;
        Object obj;
        if (!m6211M0()) {
            m6213Q0();
            loop0: while (true) {
                atomicReferenceFieldUpdater = f13795f;
                Object obj2 = atomicReferenceFieldUpdater.get(this);
                c6898y = C4104h0.f13806b;
                if (obj2 != null) {
                    if (obj2 instanceof C6888o) {
                        C6888o c6888o = (C6888o) obj2;
                        Object objM9267d = c6888o.m9267d();
                        if (objM9267d != C6888o.f23241g) {
                            runnable = (Runnable) objM9267d;
                            break;
                        }
                        C6888o c6888oM9266c = c6888o.m9266c();
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, c6888oM9266c) && atomicReferenceFieldUpdater.get(this) == obj2) {
                        }
                    } else if (obj2 != c6898y) {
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
            C10073l<AbstractC4083W<?>> c10073l = this.f13793d;
            if (((c10073l == null || c10073l.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object obj3 = atomicReferenceFieldUpdater.get(this);
                if (obj3 != null) {
                    if (obj3 instanceof C6888o) {
                        long j10 = C6888o.f23240f.get((C6888o) obj3);
                        if (((int) (1073741823 & j10)) != ((int) ((j10 & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (obj3 == c6898y) {
                        return Long.MAX_VALUE;
                    }
                }
                d dVar = (d) f13796g.get(this);
                if (dVar != null) {
                    synchronized (dVar) {
                        Object[] objArr = dVar.f23206a;
                        obj = objArr != null ? objArr[0] : null;
                    }
                    c cVar = (c) obj;
                    if (cVar != null) {
                        long jNanoTime = cVar.f13801a - System.nanoTime();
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

    /* JADX INFO: renamed from: P0 */
    public void mo6165P0(Runnable runnable) {
        m6213Q0();
        if (!m6214R0(runnable)) {
            RunnableC4062L.f13745j.mo6165P0(runnable);
            return;
        }
        Thread threadMo6163N0 = mo6163N0();
        if (Thread.currentThread() != threadMo6163N0) {
            LockSupport.unpark(threadMo6163N0);
        }
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m6213Q0() {
        c cVarM9241b;
        d dVar = (d) f13796g.get(this);
        if (dVar == null || C6871F.f23205b.get(dVar) == 0) {
            return;
        }
        long jNanoTime = System.nanoTime();
        do {
            synchronized (dVar) {
                try {
                    Object[] objArr = dVar.f23206a;
                    cVarM9241b = null;
                    Object obj = objArr != null ? objArr[0] : null;
                    if (obj != null) {
                        c cVar = (c) obj;
                        cVarM9241b = ((jNanoTime - cVar.f13801a) > 0L ? 1 : ((jNanoTime - cVar.f13801a) == 0L ? 0 : -1)) >= 0 ? m6214R0(cVar) : false ? dVar.m9241b(0) : null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } while (cVarM9241b != null);
    }

    /* JADX INFO: renamed from: R0 */
    public final boolean m6214R0(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13795f;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (f13797h.get(this) == 1) {
                break;
            }
            if (obj == null) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                    }
                }
                return true;
            }
            if (!(obj instanceof C6888o)) {
                if (obj == C4104h0.f13806b) {
                    break;
                }
                C6888o c6888o = new C6888o(8, true);
                c6888o.m9264a((Runnable) obj);
                c6888o.m9264a(runnable);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c6888o)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return true;
            }
            C6888o c6888o2 = (C6888o) obj;
            int iM9264a = c6888o2.m9264a(runnable);
            if (iM9264a == 0) {
                return true;
            }
            if (iM9264a == 1) {
                C6888o c6888oM9266c = c6888o2.m9266c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c6888oM9266c) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            } else if (iM9264a == 2) {
                break;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: S0 */
    public final boolean m6215S0() {
        d dVar;
        C10073l<AbstractC4083W<?>> c10073l = this.f13793d;
        if (!(c10073l != null ? c10073l.isEmpty() : true) || ((dVar = (d) f13796g.get(this)) != null && C6871F.f23205b.get(dVar) != 0)) {
            return false;
        }
        Object obj = f13795f.get(this);
        if (obj != null) {
            if (obj instanceof C6888o) {
                long j10 = C6888o.f23240f.get((C6888o) obj);
                return ((int) (1073741823 & j10)) == ((int) ((j10 & 1152921503533105152L) >> 30));
            }
            if (obj != C4104h0.f13806b) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: T0 */
    public final void m6216T0(long j10, c cVar) {
        int iM6218g;
        Thread threadMo6163N0;
        boolean z10 = f13797h.get(this) == 1;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13796g;
        InterfaceC6872G interfaceC6872G = null;
        if (z10) {
            iM6218g = 1;
        } else {
            d dVar = (d) atomicReferenceFieldUpdater.get(this);
            if (dVar == null) {
                d dVar2 = new d();
                dVar2.f13803c = j10;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, dVar2) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = atomicReferenceFieldUpdater.get(this);
                C19981l.m26522d(obj);
                dVar = (d) obj;
            }
            iM6218g = cVar.m6218g(j10, dVar, this);
        }
        if (iM6218g != 0) {
            if (iM6218g == 1) {
                mo6164O0(j10, cVar);
                return;
            } else {
                if (iM6218g != 2) {
                    throw new IllegalStateException("unexpected result");
                }
                return;
            }
        }
        d dVar3 = (d) atomicReferenceFieldUpdater.get(this);
        if (dVar3 != null) {
            synchronized (dVar3) {
                InterfaceC6872G[] interfaceC6872GArr = dVar3.f23206a;
                interfaceC6872G = interfaceC6872GArr != null ? interfaceC6872GArr[0] : null;
            }
            interfaceC6872G = (c) interfaceC6872G;
        }
        if (interfaceC6872G != cVar || Thread.currentThread() == (threadMo6163N0 = mo6163N0())) {
            return;
        }
        LockSupport.unpark(threadMo6163N0);
    }

    @Override // p292Nj.AbstractC4044C
    /* JADX INFO: renamed from: c0 */
    public final void mo6124c0(InterfaceC18310e interfaceC18310e, Runnable runnable) {
        mo6165P0(runnable);
    }

    /* JADX INFO: renamed from: h */
    public InterfaceC4090a0 mo6167h(long j10, Runnable runnable, InterfaceC18310e interfaceC18310e) {
        return C4064M.f13747a.mo6167h(j10, runnable, interfaceC18310e);
    }

    @Override // p292Nj.InterfaceC4070P
    /* JADX INFO: renamed from: n */
    public final void mo6173n(long j10, C4111l c4111l) {
        long j11 = 0;
        if (j10 > 0) {
            j11 = j10 >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j10;
        }
        if (j11 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            a aVar = new a(j11 + jNanoTime, c4111l);
            m6216T0(jNanoTime, aVar);
            c4111l.m6248v(new C4092b0(aVar));
        }
    }

    @Override // p292Nj.AbstractC4098e0
    public void shutdown() {
        c cVarM9241b;
        C4067N0.f13748a.set(null);
        f13797h.set(this, 1);
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13795f;
            Object obj = atomicReferenceFieldUpdater.get(this);
            C6898y c6898y = C4104h0.f13806b;
            if (obj == null) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, c6898y)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == null);
            } else if (obj instanceof C6888o) {
                ((C6888o) obj).m9265b();
                break;
            } else {
                if (obj == c6898y) {
                    break;
                }
                C6888o c6888o = new C6888o(8, true);
                c6888o.m9264a((Runnable) obj);
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, c6888o)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj);
            }
        }
        while (mo6210L0() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            d dVar = (d) f13796g.get(this);
            if (dVar == null) {
                return;
            }
            synchronized (dVar) {
                cVarM9241b = C6871F.f23205b.get(dVar) > 0 ? dVar.m9241b(0) : null;
            }
            c cVar = cVarM9241b;
            if (cVar == null) {
                return;
            } else {
                mo6164O0(jNanoTime, cVar);
            }
        }
    }
}
