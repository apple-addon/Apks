package Zj;

import Nj.C1709l;
import Nj.InterfaceC1705j;
import Nj.W0;
import Uj.C2503b;
import Uj.v;
import Uj.w;
import Uj.y;
import com.apple.android.music.library3.W;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import p308oi.p;
import p308oi.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f28612c = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "head$volatile");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f28613d = AtomicLongFieldUpdater.newUpdater(g.class, "deqIdx$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f28614e = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "tail$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f28615f = AtomicLongFieldUpdater.newUpdater(g.class, "enqIdx$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f28616g = AtomicIntegerFieldUpdater.newUpdater(g.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f28618b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C5267k implements p<Long, k, k> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f28619a = new a(2, j.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);

        @Override // p308oi.p
        public final k invoke(Long l, k kVar) {
            int i10 = j.f28621a;
            return new k(l.longValue(), kVar, 0);
        }
    }

    /* JADX WARN: Type inference failed for: r6v4, types: [Zj.f] */
    public g(int i10, int i11) {
        this.f28617a = i10;
        if (i10 <= 0) {
            throw new IllegalArgumentException(F9.c.a(i10, "Semaphore should have at least 1 permit, but had ").toString());
        }
        if (i11 < 0 || i11 > i10) {
            throw new IllegalArgumentException(F9.c.a(i10, "The number of acquired permits should be in 0..").toString());
        }
        k kVar = new k(0L, null, 2);
        this.head$volatile = kVar;
        this.tail$volatile = kVar;
        this._availablePermits$volatile = i10 - i11;
        this.f28618b = new q() { // from class: Zj.f
            @Override // p308oi.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                this.f28611a.release();
                return Unit.f62964a;
            }
        };
    }

    public final Object c(p150gi.c cVar) throws Throwable {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int andDecrement;
        int i10;
        do {
            atomicIntegerFieldUpdater = f28616g;
            andDecrement = atomicIntegerFieldUpdater.getAndDecrement(this);
            i10 = this.f28617a;
        } while (andDecrement > i10);
        if (andDecrement > 0) {
            return Unit.f62964a;
        }
        C1709l c1709lG = Bi.e.g(W.c(cVar));
        try {
            if (!d(c1709lG)) {
                while (true) {
                    int andDecrement2 = atomicIntegerFieldUpdater.getAndDecrement(this);
                    if (andDecrement2 <= i10) {
                        if (andDecrement2 > 0) {
                            c1709lG.E(Unit.f62964a, this.f28618b);
                            break;
                        }
                        if (d(c1709lG)) {
                            break;
                        }
                    }
                }
            }
            Object objR = c1709lG.r();
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            if (objR != aVar) {
                objR = Unit.f62964a;
            }
            return objR == aVar ? objR : Unit.f62964a;
        } catch (Throwable th2) {
            c1709lG.A();
            throw th2;
        }
    }

    public final boolean d(W0 w10) {
        Object objA;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f28614e;
        k kVar = (k) atomicReferenceFieldUpdater.get(this);
        long andIncrement = f28615f.getAndIncrement(this);
        a aVar = a.f28619a;
        long j10 = andIncrement / ((long) j.f28626f);
        loop0: while (true) {
            objA = C2503b.a(kVar, j10, aVar);
            if (!w.c(objA)) {
                v vVarA = w.a(objA);
                while (true) {
                    v vVar = (v) atomicReferenceFieldUpdater.get(this);
                    if (vVar.f22962c >= vVarA.f22962c) {
                        break loop0;
                    }
                    if (!vVarA.j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, vVar, vVarA)) {
                            if (!vVar.f()) {
                                break loop0;
                            }
                            vVar.e();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == vVar);
                    if (vVarA.f()) {
                        vVarA.e();
                    }
                }
            } else {
                break;
            }
        }
        k kVar2 = (k) w.a(objA);
        int i10 = (int) (andIncrement % ((long) j.f28626f));
        AtomicReferenceArray atomicReferenceArray = kVar2.f28627e;
        while (!atomicReferenceArray.compareAndSet(i10, null, w10)) {
            if (atomicReferenceArray.get(i10) != null) {
                y yVar = j.f28622b;
                y yVar2 = j.f28623c;
                while (!atomicReferenceArray.compareAndSet(i10, yVar, yVar2)) {
                    if (atomicReferenceArray.get(i10) != yVar) {
                        return false;
                    }
                }
                if (w10 instanceof InterfaceC1705j) {
                    ((InterfaceC1705j) w10).E(Unit.f62964a, this.f28618b);
                    return true;
                }
                if (w10 instanceof Yj.f) {
                    ((Yj.f) w10).b(Unit.f62964a);
                    return true;
                }
                throw new IllegalStateException(("unexpected: " + w10).toString());
            }
        }
        w10.c(kVar2, i10);
        return true;
    }

    public final void release() {
        int i10;
        Object objA;
        boolean zD;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f28616g;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            int i11 = this.f28617a;
            if (andIncrement >= i11) {
                do {
                    i10 = atomicIntegerFieldUpdater.get(this);
                    if (i10 <= i11) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, i11));
                throw new IllegalStateException(("The number of released permits cannot be greater than " + i11).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f28612c;
            k kVar = (k) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = f28613d.getAndIncrement(this);
            long j10 = andIncrement2 / ((long) j.f28626f);
            h hVar = h.f28620a;
            while (true) {
                objA = C2503b.a(kVar, j10, hVar);
                if (!w.c(objA)) {
                    v vVarA = w.a(objA);
                    while (true) {
                        v vVar = (v) atomicReferenceFieldUpdater.get(this);
                        if (vVar.f22962c >= vVarA.f22962c) {
                            break;
                        }
                        if (!vVarA.j()) {
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(this, vVar, vVarA)) {
                                if (!vVar.f()) {
                                    break;
                                }
                                vVar.e();
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(this) == vVar);
                        if (vVarA.f()) {
                            vVarA.e();
                        }
                    }
                } else {
                    break;
                }
            }
            k kVar2 = (k) w.a(objA);
            kVar2.b();
            zD = false;
            if (kVar2.f22962c <= j10) {
                int i12 = (int) (andIncrement2 % ((long) j.f28626f));
                y yVar = j.f28622b;
                AtomicReferenceArray atomicReferenceArray = kVar2.f28627e;
                Object andSet = atomicReferenceArray.getAndSet(i12, yVar);
                if (andSet == null) {
                    int i13 = j.f28621a;
                    int i14 = 0;
                    while (true) {
                        if (i14 >= i13) {
                            y yVar2 = j.f28622b;
                            y yVar3 = j.f28624d;
                            do {
                                if (atomicReferenceArray.compareAndSet(i12, yVar2, yVar3)) {
                                    zD = true;
                                    break;
                                }
                            } while (atomicReferenceArray.get(i12) == yVar2);
                            zD = !zD;
                            break;
                        }
                        if (atomicReferenceArray.get(i12) == j.f28623c) {
                            zD = true;
                            break;
                        }
                        i14++;
                    }
                } else if (andSet != j.f28625e) {
                    if (andSet instanceof InterfaceC1705j) {
                        InterfaceC1705j interfaceC1705j = (InterfaceC1705j) andSet;
                        y yVarF = interfaceC1705j.f(Unit.f62964a, this.f28618b);
                        if (yVarF != null) {
                            interfaceC1705j.N(yVarF);
                            zD = true;
                            break;
                            break;
                        }
                    } else {
                        if (!(andSet instanceof Yj.f)) {
                            throw new IllegalStateException(("unexpected: " + andSet).toString());
                        }
                        zD = ((Yj.f) andSet).d(this, Unit.f62964a);
                    }
                }
            }
        } while (!zD);
    }
}
