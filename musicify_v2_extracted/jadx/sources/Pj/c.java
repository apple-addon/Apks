package Pj;

import Gj.B;
import J3.C1358q;
import Nj.C1709l;
import Nj.InterfaceC1705j;
import Nj.W0;
import Uj.AbstractC2504c;
import Uj.C2503b;
import Uj.y;
import com.apple.android.music.library3.W;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5267k;
import kotlin.jvm.internal.J;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class c<E> implements h<E> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f15499b = AtomicLongFieldUpdater.newUpdater(c.class, "sendersAndCloseStatus$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f15500c = AtomicLongFieldUpdater.newUpdater(c.class, "receivers$volatile");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f15501d = AtomicLongFieldUpdater.newUpdater(c.class, "bufferEnd$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f15502e = AtomicLongFieldUpdater.newUpdater(c.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f15503f = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "sendSegment$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f15504g = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "receiveSegment$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f15505h = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "bufferEndSegment$volatile");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f15506j = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_closeCause$volatile");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f15507k = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15508a;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements j<E>, W0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f15509a = g.f15537p;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public C1709l<? super Boolean> f15510b;

        public a() {
        }

        @Override // Pj.j
        public final Object a(p150gi.c cVar) throws Throwable {
            m<E> mVarM;
            Boolean bool;
            Object obj = this.f15509a;
            boolean z10 = true;
            if (obj == g.f15537p || obj == g.l) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c.f15504g;
                c<E> cVar2 = c.this;
                m<E> mVar = (m) atomicReferenceFieldUpdater.get(cVar2);
                while (!cVar2.u()) {
                    long andIncrement = c.f15500c.getAndIncrement(cVar2);
                    long j10 = g.f15524b;
                    long j11 = andIncrement / j10;
                    int i10 = (int) (andIncrement % j10);
                    if (mVar.f22962c != j11) {
                        mVarM = cVar2.m(j11, mVar);
                        if (mVarM == null) {
                            continue;
                        }
                    } else {
                        mVarM = mVar;
                    }
                    Object objM = cVar2.M(mVarM, i10, andIncrement, null);
                    y yVar = g.f15534m;
                    if (objM == yVar) {
                        throw new IllegalStateException("unreachable");
                    }
                    y yVar2 = g.f15536o;
                    if (objM == yVar2) {
                        if (andIncrement < cVar2.q()) {
                            mVarM.b();
                        }
                        mVar = mVarM;
                    } else {
                        if (objM == g.f15535n) {
                            c<E> cVar3 = c.this;
                            C1709l<? super Boolean> c1709lG = Bi.e.g(W.c(cVar));
                            try {
                                this.f15510b = c1709lG;
                                Object objM2 = cVar3.M(mVarM, i10, andIncrement, this);
                                if (objM2 != yVar) {
                                    if (objM2 == yVar2) {
                                        if (andIncrement < cVar3.q()) {
                                            mVarM.b();
                                        }
                                        m<E> mVar2 = (m) c.f15504g.get(cVar3);
                                        while (true) {
                                            if (cVar3.u()) {
                                                C1709l<? super Boolean> c1709l = this.f15510b;
                                                kotlin.jvm.internal.l.d(c1709l);
                                                this.f15510b = null;
                                                this.f15509a = g.l;
                                                Throwable thN = cVar2.n();
                                                if (thN != null) {
                                                    c1709l.resumeWith(p020ai.r.a(thN));
                                                    break;
                                                }
                                                c1709l.resumeWith(Boolean.FALSE);
                                                break;
                                            }
                                            long andIncrement2 = c.f15500c.getAndIncrement(cVar3);
                                            long j12 = g.f15524b;
                                            long j13 = andIncrement2 / j12;
                                            int i11 = (int) (andIncrement2 % j12);
                                            if (mVar2.f22962c != j13) {
                                                m<E> mVarM2 = cVar3.m(j13, mVar2);
                                                if (mVarM2 != null) {
                                                    mVar2 = mVarM2;
                                                }
                                            }
                                            Object objM3 = cVar3.M(mVar2, i11, andIncrement2, this);
                                            if (objM3 == g.f15534m) {
                                                c(mVar2, i11);
                                                break;
                                            }
                                            if (objM3 == g.f15536o) {
                                                if (andIncrement2 < cVar3.q()) {
                                                    mVar2.b();
                                                }
                                            } else {
                                                if (objM3 == g.f15535n) {
                                                    throw new IllegalStateException("unexpected");
                                                }
                                                mVar2.b();
                                                this.f15509a = objM3;
                                                this.f15510b = null;
                                                bool = Boolean.TRUE;
                                            }
                                        }
                                    } else {
                                        mVarM.b();
                                        this.f15509a = objM2;
                                        this.f15510b = null;
                                        bool = Boolean.TRUE;
                                    }
                                    c1709lG.E(bool, null);
                                    break;
                                }
                                c(mVarM, i10);
                                Object objR = c1709lG.r();
                                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                                return objR;
                            } catch (Throwable th2) {
                                c1709lG.A();
                                throw th2;
                            }
                        }
                        mVarM.b();
                        this.f15509a = objM;
                    }
                }
                this.f15509a = g.l;
                Throwable thN2 = cVar2.n();
                if (thN2 != null) {
                    int i12 = Uj.x.f22963a;
                    throw thN2;
                }
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }

        @Override // Nj.W0
        public final void c(Uj.v<?> vVar, int i10) {
            C1709l<? super Boolean> c1709l = this.f15510b;
            if (c1709l != null) {
                c1709l.c(vVar, i10);
            }
        }

        @Override // Pj.j
        public final E next() throws Throwable {
            E e10 = (E) this.f15509a;
            y yVar = g.f15537p;
            if (e10 == yVar) {
                throw new IllegalStateException("`hasNext()` has not been invoked");
            }
            this.f15509a = yVar;
            if (e10 != g.l) {
                return e10;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater = c.f15499b;
            Throwable thO = c.this.o();
            int i10 = Uj.x.f22963a;
            throw thO;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements W0 {
        @Override // Nj.W0
        public final void c(Uj.v<?> vVar, int i10) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: Pj.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C0162c extends C5267k implements p308oi.q<c<?>, Yj.f<?>, Object, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0162c f15512a = new C0162c(3, c.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

        @Override // p308oi.q
        public final Unit invoke(c<?> cVar, Yj.f<?> fVar, Object obj) {
            c.d(cVar, fVar);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d extends C5267k implements p308oi.q<c<?>, Object, Object, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f15513a = new d(3, c.class, "processResultSelectReceive", "processResultSelectReceive(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);

        @Override // p308oi.q
        public final Object invoke(c<?> cVar, Object obj, Object obj2) throws Throwable {
            c<?> cVar2 = cVar;
            AtomicLongFieldUpdater atomicLongFieldUpdater = c.f15499b;
            cVar2.getClass();
            if (obj2 != g.l) {
                return obj2;
            }
            throw cVar2.o();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class e extends C5267k implements p308oi.q<c<?>, Yj.f<?>, Object, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f15514a = new e(3, c.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

        @Override // p308oi.q
        public final Unit invoke(c<?> cVar, Yj.f<?> fVar, Object obj) {
            c.d(cVar, fVar);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class f extends C5267k implements p308oi.q<c<?>, Object, Object, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f15515a = new f(3, c.class, "processResultSelectReceiveCatching", "processResultSelectReceiveCatching(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);

        @Override // p308oi.q
        public final Object invoke(c<?> cVar, Object obj, Object obj2) {
            c<?> cVar2 = cVar;
            AtomicLongFieldUpdater atomicLongFieldUpdater = c.f15499b;
            cVar2.getClass();
            if (obj2 == g.l) {
                obj2 = new l.a(cVar2.n());
            }
            return new l(obj2);
        }
    }

    public c(int i10) {
        this.f15508a = i10;
        if (i10 < 0) {
            throw new IllegalArgumentException(C1358q.d(i10, "Invalid channel capacity: ", ", should be >=0").toString());
        }
        m<Object> mVar = g.f15523a;
        this.bufferEnd$volatile = i10 != 0 ? i10 != Integer.MAX_VALUE ? i10 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = f15501d.get(this);
        m<Object> mVar2 = new m<>(0L, null, this, 3);
        this.sendSegment$volatile = mVar2;
        this.receiveSegment$volatile = mVar2;
        if (w()) {
            mVar2 = g.f15523a;
            kotlin.jvm.internal.l.e(mVar2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = mVar2;
        this._closeCause$volatile = g.f15540s;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static Object C(c cVar, p150gi.c cVar2) throws Throwable {
        Pj.d dVar;
        m<E> mVar;
        if (cVar2 instanceof Pj.d) {
            dVar = (Pj.d) cVar2;
            int i10 = dVar.f15518c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f15518c = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new Pj.d(cVar, cVar2);
            }
        } else {
            dVar = new Pj.d(cVar, cVar2);
        }
        Pj.d dVar2 = dVar;
        Object obj = dVar2.f15516a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = dVar2.f15518c;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            return ((l) obj).f15546a;
        }
        p020ai.r.b(obj);
        m<E> mVar2 = (m) f15504g.get(cVar);
        while (!cVar.u()) {
            long andIncrement = f15500c.getAndIncrement(cVar);
            long j10 = g.f15524b;
            long j11 = andIncrement / j10;
            int i12 = (int) (andIncrement % j10);
            if (mVar2.f22962c != j11) {
                m<E> mVarM = cVar.m(j11, mVar2);
                if (mVarM == null) {
                    continue;
                } else {
                    mVar = mVarM;
                }
            } else {
                mVar = mVar2;
            }
            c cVar3 = cVar;
            Object objM = cVar3.M(mVar, i12, andIncrement, null);
            if (objM == g.f15534m) {
                throw new IllegalStateException("unexpected");
            }
            if (objM != g.f15536o) {
                if (objM != g.f15535n) {
                    mVar.b();
                    return objM;
                }
                dVar2.f15518c = 1;
                Object objE = cVar3.E(mVar, i12, andIncrement, dVar2);
                return objE == aVar ? aVar : objE;
            }
            if (andIncrement < cVar3.q()) {
                mVar.b();
            }
            cVar = cVar3;
            mVar2 = mVar;
        }
        return new l.a(cVar.n());
    }

    public static final m b(c cVar, long j10, m mVar) {
        Object objA;
        c cVar2;
        cVar.getClass();
        m<Object> mVar2 = g.f15523a;
        Pj.f fVar = Pj.f.f15522a;
        loop0: while (true) {
            objA = C2503b.a(mVar, j10, fVar);
            if (!Uj.w.c(objA)) {
                Uj.v vVarA = Uj.w.a(objA);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15503f;
                    Uj.v vVar = (Uj.v) atomicReferenceFieldUpdater.get(cVar);
                    if (vVar.f22962c >= vVarA.f22962c) {
                        break loop0;
                    }
                    if (!vVarA.j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(cVar, vVar, vVarA)) {
                            if (!vVar.f()) {
                                break loop0;
                            }
                            vVar.e();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(cVar) == vVar);
                    if (vVarA.f()) {
                        vVarA.e();
                    }
                }
            } else {
                break;
            }
        }
        boolean zC = Uj.w.c(objA);
        AtomicLongFieldUpdater atomicLongFieldUpdater = f15500c;
        if (zC) {
            cVar.J();
            if (mVar.f22962c * ((long) g.f15524b) < atomicLongFieldUpdater.get(cVar)) {
                mVar.b();
                return null;
            }
        } else {
            m mVar3 = (m) Uj.w.a(objA);
            long j11 = mVar3.f22962c;
            if (j11 <= j10) {
                return mVar3;
            }
            long j12 = ((long) g.f15524b) * j11;
            while (true) {
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = f15499b;
                long j13 = atomicLongFieldUpdater2.get(cVar);
                long j14 = 1152921504606846975L & j13;
                if (j14 >= j12) {
                    cVar2 = cVar;
                    break;
                }
                cVar2 = cVar;
                if (atomicLongFieldUpdater2.compareAndSet(cVar2, j13, j14 + (((long) ((int) (j13 >> 60))) << 60))) {
                    break;
                }
                cVar = cVar2;
            }
            if (j11 * ((long) g.f15524b) < atomicLongFieldUpdater.get(cVar2)) {
                mVar3.b();
            }
        }
        return null;
    }

    public static final void c(c cVar, Object obj, C1709l c1709l) {
        cVar.getClass();
        c1709l.resumeWith(p020ai.r.a(cVar.p()));
    }

    public static final void d(c cVar, Yj.f fVar) {
        m<E> mVar;
        cVar.getClass();
        m<E> mVar2 = (m) f15504g.get(cVar);
        while (!cVar.u()) {
            long andIncrement = f15500c.getAndIncrement(cVar);
            long j10 = g.f15524b;
            long j11 = andIncrement / j10;
            int i10 = (int) (andIncrement % j10);
            if (mVar2.f22962c != j11) {
                m<E> mVarM = cVar.m(j11, mVar2);
                if (mVarM == null) {
                    continue;
                } else {
                    mVar = mVarM;
                }
            } else {
                mVar = mVar2;
            }
            Object objM = cVar.M(mVar, i10, andIncrement, fVar);
            mVar2 = mVar;
            if (objM == g.f15534m) {
                W0 w10 = fVar instanceof W0 ? (W0) fVar : null;
                if (w10 != null) {
                    w10.c(mVar2, i10);
                    return;
                }
                return;
            }
            if (objM != g.f15536o) {
                if (objM == g.f15535n) {
                    throw new IllegalStateException("unexpected");
                }
                mVar2.b();
                fVar.b(objM);
                return;
            }
            if (andIncrement < cVar.q()) {
                mVar2.b();
            }
            cVar = cVar;
            fVar = fVar;
        }
        fVar.b(g.l);
    }

    public static final int f(c cVar, m mVar, int i10, Object obj, long j10, Object obj2, boolean z10) {
        cVar.getClass();
        mVar.n(i10, obj);
        if (z10) {
            return cVar.N(mVar, i10, obj, j10, obj2, z10);
        }
        Object objL = mVar.l(i10);
        if (objL == null) {
            if (cVar.g(j10)) {
                if (mVar.k(null, i10, g.f15526d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (mVar.k(null, i10, obj2)) {
                    return 2;
                }
            }
        } else if (objL instanceof W0) {
            mVar.n(i10, null);
            if (cVar.K(objL, obj)) {
                mVar.o(i10, g.f15531i);
                return 0;
            }
            y yVar = g.f15533k;
            if (mVar.f15549f.getAndSet((i10 * 2) + 1, yVar) == yVar) {
                return 5;
            }
            mVar.m(i10, true);
            return 5;
        }
        return cVar.N(mVar, i10, obj, j10, obj2, z10);
    }

    public static void r(c cVar) {
        cVar.getClass();
        AtomicLongFieldUpdater atomicLongFieldUpdater = f15502e;
        if ((atomicLongFieldUpdater.addAndGet(cVar, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(cVar) & 4611686018427387904L) != 0) {
            }
        }
    }

    @Override // Pj.v
    public final Yj.c A() {
        e eVar = e.f15514a;
        kotlin.jvm.internal.l.e(eVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        J.d(3, eVar);
        f fVar = f.f15515a;
        kotlin.jvm.internal.l.e(fVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        J.d(3, fVar);
        return new Yj.c(this, eVar, fVar, null);
    }

    @Override // Pj.v
    public final Object B() {
        m<E> mVar;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f15500c;
        long j10 = atomicLongFieldUpdater.get(this);
        long j11 = f15499b.get(this);
        if (t(j11, true)) {
            return new l.a(n());
        }
        long j12 = j11 & 1152921504606846975L;
        l.b bVar = l.f15545b;
        if (j10 >= j12) {
            return bVar;
        }
        Object obj = g.f15533k;
        m<E> mVar2 = (m) f15504g.get(this);
        while (!this.u()) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j13 = g.f15524b;
            long j14 = andIncrement / j13;
            int i10 = (int) (andIncrement % j13);
            if (mVar2.f22962c != j14) {
                m<E> mVarM = this.m(j14, mVar2);
                if (mVarM == null) {
                    continue;
                } else {
                    mVar = mVarM;
                }
            } else {
                mVar = mVar2;
            }
            c<E> cVar = this;
            Object objM = cVar.M(mVar, i10, andIncrement, obj);
            mVar2 = mVar;
            if (objM == g.f15534m) {
                W0 w10 = obj instanceof W0 ? (W0) obj : null;
                if (w10 != null) {
                    w10.c(mVar2, i10);
                }
                cVar.O(andIncrement);
                mVar2.i();
                return bVar;
            }
            if (objM != g.f15536o) {
                if (objM == g.f15535n) {
                    throw new IllegalStateException("unexpected");
                }
                mVar2.b();
                return objM;
            }
            if (andIncrement < cVar.q()) {
                mVar2.b();
            }
            this = cVar;
        }
        return new l.a(this.n());
    }

    @Override // Pj.w
    public final void D(r.b bVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = f15507k;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, bVar)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            y yVar = g.f15538q;
            if (obj != yVar) {
                if (obj == g.f15539r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
            y yVar2 = g.f15539r;
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, yVar, yVar2)) {
                    bVar.invoke(n());
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == yVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object E(m mVar, int i10, long j10, p150gi.c cVar) throws Throwable {
        Pj.e eVar;
        l lVar;
        m<E> mVar2;
        if (cVar instanceof Pj.e) {
            eVar = (Pj.e) cVar;
            int i11 = eVar.f15521c;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                eVar.f15521c = i11 - Integer.MIN_VALUE;
            } else {
                eVar = new Pj.e(this, cVar);
            }
        } else {
            eVar = new Pj.e(this, cVar);
        }
        Object objR = eVar.f15519a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = eVar.f15521c;
        if (i12 == 0) {
            p020ai.r.b(objR);
            eVar.f15521c = 1;
            C1709l c1709lG = Bi.e.g(W.c(eVar));
            try {
                u uVar = new u(c1709lG);
                Object objM = M(mVar, i10, j10, uVar);
                if (objM != g.f15534m) {
                    if (objM == g.f15536o) {
                        if (j10 < q()) {
                            mVar.b();
                        }
                        m<E> mVar3 = (m) f15504g.get(this);
                        while (true) {
                            if (u()) {
                                c1709lG.resumeWith(new l(new l.a(n())));
                                break;
                            }
                            long andIncrement = f15500c.getAndIncrement(this);
                            long j11 = g.f15524b;
                            long j12 = andIncrement / j11;
                            int i13 = (int) (andIncrement % j11);
                            if (mVar3.f22962c != j12) {
                                m<E> mVarM = m(j12, mVar3);
                                if (mVarM != null) {
                                    mVar2 = mVarM;
                                }
                            } else {
                                mVar2 = mVar3;
                            }
                            Object objM2 = M(mVar2, i13, andIncrement, uVar);
                            m<E> mVar4 = mVar2;
                            if (objM2 == g.f15534m) {
                                uVar.c(mVar4, i13);
                                break;
                            }
                            if (objM2 == g.f15536o) {
                                if (andIncrement < q()) {
                                    mVar4.b();
                                }
                                mVar3 = mVar4;
                            } else {
                                if (objM2 == g.f15535n) {
                                    throw new IllegalStateException("unexpected");
                                }
                                mVar4.b();
                                lVar = new l(objM2);
                            }
                        }
                    } else {
                        mVar.b();
                        lVar = new l(objM);
                    }
                    c1709lG.E(lVar, null);
                    break;
                }
                uVar.c(mVar, i10);
                objR = c1709lG.r();
                p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
                if (objR == aVar) {
                    return aVar;
                }
            } catch (Throwable th2) {
                c1709lG.A();
                throw th2;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(objR);
        }
        return ((l) objR).f15546a;
    }

    @Override // Pj.v
    public final Object F(Continuation<? super E> continuation) throws Throwable {
        m<E> mVar;
        Throwable th2;
        m<E> mVar2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15504g;
        m<E> mVar3 = (m) atomicReferenceFieldUpdater.get(this);
        while (!this.u()) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f15500c;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j10 = g.f15524b;
            long j11 = andIncrement / j10;
            int i10 = (int) (andIncrement % j10);
            if (mVar3.f22962c != j11) {
                m<E> mVarM = this.m(j11, mVar3);
                if (mVarM == null) {
                    continue;
                } else {
                    mVar = mVarM;
                }
            } else {
                mVar = mVar3;
            }
            c<E> cVar = this;
            Object objM = cVar.M(mVar, i10, andIncrement, null);
            y yVar = g.f15534m;
            if (objM == yVar) {
                throw new IllegalStateException("unexpected");
            }
            y yVar2 = g.f15536o;
            if (objM == yVar2) {
                if (andIncrement < cVar.q()) {
                    mVar.b();
                }
                this = cVar;
                mVar3 = mVar;
            } else {
                if (objM != g.f15535n) {
                    mVar.b();
                    return objM;
                }
                C1709l c1709lG = Bi.e.g(W.c(continuation));
                try {
                    Object objM2 = cVar.M(mVar, i10, andIncrement, c1709lG);
                    if (objM2 != yVar) {
                        if (objM2 == yVar2) {
                            if (andIncrement < cVar.q()) {
                                mVar.b();
                            }
                            m<E> mVar4 = (m) atomicReferenceFieldUpdater.get(cVar);
                            while (true) {
                                if (cVar.u()) {
                                    c1709lG.resumeWith(p020ai.r.a(cVar.o()));
                                    break;
                                }
                                C1709l c1709l = c1709lG;
                                try {
                                    long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(cVar);
                                    long j12 = g.f15524b;
                                    long j13 = andIncrement2 / j12;
                                    int i11 = (int) (andIncrement2 % j12);
                                    if (mVar4.f22962c != j13) {
                                        try {
                                            m<E> mVarM2 = cVar.m(j13, mVar4);
                                            if (mVarM2 == null) {
                                                c1709lG = c1709l;
                                            } else {
                                                mVar2 = mVarM2;
                                            }
                                        } catch (Throwable th3) {
                                            th2 = th3;
                                            c1709lG = c1709l;
                                            c1709lG.A();
                                            throw th2;
                                        }
                                    } else {
                                        mVar2 = mVar4;
                                    }
                                    c<E> cVar2 = cVar;
                                    objM2 = cVar2.M(mVar2, i11, andIncrement2, c1709l);
                                    cVar = cVar2;
                                    m<E> mVar5 = mVar2;
                                    c1709lG = c1709l;
                                    if (objM2 == g.f15534m) {
                                        c1709lG.c(mVar5, i11);
                                        break;
                                    }
                                    if (objM2 == g.f15536o) {
                                        if (andIncrement2 < cVar.q()) {
                                            mVar5.b();
                                        }
                                        mVar4 = mVar5;
                                    } else {
                                        if (objM2 == g.f15535n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        mVar5.b();
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    c1709lG = c1709l;
                                    th2 = th;
                                    c1709lG.A();
                                    throw th2;
                                }
                            }
                        } else {
                            mVar.b();
                        }
                        c1709lG.E(objM2, null);
                        break;
                    }
                    c1709lG.c(mVar, i10);
                    Object objR = c1709lG.r();
                    p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                    return objR;
                } catch (Throwable th5) {
                    th = th5;
                }
            }
        }
        Throwable thO = this.o();
        int i12 = Uj.x.f22963a;
        throw thO;
    }

    public final void G(W0 w10, boolean z10) {
        if (w10 instanceof b) {
            ((b) w10).getClass();
            throw null;
        }
        if (w10 instanceof InterfaceC1705j) {
            ((Continuation) w10).resumeWith(p020ai.r.a(z10 ? o() : p()));
            return;
        }
        if (w10 instanceof u) {
            ((u) w10).f15559a.resumeWith(new l(new l.a(n())));
            return;
        }
        if (!(w10 instanceof a)) {
            if (w10 instanceof Yj.f) {
                ((Yj.f) w10).d(this, g.l);
                return;
            } else {
                throw new IllegalStateException(("Unexpected waiter: " + w10).toString());
            }
        }
        a aVar = (a) w10;
        C1709l<? super Boolean> c1709l = aVar.f15510b;
        kotlin.jvm.internal.l.d(c1709l);
        aVar.f15510b = null;
        aVar.f15509a = g.l;
        Throwable thN = c.this.n();
        if (thN == null) {
            c1709l.resumeWith(Boolean.FALSE);
        } else {
            c1709l.resumeWith(p020ai.r.a(thN));
        }
    }

    @Override // Pj.w
    public final boolean H(Throwable th2) {
        return h(th2, false);
    }

    /* JADX WARN: Code duplicated, block: B:87:0x0158  */
    /* JADX WARN: Code duplicated, block: B:89:0x015c A[RETURN] */
    @Override // Pj.w
    public Object I(E e10, Continuation<? super Unit> continuation) throws Throwable {
        Unit unit;
        Object objR;
        p129fi.a aVar;
        E e11;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15503f;
        m mVar = (m) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f15499b;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zT = t(andIncrement, false);
            int i10 = g.f15524b;
            long j11 = i10;
            long j12 = j10 / j11;
            int i11 = (int) (j10 % j11);
            if (mVar.f22962c != j12) {
                m mVarB = b(this, j12, mVar);
                if (mVarB != null) {
                    mVar = mVarB;
                } else if (zT) {
                    Object objZ = z(e10, continuation);
                    if (objZ != p129fi.a.COROUTINE_SUSPENDED) {
                        break;
                    }
                    return objZ;
                }
            }
            int iF = f(this, mVar, i11, e10, j10, null, zT);
            if (iF == 0) {
                mVar.b();
                break;
            }
            if (iF != 1) {
                if (iF == 2) {
                    if (!zT) {
                        break;
                    }
                    mVar.i();
                    Object objZ2 = z(e10, continuation);
                    if (objZ2 != p129fi.a.COROUTINE_SUSPENDED) {
                        break;
                    }
                    return objZ2;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = f15500c;
                if (iF == 3) {
                    C1709l c1709lG = Bi.e.g(W.c(continuation));
                    try {
                        int iF2 = f(this, mVar, i11, e10, j10, c1709lG, false);
                        if (iF2 == 0) {
                            mVar.b();
                            unit = Unit.f62964a;
                        } else {
                            if (iF2 != 1) {
                                if (iF2 != 2) {
                                    if (iF2 != 4) {
                                        String str = "unexpected";
                                        if (iF2 != 5) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        mVar.b();
                                        m mVar2 = (m) atomicReferenceFieldUpdater.get(this);
                                        while (true) {
                                            long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                            long j13 = andIncrement2 & 1152921504606846975L;
                                            boolean zT2 = t(andIncrement2, false);
                                            int i12 = g.f15524b;
                                            str = str;
                                            long j14 = i12;
                                            long j15 = j13 / j14;
                                            int i13 = (int) (j13 % j14);
                                            atomicLongFieldUpdater2 = atomicLongFieldUpdater2;
                                            if (mVar2.f22962c != j15) {
                                                m mVarB2 = b(this, j15, mVar2);
                                                if (mVarB2 != null) {
                                                    mVar2 = mVarB2;
                                                } else if (zT2) {
                                                    c(this, e10, c1709lG);
                                                    break;
                                                }
                                            }
                                            e11 = e10;
                                            int iF3 = f(this, mVar2, i13, e11, j13, c1709lG, zT2);
                                            if (iF3 == 0) {
                                                mVar2.b();
                                                unit = Unit.f62964a;
                                            } else if (iF3 == 1) {
                                                unit = Unit.f62964a;
                                            } else if (iF3 == 2) {
                                                if (!zT2) {
                                                    c1709lG.c(mVar2, i13 + i12);
                                                    break;
                                                }
                                                mVar2.i();
                                            } else {
                                                if (iF3 == 3) {
                                                    throw new IllegalStateException(str);
                                                }
                                                if (iF3 != 4) {
                                                    if (iF3 == 5) {
                                                        mVar2.b();
                                                    }
                                                } else if (j13 < atomicLongFieldUpdater2.get(this)) {
                                                    mVar2.b();
                                                }
                                            }
                                        }
                                    } else {
                                        e11 = e10;
                                        if (j10 < atomicLongFieldUpdater2.get(this)) {
                                            mVar.b();
                                        }
                                    }
                                    c(this, e11, c1709lG);
                                    break;
                                } else {
                                    c1709lG.c(mVar, i11 + i10);
                                }
                                objR = c1709lG.r();
                                aVar = p129fi.a.COROUTINE_SUSPENDED;
                                if (objR != aVar) {
                                    objR = Unit.f62964a;
                                }
                                if (objR == aVar) {
                                    break;
                                }
                                return objR;
                            }
                            unit = Unit.f62964a;
                        }
                        c1709lG.resumeWith(unit);
                        objR = c1709lG.r();
                        aVar = p129fi.a.COROUTINE_SUSPENDED;
                        if (objR != aVar) {
                            objR = Unit.f62964a;
                        }
                        if (objR == aVar) {
                            break;
                        }
                        return objR;
                    } catch (Throwable th2) {
                        c1709lG.A();
                        throw th2;
                    }
                }
                if (iF == 4) {
                    if (j10 < atomicLongFieldUpdater2.get(this)) {
                        mVar.b();
                    }
                    Object objZ3 = z(e10, continuation);
                    if (objZ3 != p129fi.a.COROUTINE_SUSPENDED) {
                        break;
                    }
                    return objZ3;
                }
                if (iF == 5) {
                    mVar.b();
                }
            } else {
                break;
            }
        }
        return Unit.f62964a;
    }

    @Override // Pj.w
    public final boolean J() {
        return t(f15499b.get(this), false);
    }

    public final boolean K(Object obj, E e10) {
        if (obj instanceof Yj.f) {
            return ((Yj.f) obj).d(this, e10);
        }
        if (obj instanceof u) {
            kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            return g.a(((u) obj).f15559a, new l(e10), null);
        }
        if (!(obj instanceof a)) {
            if (obj instanceof InterfaceC1705j) {
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
                return g.a((InterfaceC1705j) obj, e10, null);
            }
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
        kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
        a aVar = (a) obj;
        C1709l<? super Boolean> c1709l = aVar.f15510b;
        kotlin.jvm.internal.l.d(c1709l);
        aVar.f15510b = null;
        aVar.f15509a = e10;
        Boolean bool = Boolean.TRUE;
        c.this.getClass();
        return g.a(c1709l, bool, null);
    }

    public final boolean L(Object obj, m<E> mVar, int i10) {
        Yj.h hVar;
        if (obj instanceof InterfaceC1705j) {
            kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return g.a((InterfaceC1705j) obj, Unit.f62964a, null);
        }
        if (!(obj instanceof Yj.f)) {
            if (obj instanceof b) {
                ((b) obj).getClass();
                g.a(null, Boolean.TRUE, null);
                throw null;
            }
            throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
        }
        kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
        int iJ = ((Yj.d) obj).j(this, Unit.f62964a);
        if (iJ == 0) {
            hVar = Yj.h.SUCCESSFUL;
        } else if (iJ == 1) {
            hVar = Yj.h.REREGISTER;
        } else if (iJ == 2) {
            hVar = Yj.h.CANCELLED;
        } else {
            if (iJ != 3) {
                throw new IllegalStateException(("Unexpected internal result: " + iJ).toString());
            }
            hVar = Yj.h.ALREADY_SELECTED;
        }
        if (hVar == Yj.h.REREGISTER) {
            mVar.n(i10, null);
        }
        return hVar == Yj.h.SUCCESSFUL;
    }

    public final Object M(m<E> mVar, int i10, long j10, Object obj) {
        Object objL = mVar.l(i10);
        AtomicReferenceArray atomicReferenceArray = mVar.f15549f;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f15499b;
        if (objL == null) {
            if (j10 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return g.f15535n;
                }
                if (mVar.k(objL, i10, obj)) {
                    l();
                    return g.f15534m;
                }
            }
        } else if (objL == g.f15526d && mVar.k(objL, i10, g.f15531i)) {
            l();
            Object obj2 = atomicReferenceArray.get(i10 * 2);
            mVar.n(i10, null);
            return obj2;
        }
        while (true) {
            Object objL2 = mVar.l(i10);
            if (objL2 == null || objL2 == g.f15527e) {
                if (j10 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (mVar.k(objL2, i10, g.f15530h)) {
                        l();
                        return g.f15536o;
                    }
                } else {
                    if (obj == null) {
                        return g.f15535n;
                    }
                    if (mVar.k(objL2, i10, obj)) {
                        l();
                        return g.f15534m;
                    }
                }
            } else if (objL2 != g.f15526d) {
                y yVar = g.f15532j;
                if (objL2 == yVar) {
                    return g.f15536o;
                }
                if (objL2 == g.f15530h) {
                    return g.f15536o;
                }
                if (objL2 == g.l) {
                    l();
                    return g.f15536o;
                }
                if (objL2 != g.f15529g && mVar.k(objL2, i10, g.f15528f)) {
                    boolean z10 = objL2 instanceof x;
                    if (z10) {
                        objL2 = ((x) objL2).f15560a;
                    }
                    if (L(objL2, mVar, i10)) {
                        mVar.o(i10, g.f15531i);
                        l();
                        Object obj3 = atomicReferenceArray.get(i10 * 2);
                        mVar.n(i10, null);
                        return obj3;
                    }
                    mVar.o(i10, yVar);
                    mVar.i();
                    if (z10) {
                        l();
                    }
                    return g.f15536o;
                }
            } else if (mVar.k(objL2, i10, g.f15531i)) {
                l();
                Object obj4 = atomicReferenceArray.get(i10 * 2);
                mVar.n(i10, null);
                return obj4;
            }
        }
    }

    public final int N(m<E> mVar, int i10, E e10, long j10, Object obj, boolean z10) {
        while (true) {
            Object objL = mVar.l(i10);
            if (objL == null) {
                if (!g(j10) || z10) {
                    if (z10) {
                        if (mVar.k(null, i10, g.f15532j)) {
                            mVar.i();
                            return 4;
                        }
                    } else {
                        if (obj == null) {
                            return 3;
                        }
                        if (mVar.k(null, i10, obj)) {
                            return 2;
                        }
                    }
                } else if (mVar.k(null, i10, g.f15526d)) {
                    break;
                }
            } else {
                if (objL != g.f15527e) {
                    y yVar = g.f15533k;
                    if (objL == yVar) {
                        mVar.n(i10, null);
                        return 5;
                    }
                    if (objL == g.f15530h) {
                        mVar.n(i10, null);
                        return 5;
                    }
                    if (objL == g.l) {
                        mVar.n(i10, null);
                        J();
                        return 4;
                    }
                    mVar.n(i10, null);
                    if (objL instanceof x) {
                        objL = ((x) objL).f15560a;
                    }
                    if (K(objL, e10)) {
                        mVar.o(i10, g.f15531i);
                        return 0;
                    }
                    if (mVar.f15549f.getAndSet((i10 * 2) + 1, yVar) != yVar) {
                        mVar.m(i10, true);
                    }
                    return 5;
                }
                if (mVar.k(objL, i10, g.f15526d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void O(long j10) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        c<E> cVar = this;
        if (cVar.w()) {
            return;
        }
        while (true) {
            atomicLongFieldUpdater = f15501d;
            if (atomicLongFieldUpdater.get(cVar) > j10) {
                break;
            } else {
                cVar = this;
            }
        }
        int i10 = g.f15525c;
        int i11 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f15502e;
            if (i11 < i10) {
                long j11 = atomicLongFieldUpdater.get(cVar);
                if (j11 == (4611686018427387903L & atomicLongFieldUpdater2.get(cVar)) && j11 == atomicLongFieldUpdater.get(cVar)) {
                    return;
                } else {
                    i11++;
                }
            } else {
                while (true) {
                    long j12 = atomicLongFieldUpdater2.get(cVar);
                    if (atomicLongFieldUpdater2.compareAndSet(cVar, j12, (j12 & 4611686018427387903L) + 4611686018427387904L)) {
                        break;
                    } else {
                        cVar = this;
                    }
                }
                while (true) {
                    long j13 = atomicLongFieldUpdater.get(cVar);
                    long j14 = atomicLongFieldUpdater2.get(cVar);
                    long j15 = j14 & 4611686018427387903L;
                    boolean z10 = (j14 & 4611686018427387904L) != 0;
                    if (j13 == j15 && j13 == atomicLongFieldUpdater.get(cVar)) {
                        break;
                    }
                    if (!z10) {
                        atomicLongFieldUpdater2.compareAndSet(this, j14, 4611686018427387904L + j15);
                    }
                    cVar = this;
                }
                while (true) {
                    long j16 = atomicLongFieldUpdater2.get(cVar);
                    if (atomicLongFieldUpdater2.compareAndSet(cVar, j16, j16 & 4611686018427387903L)) {
                        return;
                    } else {
                        cVar = this;
                    }
                }
            }
        }
    }

    @Override // Pj.v
    public final void a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        h(cancellationException, true);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0066  */
    /* JADX WARN: Code duplicated, block: B:24:0x0069  */
    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:28:0x006f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0072  */
    /* JADX WARN: Code duplicated, block: B:33:0x0076  */
    /* JADX WARN: Code duplicated, block: B:37:0x0086  */
    /* JADX WARN: Code duplicated, block: B:43:0x009d  */
    /* JADX WARN: Code duplicated, block: B:45:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x009b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x007c A[SYNTHETIC] */
    @Override // Pj.w
    public Object e(E e10) {
        int iF;
        W0 w10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f15499b;
        long j10 = atomicLongFieldUpdater.get(this);
        boolean z10 = false;
        long j11 = 1152921504606846975L;
        boolean z11 = t(j10, false) ? false : !g(j10 & 1152921504606846975L);
        l.b bVar = l.f15545b;
        if (z11) {
            return bVar;
        }
        Object obj = g.f15532j;
        m mVar = (m) f15503f.get(this);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j12 = andIncrement & j11;
            boolean zT = t(andIncrement, z10);
            int i10 = g.f15524b;
            long j13 = i10;
            long j14 = j12 / j13;
            int i11 = (int) (j12 % j13);
            if (mVar.f22962c == j14) {
                iF = f(this, mVar, i11, e10, j12, obj, zT);
                if (iF != 0) {
                    mVar.b();
                    return Unit.f62964a;
                }
                if (iF != 1) {
                    return Unit.f62964a;
                }
                if (iF != 2) {
                    if (zT) {
                        mVar.i();
                        return new l.a(p());
                    }
                    if (obj instanceof W0) {
                        w10 = (W0) obj;
                    } else {
                        w10 = null;
                    }
                    if (w10 != null) {
                        w10.c(mVar, i11 + i10);
                    }
                    mVar.i();
                    return bVar;
                }
                if (iF != 3) {
                    throw new IllegalStateException("unexpected");
                }
                if (iF != 4) {
                    if (j12 < f15500c.get(this)) {
                        mVar.b();
                    }
                    return new l.a(p());
                }
                if (iF == 5) {
                    mVar.b();
                }
                z10 = false;
            } else {
                m mVarB = b(this, j14, mVar);
                if (mVarB != null) {
                    mVar = mVarB;
                    iF = f(this, mVar, i11, e10, j12, obj, zT);
                    if (iF != 0) {
                        mVar.b();
                        return Unit.f62964a;
                    }
                    if (iF != 1) {
                        return Unit.f62964a;
                    }
                    if (iF != 2) {
                        if (zT) {
                            mVar.i();
                            return new l.a(p());
                        }
                        if (obj instanceof W0) {
                            w10 = (W0) obj;
                        } else {
                            w10 = null;
                        }
                        if (w10 != null) {
                            w10.c(mVar, i11 + i10);
                        }
                        mVar.i();
                        return bVar;
                    }
                    if (iF != 3) {
                        throw new IllegalStateException("unexpected");
                    }
                    if (iF != 4) {
                        if (j12 < f15500c.get(this)) {
                            mVar.b();
                        }
                        return new l.a(p());
                    }
                    if (iF == 5) {
                        mVar.b();
                    }
                    z10 = false;
                } else {
                    if (zT) {
                        return new l.a(p());
                    }
                    z10 = false;
                }
            }
            j11 = 1152921504606846975L;
        }
    }

    public final boolean g(long j10) {
        return j10 < f15501d.get(this) || j10 < f15500c.get(this) + ((long) this.f15508a);
    }

    public final boolean h(Throwable th2, boolean z10) {
        c<E> cVar;
        boolean z11;
        long j10;
        long j11;
        long j12;
        Object obj;
        long j13;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f15499b;
        if (!z10) {
            cVar = this;
            break;
        }
        while (true) {
            long j14 = atomicLongFieldUpdater.get(this);
            if (((int) (j14 >> 60)) != 0) {
                cVar = this;
                break;
            }
            m<Object> mVar = g.f15523a;
            cVar = this;
            if (atomicLongFieldUpdater.compareAndSet(cVar, j14, (j14 & 1152921504606846975L) + (((long) 1) << 60))) {
                break;
            }
            this = cVar;
        }
        y yVar = g.f15540s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15506j;
            if (atomicReferenceFieldUpdater.compareAndSet(cVar, yVar, th2)) {
                z11 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(cVar) != yVar) {
                z11 = false;
                break;
            }
        }
        if (z10) {
            do {
                j13 = atomicLongFieldUpdater.get(cVar);
            } while (!atomicLongFieldUpdater.compareAndSet(cVar, j13, (((long) 3) << 60) + (j13 & 1152921504606846975L)));
        } else {
            do {
                j10 = atomicLongFieldUpdater.get(cVar);
                int i10 = (int) (j10 >> 60);
                if (i10 == 0) {
                    j11 = j10 & 1152921504606846975L;
                    j12 = 2;
                } else {
                    if (i10 != 1) {
                        break;
                    }
                    j11 = j10 & 1152921504606846975L;
                    j12 = 3;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(cVar, j10, (j12 << 60) + j11));
        }
        cVar.J();
        if (z11) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f15507k;
                obj = atomicReferenceFieldUpdater2.get(cVar);
                y yVar2 = obj == null ? g.f15538q : g.f15539r;
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(cVar, obj, yVar2)) {
                        break loop3;
                    }
                } while (atomicReferenceFieldUpdater2.get(cVar) == obj);
            }
            if (obj != null) {
                J.d(1, obj);
                ((p308oi.l) obj).invoke(cVar.n());
                return z11;
            }
        }
        return z11;
    }

    public final m<E> i(long j10) {
        Object objA;
        long j11;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj = f15505h.get(this);
        m mVar = (m) f15503f.get(this);
        if (mVar.f22962c > ((m) obj).f22962c) {
            obj = mVar;
        }
        m mVar2 = (m) f15504g.get(this);
        if (mVar2.f22962c > ((m) obj).f22962c) {
            obj = mVar2;
        }
        AbstractC2504c abstractC2504c = (AbstractC2504c) obj;
        loop0: while (true) {
            abstractC2504c.getClass();
            Object obj2 = AbstractC2504c.f22921a.get(abstractC2504c);
            y yVar = C2503b.f22920a;
            objA = null;
            if (obj2 == yVar) {
                break;
            }
            AbstractC2504c abstractC2504c2 = (AbstractC2504c) obj2;
            if (abstractC2504c2 == null) {
                do {
                    atomicReferenceFieldUpdater = AbstractC2504c.f22921a;
                    if (atomicReferenceFieldUpdater.compareAndSet(abstractC2504c, null, yVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(abstractC2504c) == null);
            } else {
                abstractC2504c = abstractC2504c2;
            }
        }
        m<E> mVar3 = (m) abstractC2504c;
        if (v()) {
            m<E> mVar4 = mVar3;
            loop2: while (true) {
                int i10 = g.f15524b - 1;
                while (true) {
                    if (-1 < i10) {
                        j11 = (mVar4.f22962c * ((long) g.f15524b)) + ((long) i10);
                        if (j11 >= f15500c.get(this)) {
                            while (true) {
                                Object objL = mVar4.l(i10);
                                if (objL != null && objL != g.f15527e) {
                                    if (objL != g.f15526d) {
                                        break;
                                    }
                                    break loop2;
                                }
                                if (mVar4.k(objL, i10, g.l)) {
                                    mVar4.i();
                                    break;
                                }
                            }
                            i10--;
                        }
                    } else {
                        mVar4 = (m) ((AbstractC2504c) AbstractC2504c.f22922b.get(mVar4));
                        if (mVar4 == null) {
                        }
                    }
                    j11 = -1;
                    break;
                }
            }
            if (j11 != -1) {
                k(j11);
            }
        }
        loop5: for (m<E> mVar5 = mVar3; mVar5 != null; mVar5 = (m) ((AbstractC2504c) AbstractC2504c.f22922b.get(mVar5))) {
            for (int i11 = g.f15524b - 1; -1 < i11; i11--) {
                if ((mVar5.f22962c * ((long) g.f15524b)) + ((long) i11) < j10) {
                    break loop5;
                }
                while (true) {
                    Object objL2 = mVar5.l(i11);
                    if (objL2 != null && objL2 != g.f15527e) {
                        if (!(objL2 instanceof x)) {
                            if (!(objL2 instanceof W0)) {
                                break;
                            }
                            if (mVar5.k(objL2, i11, g.l)) {
                                objA = Uj.i.a(objA, objL2);
                                mVar5.m(i11, true);
                                break;
                            }
                        } else {
                            if (mVar5.k(objL2, i11, g.l)) {
                                objA = Uj.i.a(objA, ((x) objL2).f15560a);
                                mVar5.m(i11, true);
                                break;
                            }
                        }
                    } else {
                        if (mVar5.k(objL2, i11, g.l)) {
                            mVar5.i();
                            break;
                        }
                    }
                }
            }
        }
        if (objA != null) {
            if (!(objA instanceof ArrayList)) {
                G((W0) objA, true);
                return mVar3;
            }
            ArrayList arrayList = (ArrayList) objA;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                G((W0) arrayList.get(size), true);
            }
        }
        return mVar3;
    }

    @Override // Pj.v
    public final j<E> iterator() {
        return new a();
    }

    public final void k(long j10) {
        m<E> mVar = (m) f15504g.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f15500c;
            long j11 = atomicLongFieldUpdater.get(this);
            if (j10 < Math.max(((long) this.f15508a) + j11, f15501d.get(this))) {
                return;
            }
            this = this;
            if (atomicLongFieldUpdater.compareAndSet(this, j11, 1 + j11)) {
                long j12 = g.f15524b;
                long j13 = j11 / j12;
                int i10 = (int) (j11 % j12);
                if (mVar.f22962c != j13) {
                    m<E> mVarM = this.m(j13, mVar);
                    if (mVarM != null) {
                        mVar = mVarM;
                    }
                }
                m<E> mVar2 = mVar;
                if (this.M(mVar2, i10, j11, null) != g.f15536o || j11 < this.q()) {
                    mVar2.b();
                }
                mVar = mVar2;
            }
        }
    }

    public final void l() {
        Object objA;
        if (w()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15505h;
        m<E> mVar = (m) atomicReferenceFieldUpdater.get(this);
        while (true) {
            long andIncrement = f15501d.getAndIncrement(this);
            long j10 = andIncrement / ((long) g.f15524b);
            if (q() <= andIncrement) {
                if (mVar.f22962c < j10 && mVar.c() != 0) {
                    x(j10, mVar);
                }
                r(this);
                return;
            }
            if (mVar.f22962c != j10) {
                Pj.f fVar = Pj.f.f15522a;
                while (true) {
                    objA = C2503b.a(mVar, j10, fVar);
                    if (!Uj.w.c(objA)) {
                        Uj.v vVarA = Uj.w.a(objA);
                        while (true) {
                            Uj.v vVar = (Uj.v) atomicReferenceFieldUpdater.get(this);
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
                m<E> mVar2 = null;
                if (Uj.w.c(objA)) {
                    J();
                    x(j10, mVar);
                    r(this);
                } else {
                    m<E> mVar3 = (m) Uj.w.a(objA);
                    long j11 = mVar3.f22962c;
                    if (j11 > j10) {
                        long j12 = j11 * ((long) g.f15524b);
                        if (f15501d.compareAndSet(this, 1 + andIncrement, j12)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = f15502e;
                            if ((atomicLongFieldUpdater.addAndGet(this, j12 - andIncrement) & 4611686018427387904L) != 0) {
                                while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
                                }
                            }
                        } else {
                            r(this);
                        }
                    } else {
                        mVar2 = mVar3;
                    }
                }
                if (mVar2 == null) {
                    continue;
                } else {
                    mVar = mVar2;
                }
            }
            int i10 = (int) (andIncrement % ((long) g.f15524b));
            Object objL = mVar.l(i10);
            boolean z10 = objL instanceof W0;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f15500c;
            if (!z10 || andIncrement < atomicLongFieldUpdater2.get(this) || !mVar.k(objL, i10, g.f15529g)) {
                while (true) {
                    Object objL2 = mVar.l(i10);
                    if (objL2 instanceof W0) {
                        if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                            if (mVar.k(objL2, i10, new x((W0) objL2))) {
                                r(this);
                                return;
                            }
                        } else if (mVar.k(objL2, i10, g.f15529g)) {
                            if (!L(objL2, mVar, i10)) {
                                mVar.o(i10, g.f15532j);
                                mVar.i();
                                break;
                            } else {
                                mVar.o(i10, g.f15526d);
                                r(this);
                                return;
                            }
                        }
                    } else {
                        if (objL2 == g.f15532j) {
                            break;
                        }
                        if (objL2 == null) {
                            if (mVar.k(objL2, i10, g.f15527e)) {
                                r(this);
                                return;
                            }
                        } else if (objL2 == g.f15526d || objL2 == g.f15530h || objL2 == g.f15531i || objL2 == g.f15533k || objL2 == g.l) {
                            r(this);
                            return;
                        } else if (objL2 != g.f15528f) {
                            throw new IllegalStateException(("Unexpected cell state: " + objL2).toString());
                        }
                    }
                }
                r(this);
            } else if (L(objL, mVar, i10)) {
                mVar.o(i10, g.f15526d);
                r(this);
                return;
            } else {
                mVar.o(i10, g.f15532j);
                mVar.i();
                r(this);
            }
        }
    }

    public final m<E> m(long j10, m<E> mVar) {
        Object objA;
        c<E> cVar;
        m<Object> mVar2 = g.f15523a;
        Pj.f fVar = Pj.f.f15522a;
        loop0: while (true) {
            objA = C2503b.a(mVar, j10, fVar);
            if (!Uj.w.c(objA)) {
                Uj.v vVarA = Uj.w.a(objA);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15504g;
                    Uj.v vVar = (Uj.v) atomicReferenceFieldUpdater.get(this);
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
        if (Uj.w.c(objA)) {
            J();
            if (mVar.f22962c * ((long) g.f15524b) < q()) {
                mVar.b();
                return null;
            }
        } else {
            m<E> mVar3 = (m) Uj.w.a(objA);
            boolean zW = w();
            long j11 = mVar3.f22962c;
            if (!zW && j10 <= f15501d.get(this) / ((long) g.f15524b)) {
                loop3: while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f15505h;
                    Uj.v vVar2 = (Uj.v) atomicReferenceFieldUpdater2.get(this);
                    if (vVar2.f22962c >= j11 || !mVar3.j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater2.compareAndSet(this, vVar2, mVar3)) {
                            if (!vVar2.f()) {
                                break loop3;
                            }
                            vVar2.e();
                            break loop3;
                        }
                    } while (atomicReferenceFieldUpdater2.get(this) == vVar2);
                    if (mVar3.f()) {
                        mVar3.e();
                    }
                }
            }
            if (j11 <= j10) {
                return mVar3;
            }
            long j12 = j11 * ((long) g.f15524b);
            while (true) {
                AtomicLongFieldUpdater atomicLongFieldUpdater = f15500c;
                long j13 = atomicLongFieldUpdater.get(this);
                if (j13 >= j12) {
                    cVar = this;
                    break;
                }
                cVar = this;
                if (atomicLongFieldUpdater.compareAndSet(cVar, j13, j12)) {
                    break;
                }
                this = cVar;
            }
            if (j11 * ((long) g.f15524b) < cVar.q()) {
                mVar3.b();
            }
        }
        return null;
    }

    public final Throwable n() {
        return (Throwable) f15506j.get(this);
    }

    public final Throwable o() {
        Throwable thN = n();
        return thN == null ? new o("Channel was closed") : thN;
    }

    public final Throwable p() {
        Throwable thN = n();
        return thN == null ? new p("Channel was closed") : thN;
    }

    public final long q() {
        return f15499b.get(this) & 1152921504606846975L;
    }

    @Override // Pj.v
    public final Object s(Rj.n.a aVar) {
        return C(this, aVar);
    }

    public final boolean t(long j10, boolean z10) {
        int i10 = (int) (j10 >> 60);
        if (i10 != 0 && i10 != 1) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f15500c;
            if (i10 == 2) {
                i(1152921504606846975L & j10);
                if (z10) {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15504g;
                        m<E> mVarM = (m) atomicReferenceFieldUpdater.get(this);
                        long j11 = atomicLongFieldUpdater.get(this);
                        if (q() <= j11) {
                            break;
                        }
                        long j12 = g.f15524b;
                        long j13 = j11 / j12;
                        if (mVarM.f22962c != j13 && (mVarM = m(j13, mVarM)) == null) {
                            if (((m) atomicReferenceFieldUpdater.get(this)).f22962c < j13) {
                                break;
                            }
                        } else {
                            mVarM.b();
                            int i11 = (int) (j11 % j12);
                            while (true) {
                                Object objL = mVarM.l(i11);
                                if (objL != null && objL != g.f15527e) {
                                    if (objL != g.f15526d && (objL == g.f15532j || objL == g.l || objL == g.f15531i || objL == g.f15530h || (objL != g.f15529g && (objL == g.f15528f || j11 != atomicLongFieldUpdater.get(this))))) {
                                        break;
                                        break;
                                        break;
                                        break;
                                        break;
                                        break;
                                    }
                                } else if (mVarM.k(objL, i11, g.f15530h)) {
                                    l();
                                    break;
                                }
                            }
                            f15500c.compareAndSet(this, j11, j11 + 1);
                        }
                    }
                }
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException(F9.c.a(i10, "unexpected close status: ").toString());
                }
                m<E> mVarI = i(1152921504606846975L & j10);
                Object objA = null;
                loop0: do {
                    for (int i12 = g.f15524b - 1; -1 < i12; i12--) {
                        long j14 = (mVarI.f22962c * ((long) g.f15524b)) + ((long) i12);
                        while (true) {
                            Object objL2 = mVarI.l(i12);
                            if (objL2 == g.f15531i) {
                                break loop0;
                            }
                            if (objL2 != g.f15526d) {
                                if (objL2 != g.f15527e && objL2 != null) {
                                    if (!(objL2 instanceof W0) && !(objL2 instanceof x)) {
                                        y yVar = g.f15529g;
                                        if (objL2 == yVar || objL2 == g.f15528f) {
                                            break loop0;
                                        }
                                        if (objL2 != yVar) {
                                            break;
                                        }
                                    } else {
                                        if (j14 < atomicLongFieldUpdater.get(this)) {
                                            break loop0;
                                        }
                                        W0 w10 = objL2 instanceof x ? ((x) objL2).f15560a : (W0) objL2;
                                        if (mVarI.k(objL2, i12, g.l)) {
                                            objA = Uj.i.a(objA, w10);
                                            mVarI.n(i12, null);
                                            mVarI.i();
                                            break;
                                        }
                                    }
                                } else {
                                    if (mVarI.k(objL2, i12, g.l)) {
                                        mVarI.i();
                                        break;
                                    }
                                }
                            } else {
                                if (j14 < atomicLongFieldUpdater.get(this)) {
                                    break loop0;
                                }
                                if (mVarI.k(objL2, i12, g.l)) {
                                    mVarI.n(i12, null);
                                    mVarI.i();
                                    break;
                                }
                            }
                        }
                    }
                    mVarI = (m) ((AbstractC2504c) AbstractC2504c.f22922b.get(mVarI));
                } while (mVarI != null);
                if (objA != null) {
                    if (objA instanceof ArrayList) {
                        ArrayList arrayList = (ArrayList) objA;
                        for (int size = arrayList.size() - 1; -1 < size; size--) {
                            G((W0) arrayList.get(size), false);
                        }
                    } else {
                        G((W0) objA, false);
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String string;
        StringBuilder sb2 = new StringBuilder();
        int i10 = (int) (f15499b.get(this) >> 60);
        if (i10 == 2) {
            sb2.append("closed,");
        } else if (i10 == 3) {
            sb2.append("cancelled,");
        }
        sb2.append("capacity=" + this.f15508a + ',');
        sb2.append("data=[");
        int i11 = 0;
        List listT = p042bi.o.t(f15504g.get(this), f15503f.get(this), f15505h.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listT) {
            if (((m) obj) != g.f15523a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j10 = ((m) next).f22962c;
            do {
                Object next2 = it.next();
                long j11 = ((m) next2).f22962c;
                if (j10 > j11) {
                    next = next2;
                    j10 = j11;
                }
            } while (it.hasNext());
        }
        m mVar = (m) next;
        long j12 = f15500c.get(this);
        long jQ = q();
        loop2: while (true) {
            int i12 = g.f15524b;
            for (int i13 = i11; i13 < i12; i13++) {
                long j13 = (mVar.f22962c * ((long) g.f15524b)) + ((long) i13);
                if (j13 >= jQ && j13 >= j12) {
                    break loop2;
                }
                Object objL = mVar.l(i13);
                Object obj2 = mVar.f15549f.get(i13 * 2);
                if (objL instanceof InterfaceC1705j) {
                    string = (j13 >= j12 || j13 < jQ) ? (j13 >= jQ || j13 < j12) ? "cont" : "send" : "receive";
                } else if (objL instanceof Yj.f) {
                    string = (j13 >= j12 || j13 < jQ) ? (j13 >= jQ || j13 < j12) ? "select" : "onSend" : "onReceive";
                } else if (objL instanceof u) {
                    string = "receiveCatching";
                } else if (objL instanceof b) {
                    string = "sendBroadcast";
                } else if (objL instanceof x) {
                    string = "EB(" + objL + ')';
                } else if (kotlin.jvm.internal.l.c(objL, g.f15528f) || kotlin.jvm.internal.l.c(objL, g.f15529g)) {
                    string = "resuming_sender";
                } else {
                    if (objL != null && !objL.equals(g.f15527e) && !objL.equals(g.f15531i) && !objL.equals(g.f15530h) && !objL.equals(g.f15533k) && !objL.equals(g.f15532j) && !objL.equals(g.l)) {
                        string = objL.toString();
                    }
                }
                if (obj2 != null) {
                    sb2.append("(" + string + ',' + obj2 + "),");
                } else {
                    sb2.append(string + ',');
                }
            }
            mVar = (m) mVar.c();
            if (mVar == null) {
                break;
            }
            i11 = 0;
        }
        if (B.p0(sb2) == ',') {
            kotlin.jvm.internal.l.f(sb2.deleteCharAt(sb2.length() - 1), "deleteCharAt(...)");
        }
        sb2.append("]");
        return sb2.toString();
    }

    public final boolean u() {
        return t(f15499b.get(this), true);
    }

    public boolean v() {
        return false;
    }

    public final boolean w() {
        long j10 = f15501d.get(this);
        return j10 == 0 || j10 == Long.MAX_VALUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x(long j10, m<E> mVar) {
        m<E> mVar2;
        m<E> mVar3;
        while (mVar.f22962c < j10 && (mVar3 = (m) mVar.c()) != null) {
            mVar = mVar3;
        }
        while (true) {
            if (!mVar.d() || (mVar2 = (m) mVar.c()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15505h;
                    Uj.v vVar = (Uj.v) atomicReferenceFieldUpdater.get(this);
                    if (vVar.f22962c >= mVar.f22962c) {
                        return;
                    }
                    if (!mVar.j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, vVar, mVar)) {
                            if (vVar.f()) {
                                vVar.e();
                                return;
                            }
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == vVar);
                    if (mVar.f()) {
                        mVar.e();
                    }
                }
            } else {
                mVar = mVar2;
            }
        }
    }

    @Override // Pj.v
    public final Yj.c y() {
        C0162c c0162c = C0162c.f15512a;
        kotlin.jvm.internal.l.e(c0162c, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        J.d(3, c0162c);
        d dVar = d.f15513a;
        kotlin.jvm.internal.l.e(dVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        J.d(3, dVar);
        return new Yj.c(this, c0162c, dVar, null);
    }

    public final Object z(E e10, Continuation<? super Unit> continuation) throws Throwable {
        C1709l c1709l = new C1709l(1, W.c(continuation));
        c1709l.s();
        c1709l.resumeWith(p020ai.r.a(p()));
        Object objR = c1709l.r();
        return objR == p129fi.a.COROUTINE_SUSPENDED ? objR : Unit.f62964a;
    }
}
