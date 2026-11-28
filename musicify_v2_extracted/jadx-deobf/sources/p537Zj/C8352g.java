package p537Zj;

import com.apple.android.music.library3.C12957W;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import p040Bi.C0414e;
import p118F9.C1357c;
import p292Nj.C4111l;
import p292Nj.InterfaceC4084W0;
import p292Nj.InterfaceC4107j;
import p436Uj.AbstractC6895v;
import p436Uj.C6875b;
import p436Uj.C6896w;
import p436Uj.C6898y;
import p516Yj.InterfaceC8024f;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: Zj.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C8352g {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f29020c = AtomicReferenceFieldUpdater.newUpdater(C8352g.class, Object.class, "head$volatile");

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicLongFieldUpdater f29021d = AtomicLongFieldUpdater.newUpdater(C8352g.class, "deqIdx$volatile");

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f29022e = AtomicReferenceFieldUpdater.newUpdater(C8352g.class, Object.class, "tail$volatile");

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicLongFieldUpdater f29023f = AtomicLongFieldUpdater.newUpdater(C8352g.class, "enqIdx$volatile");

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f29024g = AtomicIntegerFieldUpdater.newUpdater(C8352g.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* JADX INFO: renamed from: a */
    public final int f29025a;

    /* JADX INFO: renamed from: b */
    public final C8351f f29026b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    /* JADX INFO: renamed from: Zj.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C19980k implements InterfaceC21237p<Long, C8356k, C8356k> {

        /* JADX INFO: renamed from: a */
        public static final a f29027a = new a(2, C8355j.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);

        @Override // p803oi.InterfaceC21237p
        public final C8356k invoke(Long l, C8356k c8356k) {
            int i10 = C8355j.f29029a;
            return new C8356k(l.longValue(), c8356k, 0);
        }
    }

    /* JADX WARN: Type inference failed for: r6v4, types: [Zj.f] */
    public C8352g(int i10, int i11) {
        this.f29025a = i10;
        if (i10 <= 0) {
            throw new IllegalArgumentException(C1357c.m2282a(i10, "Semaphore should have at least 1 permit, but had ").toString());
        }
        if (i11 < 0 || i11 > i10) {
            throw new IllegalArgumentException(C1357c.m2282a(i10, "The number of acquired permits should be in 0..").toString());
        }
        C8356k c8356k = new C8356k(0L, null, 2);
        this.head$volatile = c8356k;
        this.tail$volatile = c8356k;
        this._availablePermits$volatile = i10 - i11;
        this.f29026b = new InterfaceC21238q() { // from class: Zj.f
            @Override // p803oi.InterfaceC21238q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                this.f29019a.release();
                return Unit.f64582a;
            }
        };
    }

    /* JADX INFO: renamed from: c */
    public final Object m10878c(AbstractC18775c abstractC18775c) throws Throwable {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int andDecrement;
        int i10;
        do {
            atomicIntegerFieldUpdater = f29024g;
            andDecrement = atomicIntegerFieldUpdater.getAndDecrement(this);
            i10 = this.f29025a;
        } while (andDecrement > i10);
        if (andDecrement > 0) {
            return Unit.f64582a;
        }
        C4111l c4111lM738g = C0414e.m738g(C12957W.m16698c(abstractC18775c));
        try {
            if (!m10879d(c4111lM738g)) {
                while (true) {
                    int andDecrement2 = atomicIntegerFieldUpdater.getAndDecrement(this);
                    if (andDecrement2 <= i10) {
                        if (andDecrement2 > 0) {
                            c4111lM738g.mo6226E(Unit.f64582a, this.f29026b);
                            break;
                        }
                        if (m10879d(c4111lM738g)) {
                            break;
                        }
                    }
                }
            }
            Object objM6244r = c4111lM738g.m6244r();
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            if (objM6244r != enumC18475a) {
                objM6244r = Unit.f64582a;
            }
            return objM6244r == enumC18475a ? objM6244r : Unit.f64582a;
        } catch (Throwable th2) {
            c4111lM738g.m6234A();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m10879d(InterfaceC4084W0 interfaceC4084W0) {
        Object objM9244a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f29022e;
        C8356k c8356k = (C8356k) atomicReferenceFieldUpdater.get(this);
        long andIncrement = f29023f.getAndIncrement(this);
        a aVar = a.f29027a;
        long j10 = andIncrement / ((long) C8355j.f29034f);
        loop0: while (true) {
            objM9244a = C6875b.m9244a(c8356k, j10, aVar);
            if (!C6896w.m9276c(objM9244a)) {
                AbstractC6895v abstractC6895vM9274a = C6896w.m9274a(objM9244a);
                while (true) {
                    AbstractC6895v abstractC6895v = (AbstractC6895v) atomicReferenceFieldUpdater.get(this);
                    if (abstractC6895v.f23254c >= abstractC6895vM9274a.f23254c) {
                        break loop0;
                    }
                    if (!abstractC6895vM9274a.m9273j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, abstractC6895v, abstractC6895vM9274a)) {
                            if (!abstractC6895v.m9271f()) {
                                break loop0;
                            }
                            abstractC6895v.m9248e();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == abstractC6895v);
                    if (abstractC6895vM9274a.m9271f()) {
                        abstractC6895vM9274a.m9248e();
                    }
                }
            } else {
                break;
            }
        }
        C8356k c8356k2 = (C8356k) C6896w.m9274a(objM9244a);
        int i10 = (int) (andIncrement % ((long) C8355j.f29034f));
        AtomicReferenceArray atomicReferenceArray = c8356k2.f29035e;
        while (!atomicReferenceArray.compareAndSet(i10, null, interfaceC4084W0)) {
            if (atomicReferenceArray.get(i10) != null) {
                C6898y c6898y = C8355j.f29030b;
                C6898y c6898y2 = C8355j.f29031c;
                while (!atomicReferenceArray.compareAndSet(i10, c6898y, c6898y2)) {
                    if (atomicReferenceArray.get(i10) != c6898y) {
                        return false;
                    }
                }
                if (interfaceC4084W0 instanceof InterfaceC4107j) {
                    ((InterfaceC4107j) interfaceC4084W0).mo6226E(Unit.f64582a, this.f29026b);
                    return true;
                }
                if (interfaceC4084W0 instanceof InterfaceC8024f) {
                    ((InterfaceC8024f) interfaceC4084W0).mo10549b(Unit.f64582a);
                    return true;
                }
                throw new IllegalStateException(("unexpected: " + interfaceC4084W0).toString());
            }
        }
        interfaceC4084W0.mo6199c(c8356k2, i10);
        return true;
    }

    public final void release() {
        int i10;
        Object objM9244a;
        boolean zMo10550d;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f29024g;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            int i11 = this.f29025a;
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
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f29020c;
            C8356k c8356k = (C8356k) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = f29021d.getAndIncrement(this);
            long j10 = andIncrement2 / ((long) C8355j.f29034f);
            C8353h c8353h = C8353h.f29028a;
            while (true) {
                objM9244a = C6875b.m9244a(c8356k, j10, c8353h);
                if (!C6896w.m9276c(objM9244a)) {
                    AbstractC6895v abstractC6895vM9274a = C6896w.m9274a(objM9244a);
                    while (true) {
                        AbstractC6895v abstractC6895v = (AbstractC6895v) atomicReferenceFieldUpdater.get(this);
                        if (abstractC6895v.f23254c >= abstractC6895vM9274a.f23254c) {
                            break;
                        }
                        if (!abstractC6895vM9274a.m9273j()) {
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(this, abstractC6895v, abstractC6895vM9274a)) {
                                if (!abstractC6895v.m9271f()) {
                                    break;
                                }
                                abstractC6895v.m9248e();
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(this) == abstractC6895v);
                        if (abstractC6895vM9274a.m9271f()) {
                            abstractC6895vM9274a.m9248e();
                        }
                    }
                } else {
                    break;
                }
            }
            C8356k c8356k2 = (C8356k) C6896w.m9274a(objM9244a);
            c8356k2.m9245b();
            zMo10550d = false;
            if (c8356k2.f23254c <= j10) {
                int i12 = (int) (andIncrement2 % ((long) C8355j.f29034f));
                C6898y c6898y = C8355j.f29030b;
                AtomicReferenceArray atomicReferenceArray = c8356k2.f29035e;
                Object andSet = atomicReferenceArray.getAndSet(i12, c6898y);
                if (andSet == null) {
                    int i13 = C8355j.f29029a;
                    int i14 = 0;
                    while (true) {
                        if (i14 >= i13) {
                            C6898y c6898y2 = C8355j.f29030b;
                            C6898y c6898y3 = C8355j.f29032d;
                            do {
                                if (atomicReferenceArray.compareAndSet(i12, c6898y2, c6898y3)) {
                                    zMo10550d = true;
                                    break;
                                }
                            } while (atomicReferenceArray.get(i12) == c6898y2);
                            zMo10550d = !zMo10550d;
                            break;
                        }
                        if (atomicReferenceArray.get(i12) == C8355j.f29031c) {
                            zMo10550d = true;
                            break;
                        }
                        i14++;
                    }
                } else if (andSet != C8355j.f29033e) {
                    if (andSet instanceof InterfaceC4107j) {
                        InterfaceC4107j interfaceC4107j = (InterfaceC4107j) andSet;
                        C6898y c6898yMo6229f = interfaceC4107j.mo6229f(Unit.f64582a, this.f29026b);
                        if (c6898yMo6229f != null) {
                            interfaceC4107j.mo6227N(c6898yMo6229f);
                            zMo10550d = true;
                            break;
                            break;
                        }
                    } else {
                        if (!(andSet instanceof InterfaceC8024f)) {
                            throw new IllegalStateException(("unexpected: " + andSet).toString());
                        }
                        zMo10550d = ((InterfaceC8024f) andSet).mo10550d(this, Unit.f64582a);
                    }
                }
            }
        } while (!zMo10550d);
    }
}
