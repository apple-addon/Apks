package Nj;

import Uj.C2508g;
import Uj.C2509h;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Nj.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C1709l<T> extends W<T> implements InterfaceC1705j<T>, p150gi.d, W0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f13637f = AtomicIntegerFieldUpdater.newUpdater(C1709l.class, "_decisionAndIndex$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f13638g = AtomicReferenceFieldUpdater.newUpdater(C1709l.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f13639h = AtomicReferenceFieldUpdater.newUpdater(C1709l.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Continuation<T> f13640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p108ei.e f13641e;

    public C1709l(int i10, Continuation continuation) {
        super(i10);
        this.f13640d = continuation;
        this.f13641e = continuation.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C1689b.f13600a;
    }

    public static Object D(E0 e10, Object obj, int i10, p308oi.q qVar) {
        if (obj instanceof C1726u) {
            return obj;
        }
        if (i10 != 1 && i10 != 2) {
            return obj;
        }
        if (qVar != null || (e10 instanceof InterfaceC1703i)) {
            return new C1724t(obj, e10 instanceof InterfaceC1703i ? (InterfaceC1703i) e10 : null, qVar, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void y(E0 e10, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + e10 + ", already has " + obj).toString());
    }

    public final void A() {
        Continuation<T> continuation = this.f13640d;
        Throwable th2 = null;
        C2508g c2508g = continuation instanceof C2508g ? (C2508g) continuation : null;
        if (c2508g != null) {
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C2508g.f22926h;
                Object obj = atomicReferenceFieldUpdater.get(c2508g);
                Uj.y yVar = C2509h.f22932b;
                if (obj != yVar) {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(c2508g, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(c2508g) != obj) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    th2 = (Throwable) obj;
                    break;
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(c2508g, yVar, this)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(c2508g) == yVar);
            }
            if (th2 == null) {
                return;
            }
            n();
            q(th2);
        }
    }

    public final <R> void B(R r10, int i10, p308oi.q<? super Throwable, ? super R, ? super p108ei.e, Unit> qVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13638g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof E0)) {
                if (obj instanceof C1713n) {
                    C1713n c1713n = (C1713n) obj;
                    c1713n.getClass();
                    if (C1713n.f13644c.compareAndSet(c1713n, 0, 1)) {
                        if (qVar != null) {
                            l(qVar, c1713n.f13662a, r10);
                            return;
                        }
                        return;
                    }
                }
                throw new IllegalStateException(("Already resumed, but proposed with update " + r10).toString());
            }
            Object objD = D((E0) obj, r10, i10, qVar);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, objD)) {
                    if (!x()) {
                        n();
                    }
                    o(i10);
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    public final void C(C c10, Unit unit) {
        Continuation<T> continuation = this.f13640d;
        C2508g c2508g = continuation instanceof C2508g ? (C2508g) continuation : null;
        B(unit, (c2508g != null ? c2508g.f22927d : null) == c10 ? 4 : this.f13592c, null);
    }

    @Override // Nj.InterfaceC1705j
    public final <R extends T> void E(R r10, p308oi.q<? super Throwable, ? super R, ? super p108ei.e, Unit> qVar) {
        B(r10, this.f13592c, qVar);
    }

    public final Uj.y F(Object obj, p308oi.q qVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13638g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            boolean z10 = obj2 instanceof E0;
            Uj.y yVar = C1711m.f13643a;
            if (!z10) {
                boolean z11 = obj2 instanceof C1724t;
                return null;
            }
            Object objD = D((E0) obj2, obj, this.f13592c, qVar);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objD)) {
                    if (!x()) {
                        n();
                    }
                    return yVar;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    @Override // Nj.InterfaceC1705j
    public final void N(Object obj) {
        o(this.f13592c);
    }

    @Override // Nj.W
    public final void a(CancellationException cancellationException) {
        CancellationException cancellationException2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13638g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof E0) {
                throw new IllegalStateException("Not completed");
            }
            if (obj instanceof C1726u) {
                return;
            }
            if (!(obj instanceof C1724t)) {
                cancellationException2 = cancellationException;
                C1724t c1724t = new C1724t(obj, (InterfaceC1703i) null, (p308oi.q) null, cancellationException2, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c1724t)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            C1724t c1724t2 = (C1724t) obj;
            if (c1724t2.f13659e != null) {
                throw new IllegalStateException("Must be called at most once");
            }
            C1724t c1724tA = C1724t.a(c1724t2, null, cancellationException, 15);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, c1724tA)) {
                    InterfaceC1703i interfaceC1703i = c1724t2.f13656b;
                    if (interfaceC1703i != null) {
                        k(interfaceC1703i, cancellationException);
                    }
                    p308oi.q<Throwable, R, p108ei.e, Unit> qVar = c1724t2.f13657c;
                    if (qVar != 0) {
                        l(qVar, cancellationException, c1724t2.f13655a);
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
            cancellationException2 = cancellationException;
            cancellationException = cancellationException2;
        }
    }

    @Override // Nj.W
    public final Continuation<T> b() {
        return this.f13640d;
    }

    @Override // Nj.W0
    public final void c(Uj.v<?> vVar, int i10) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i11;
        do {
            atomicIntegerFieldUpdater = f13637f;
            i11 = atomicIntegerFieldUpdater.get(this);
            if ((i11 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, ((i11 >> 29) << 29) + i10));
        v(vVar);
    }

    @Override // Nj.InterfaceC1705j
    public final void d(final p308oi.l lVar, Object obj) {
        B(obj, this.f13592c, new p308oi.q() { // from class: Nj.k
            @Override // p308oi.q
            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                lVar.invoke((Throwable) obj2);
                return Unit.f62964a;
            }
        });
    }

    @Override // Nj.W
    public final Throwable e(Object obj) {
        Throwable thE = super.e(obj);
        if (thE != null) {
            return thE;
        }
        return null;
    }

    @Override // Nj.InterfaceC1705j
    public final Uj.y f(Object obj, p308oi.q qVar) {
        return F(obj, qVar);
    }

    @Override // Nj.InterfaceC1705j
    public final Uj.y g(Object obj) {
        return F(obj, null);
    }

    @Override // p150gi.d
    public final p150gi.d getCallerFrame() {
        Continuation<T> continuation = this.f13640d;
        if (continuation instanceof p150gi.d) {
            return (p150gi.d) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final p108ei.e getContext() {
        return this.f13641e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Nj.W
    public final <T> T h(Object obj) {
        return obj instanceof C1724t ? (T) ((C1724t) obj).f13655a : obj;
    }

    @Override // Nj.InterfaceC1705j
    public final boolean isActive() {
        return f13638g.get(this) instanceof E0;
    }

    @Override // Nj.W
    public final Object j() {
        return f13638g.get(this);
    }

    public final void k(InterfaceC1703i interfaceC1703i, Throwable th2) {
        try {
            interfaceC1703i.a(th2);
        } catch (Throwable th3) {
            E.a(this.f13641e, new C1728v("Exception in invokeOnCancellation handler for " + this, th3));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> void l(p308oi.q<? super Throwable, ? super R, ? super p108ei.e, Unit> qVar, Throwable th2, R r10) {
        p108ei.e eVar = this.f13641e;
        try {
            qVar.invoke(th2, r10, eVar);
        } catch (Throwable th3) {
            E.a(eVar, new C1728v("Exception in resume onCancellation handler for " + this, th3));
        }
    }

    public final void m(Uj.v<?> vVar, Throwable th2) {
        p108ei.e eVar = this.f13641e;
        int i10 = f13637f.get(this) & 536870911;
        if (i10 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            vVar.h(i10, eVar);
        } catch (Throwable th3) {
            E.a(eVar, new C1728v("Exception in invokeOnCancellation handler for " + this, th3));
        }
    }

    public final void n() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13639h;
        InterfaceC1688a0 interfaceC1688a0 = (InterfaceC1688a0) atomicReferenceFieldUpdater.get(this);
        if (interfaceC1688a0 == null) {
            return;
        }
        interfaceC1688a0.dispose();
        atomicReferenceFieldUpdater.set(this, D0.f13562a);
    }

    public final void o(int i10) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i11;
        do {
            atomicIntegerFieldUpdater = f13637f;
            i11 = atomicIntegerFieldUpdater.get(this);
            int i12 = i11 >> 29;
            if (i12 != 0) {
                if (i12 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                boolean z10 = i10 == 4;
                Continuation<T> continuation = this.f13640d;
                if (!z10 && (continuation instanceof C2508g)) {
                    boolean z11 = i10 == 1 || i10 == 2;
                    int i13 = this.f13592c;
                    if (z11 == (i13 == 1 || i13 == 2)) {
                        C2508g c2508g = (C2508g) continuation;
                        C c10 = c2508g.f22927d;
                        p108ei.e context = c2508g.f22928e.getContext();
                        if (C2509h.c(c10, context)) {
                            C2509h.b(c10, context, this);
                            return;
                        }
                        AbstractC1696e0 abstractC1696e0A = N0.a();
                        if (abstractC1696e0A.f13617b >= 4294967296L) {
                            abstractC1696e0A.A0(this);
                            return;
                        }
                        abstractC1696e0A.D0(true);
                        try {
                            Ij.b.g(this, continuation, true);
                            do {
                            } while (abstractC1696e0A.M0());
                        } catch (Throwable th2) {
                            try {
                                i(th2);
                            } finally {
                                abstractC1696e0A.z0(true);
                            }
                        }
                        return;
                    }
                }
                Ij.b.g(this, continuation, z10);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED + (536870911 & i11)));
    }

    public Throwable p(C1733x0 c1733x0) {
        return c1733x0.i();
    }

    @Override // Nj.InterfaceC1705j
    public final boolean q(Throwable th2) {
        Throwable cancellationException;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13638g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof E0)) {
                return false;
            }
            boolean z10 = (obj instanceof InterfaceC1703i) || (obj instanceof Uj.v);
            if (th2 == null) {
                cancellationException = new CancellationException("Continuation " + this + " was cancelled normally");
            } else {
                cancellationException = th2;
            }
            C1713n c1713n = new C1713n(cancellationException, z10);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, c1713n)) {
                    E0 e10 = (E0) obj;
                    if (e10 instanceof InterfaceC1703i) {
                        k((InterfaceC1703i) obj, th2);
                    } else if (e10 instanceof Uj.v) {
                        m((Uj.v) obj, th2);
                    }
                    if (!x()) {
                        n();
                    }
                    o(this.f13592c);
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    public final Object r() throws Throwable {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i10;
        boolean zX = x();
        do {
            atomicIntegerFieldUpdater = f13637f;
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                if (zX) {
                    A();
                }
                Object obj = f13638g.get(this);
                if (obj instanceof C1726u) {
                    throw ((C1726u) obj).f13662a;
                }
                int i12 = this.f13592c;
                if (i12 == 1 || i12 == 2) {
                    InterfaceC1721r0 interfaceC1721r0 = (InterfaceC1721r0) this.f13641e.get(InterfaceC1721r0.a.f13653a);
                    if (interfaceC1721r0 != null && !interfaceC1721r0.isActive()) {
                        CancellationException cancellationExceptionI = interfaceC1721r0.i();
                        a(cancellationExceptionI);
                        throw cancellationExceptionI;
                    }
                }
                return h(obj);
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, 536870912 + (536870911 & i10)));
        if (((InterfaceC1688a0) f13639h.get(this)) == null) {
            t();
        }
        if (zX) {
            A();
        }
        return p129fi.a.COROUTINE_SUSPENDED;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Throwable thA = p020ai.q.a(obj);
        if (thA != null) {
            obj = new C1726u(thA, false);
        }
        B(obj, this.f13592c, null);
    }

    public final void s() {
        InterfaceC1688a0 interfaceC1688a0T = t();
        if (interfaceC1688a0T != null && w()) {
            interfaceC1688a0T.dispose();
            f13639h.set(this, D0.f13562a);
        }
    }

    public final InterfaceC1688a0 t() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        InterfaceC1721r0 interfaceC1721r0 = (InterfaceC1721r0) this.f13641e.get(InterfaceC1721r0.a.f13653a);
        if (interfaceC1721r0 == null) {
            return null;
        }
        InterfaceC1688a0 interfaceC1688a0L = C1727u0.l(interfaceC1721r0, new C1715o(this));
        do {
            atomicReferenceFieldUpdater = f13639h;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, interfaceC1688a0L)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return interfaceC1688a0L;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(z());
        sb2.append('(');
        sb2.append(K.l(this.f13640d));
        sb2.append("){");
        Object obj = f13638g.get(this);
        if (obj instanceof E0) {
            str = "Active";
        } else {
            str = obj instanceof C1713n ? "Cancelled" : "Completed";
        }
        sb2.append(str);
        sb2.append("}@");
        sb2.append(K.e(this));
        return sb2.toString();
    }

    public final void u(p308oi.l<? super Throwable, Unit> lVar) {
        v(new InterfaceC1703i.a(lVar));
    }

    public final void v(E0 e10) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13638g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C1689b) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, e10)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            if ((obj instanceof InterfaceC1703i) || (obj instanceof Uj.v)) {
                y(e10, obj);
                throw null;
            }
            if (obj instanceof C1726u) {
                C1726u c1726u = (C1726u) obj;
                c1726u.getClass();
                if (!C1726u.f13661b.compareAndSet(c1726u, 0, 1)) {
                    y(e10, obj);
                    throw null;
                }
                if (obj instanceof C1713n) {
                    if (obj == null) {
                        c1726u = null;
                    }
                    Throwable th2 = c1726u != null ? c1726u.f13662a : null;
                    if (e10 instanceof InterfaceC1703i) {
                        k((InterfaceC1703i) e10, th2);
                        return;
                    } else {
                        kotlin.jvm.internal.l.e(e10, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                        m((Uj.v) e10, th2);
                        return;
                    }
                }
                return;
            }
            if (!(obj instanceof C1724t)) {
                if (e10 instanceof Uj.v) {
                    return;
                }
                kotlin.jvm.internal.l.e(e10, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                C1724t c1724t = new C1724t(obj, (InterfaceC1703i) e10, (p308oi.q) null, (CancellationException) null, 28);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c1724t)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            C1724t c1724t2 = (C1724t) obj;
            if (c1724t2.f13656b != null) {
                y(e10, obj);
                throw null;
            }
            if (e10 instanceof Uj.v) {
                return;
            }
            kotlin.jvm.internal.l.e(e10, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
            InterfaceC1703i interfaceC1703i = (InterfaceC1703i) e10;
            Throwable th3 = c1724t2.f13659e;
            if (th3 != null) {
                k(interfaceC1703i, th3);
                return;
            }
            C1724t c1724tA = C1724t.a(c1724t2, interfaceC1703i, null, 29);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c1724tA)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                }
            }
            return;
        }
    }

    public final boolean w() {
        return !(f13638g.get(this) instanceof E0);
    }

    public final boolean x() {
        if (this.f13592c != 2) {
            return false;
        }
        Continuation<T> continuation = this.f13640d;
        kotlin.jvm.internal.l.e(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return C2508g.f22926h.get((C2508g) continuation) != null;
    }

    public String z() {
        return "CancellableContinuation";
    }
}
