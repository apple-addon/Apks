package p334Pj;

import ai.C8541r;
import bi.C10076o;
import com.apple.android.music.library3.C12957W;
import fi.EnumC18475a;
import gi.AbstractC18775c;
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
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p040Bi.C0414e;
import p118F9.C1357c;
import p149Gj.C1709B;
import p195J3.C2519q;
import p292Nj.C4111l;
import p292Nj.InterfaceC4084W0;
import p292Nj.InterfaceC4107j;
import p376Rj.C5499n;
import p436Uj.AbstractC6876c;
import p436Uj.AbstractC6895v;
import p436Uj.C6875b;
import p436Uj.C6882i;
import p436Uj.C6896w;
import p436Uj.C6897x;
import p436Uj.C6898y;
import p516Yj.C8021c;
import p516Yj.C8022d;
import p516Yj.EnumC8026h;
import p516Yj.InterfaceC8024f;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: Pj.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4677c<E> implements InterfaceC4682h<E> {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicLongFieldUpdater f15691b = AtomicLongFieldUpdater.newUpdater(C4677c.class, "sendersAndCloseStatus$volatile");

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ AtomicLongFieldUpdater f15692c = AtomicLongFieldUpdater.newUpdater(C4677c.class, "receivers$volatile");

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicLongFieldUpdater f15693d = AtomicLongFieldUpdater.newUpdater(C4677c.class, "bufferEnd$volatile");

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ AtomicLongFieldUpdater f15694e = AtomicLongFieldUpdater.newUpdater(C4677c.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f15695f = AtomicReferenceFieldUpdater.newUpdater(C4677c.class, Object.class, "sendSegment$volatile");

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f15696g = AtomicReferenceFieldUpdater.newUpdater(C4677c.class, Object.class, "receiveSegment$volatile");

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f15697h = AtomicReferenceFieldUpdater.newUpdater(C4677c.class, Object.class, "bufferEndSegment$volatile");

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f15698j = AtomicReferenceFieldUpdater.newUpdater(C4677c.class, Object.class, "_closeCause$volatile");

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f15699k = AtomicReferenceFieldUpdater.newUpdater(C4677c.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;

    /* JADX INFO: renamed from: a */
    public final int f15700a;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    /* JADX INFO: renamed from: Pj.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements InterfaceC4684j<E>, InterfaceC4084W0 {

        /* JADX INFO: renamed from: a */
        public Object f15701a = C4681g.f15730p;

        /* JADX INFO: renamed from: b */
        public C4111l<? super Boolean> f15702b;

        public a() {
        }

        @Override // p334Pj.InterfaceC4684j
        /* JADX INFO: renamed from: a */
        public final Object mo6969a(AbstractC18775c abstractC18775c) throws Throwable {
            C4687m<E> c4687mM6956m;
            Boolean bool;
            Object obj = this.f15701a;
            boolean z10 = true;
            if (obj == C4681g.f15730p || obj == C4681g.f15726l) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C4677c.f15696g;
                C4677c<E> c4677c = C4677c.this;
                C4687m<E> c4687m = (C4687m) atomicReferenceFieldUpdater.get(c4677c);
                while (!c4677c.m6963u()) {
                    long andIncrement = C4677c.f15692c.getAndIncrement(c4677c);
                    long j10 = C4681g.f15716b;
                    long j11 = andIncrement / j10;
                    int i10 = (int) (andIncrement % j10);
                    if (c4687m.f23254c != j11) {
                        c4687mM6956m = c4677c.m6956m(j11, c4687m);
                        if (c4687mM6956m == null) {
                            continue;
                        }
                    } else {
                        c4687mM6956m = c4687m;
                    }
                    Object objM6946M = c4677c.m6946M(c4687mM6956m, i10, andIncrement, null);
                    C6898y c6898y = C4681g.f15727m;
                    if (objM6946M == c6898y) {
                        throw new IllegalStateException("unreachable");
                    }
                    C6898y c6898y2 = C4681g.f15729o;
                    if (objM6946M == c6898y2) {
                        if (andIncrement < c4677c.m6960q()) {
                            c4687mM6956m.m9245b();
                        }
                        c4687m = c4687mM6956m;
                    } else {
                        if (objM6946M == C4681g.f15728n) {
                            C4677c<E> c4677c2 = C4677c.this;
                            C4111l<? super Boolean> c4111lM738g = C0414e.m738g(C12957W.m16698c(abstractC18775c));
                            try {
                                this.f15702b = c4111lM738g;
                                Object objM6946M2 = c4677c2.m6946M(c4687mM6956m, i10, andIncrement, this);
                                if (objM6946M2 != c6898y) {
                                    if (objM6946M2 == c6898y2) {
                                        if (andIncrement < c4677c2.m6960q()) {
                                            c4687mM6956m.m9245b();
                                        }
                                        C4687m<E> c4687m2 = (C4687m) C4677c.f15696g.get(c4677c2);
                                        while (true) {
                                            if (c4677c2.m6963u()) {
                                                C4111l<? super Boolean> c4111l = this.f15702b;
                                                C19981l.m26522d(c4111l);
                                                this.f15702b = null;
                                                this.f15701a = C4681g.f15726l;
                                                Throwable thM6957n = c4677c.m6957n();
                                                if (thM6957n != null) {
                                                    c4111l.resumeWith(C8541r.m11033a(thM6957n));
                                                    break;
                                                }
                                                c4111l.resumeWith(Boolean.FALSE);
                                                break;
                                            }
                                            long andIncrement2 = C4677c.f15692c.getAndIncrement(c4677c2);
                                            long j12 = C4681g.f15716b;
                                            long j13 = andIncrement2 / j12;
                                            int i11 = (int) (andIncrement2 % j12);
                                            if (c4687m2.f23254c != j13) {
                                                C4687m<E> c4687mM6956m2 = c4677c2.m6956m(j13, c4687m2);
                                                if (c4687mM6956m2 != null) {
                                                    c4687m2 = c4687mM6956m2;
                                                }
                                            }
                                            Object objM6946M3 = c4677c2.m6946M(c4687m2, i11, andIncrement2, this);
                                            if (objM6946M3 == C4681g.f15727m) {
                                                mo6199c(c4687m2, i11);
                                                break;
                                            }
                                            if (objM6946M3 == C4681g.f15729o) {
                                                if (andIncrement2 < c4677c2.m6960q()) {
                                                    c4687m2.m9245b();
                                                }
                                            } else {
                                                if (objM6946M3 == C4681g.f15728n) {
                                                    throw new IllegalStateException("unexpected");
                                                }
                                                c4687m2.m9245b();
                                                this.f15701a = objM6946M3;
                                                this.f15702b = null;
                                                bool = Boolean.TRUE;
                                            }
                                        }
                                    } else {
                                        c4687mM6956m.m9245b();
                                        this.f15701a = objM6946M2;
                                        this.f15702b = null;
                                        bool = Boolean.TRUE;
                                    }
                                    c4111lM738g.mo6226E(bool, null);
                                    break;
                                }
                                mo6199c(c4687mM6956m, i10);
                                Object objM6244r = c4111lM738g.m6244r();
                                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                                return objM6244r;
                            } catch (Throwable th2) {
                                c4111lM738g.m6234A();
                                throw th2;
                            }
                        }
                        c4687mM6956m.m9245b();
                        this.f15701a = objM6946M;
                    }
                }
                this.f15701a = C4681g.f15726l;
                Throwable thM6957n2 = c4677c.m6957n();
                if (thM6957n2 != null) {
                    int i12 = C6897x.f23255a;
                    throw thM6957n2;
                }
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }

        @Override // p292Nj.InterfaceC4084W0
        /* JADX INFO: renamed from: c */
        public final void mo6199c(AbstractC6895v<?> abstractC6895v, int i10) {
            C4111l<? super Boolean> c4111l = this.f15702b;
            if (c4111l != null) {
                c4111l.mo6199c(abstractC6895v, i10);
            }
        }

        @Override // p334Pj.InterfaceC4684j
        public final E next() throws Throwable {
            E e10 = (E) this.f15701a;
            C6898y c6898y = C4681g.f15730p;
            if (e10 == c6898y) {
                throw new IllegalStateException("`hasNext()` has not been invoked");
            }
            this.f15701a = c6898y;
            if (e10 != C4681g.f15726l) {
                return e10;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater = C4677c.f15691b;
            Throwable thM6958o = C4677c.this.m6958o();
            int i10 = C6897x.f23255a;
            throw thM6958o;
        }
    }

    /* JADX INFO: renamed from: Pj.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC4084W0 {
        @Override // p292Nj.InterfaceC4084W0
        /* JADX INFO: renamed from: c */
        public final void mo6199c(AbstractC6895v<?> abstractC6895v, int i10) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: Pj.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c extends C19980k implements InterfaceC21238q<C4677c<?>, InterfaceC8024f<?>, Object, Unit> {

        /* JADX INFO: renamed from: a */
        public static final c f15704a = new c(3, C4677c.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(C4677c<?> c4677c, InterfaceC8024f<?> interfaceC8024f, Object obj) {
            C4677c.m6932d(c4677c, interfaceC8024f);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Pj.c$d */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d extends C19980k implements InterfaceC21238q<C4677c<?>, Object, Object, Object> {

        /* JADX INFO: renamed from: a */
        public static final d f15705a = new d(3, C4677c.class, "processResultSelectReceive", "processResultSelectReceive(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(C4677c<?> c4677c, Object obj, Object obj2) throws Throwable {
            C4677c<?> c4677c2 = c4677c;
            AtomicLongFieldUpdater atomicLongFieldUpdater = C4677c.f15691b;
            c4677c2.getClass();
            if (obj2 != C4681g.f15726l) {
                return obj2;
            }
            throw c4677c2.m6958o();
        }
    }

    /* JADX INFO: renamed from: Pj.c$e */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class e extends C19980k implements InterfaceC21238q<C4677c<?>, InterfaceC8024f<?>, Object, Unit> {

        /* JADX INFO: renamed from: a */
        public static final e f15706a = new e(3, C4677c.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(C4677c<?> c4677c, InterfaceC8024f<?> interfaceC8024f, Object obj) {
            C4677c.m6932d(c4677c, interfaceC8024f);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Pj.c$f */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class f extends C19980k implements InterfaceC21238q<C4677c<?>, Object, Object, Object> {

        /* JADX INFO: renamed from: a */
        public static final f f15707a = new f(3, C4677c.class, "processResultSelectReceiveCatching", "processResultSelectReceiveCatching(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(C4677c<?> c4677c, Object obj, Object obj2) {
            C4677c<?> c4677c2 = c4677c;
            AtomicLongFieldUpdater atomicLongFieldUpdater = C4677c.f15691b;
            c4677c2.getClass();
            if (obj2 == C4681g.f15726l) {
                obj2 = new C4686l.a(c4677c2.m6957n());
            }
            return new C4686l(obj2);
        }
    }

    public C4677c(int i10) {
        this.f15700a = i10;
        if (i10 < 0) {
            throw new IllegalArgumentException(C2519q.m4021d(i10, "Invalid channel capacity: ", ", should be >=0").toString());
        }
        C4687m<Object> c4687m = C4681g.f15715a;
        this.bufferEnd$volatile = i10 != 0 ? i10 != Integer.MAX_VALUE ? i10 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = f15693d.get(this);
        C4687m<Object> c4687m2 = new C4687m<>(0L, null, this, 3);
        this.sendSegment$volatile = c4687m2;
        this.receiveSegment$volatile = c4687m2;
        if (m6965w()) {
            c4687m2 = C4681g.f15715a;
            C19981l.m26523e(c4687m2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = c4687m2;
        this._closeCause$volatile = C4681g.f15733s;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: C */
    public static Object m6929C(C4677c c4677c, AbstractC18775c abstractC18775c) throws Throwable {
        C4678d c4678d;
        C4687m<E> c4687m;
        if (abstractC18775c instanceof C4678d) {
            c4678d = (C4678d) abstractC18775c;
            int i10 = c4678d.f15710c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4678d.f15710c = i10 - Integer.MIN_VALUE;
            } else {
                c4678d = new C4678d(c4677c, abstractC18775c);
            }
        } else {
            c4678d = new C4678d(c4677c, abstractC18775c);
        }
        C4678d c4678d2 = c4678d;
        Object obj = c4678d2.f15708a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4678d2.f15710c;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return ((C4686l) obj).f15739a;
        }
        C8541r.m11034b(obj);
        C4687m<E> c4687m2 = (C4687m) f15696g.get(c4677c);
        while (!c4677c.m6963u()) {
            long andIncrement = f15692c.getAndIncrement(c4677c);
            long j10 = C4681g.f15716b;
            long j11 = andIncrement / j10;
            int i12 = (int) (andIncrement % j10);
            if (c4687m2.f23254c != j11) {
                C4687m<E> c4687mM6956m = c4677c.m6956m(j11, c4687m2);
                if (c4687mM6956m == null) {
                    continue;
                } else {
                    c4687m = c4687mM6956m;
                }
            } else {
                c4687m = c4687m2;
            }
            C4677c c4677c2 = c4677c;
            Object objM6946M = c4677c2.m6946M(c4687m, i12, andIncrement, null);
            if (objM6946M == C4681g.f15727m) {
                throw new IllegalStateException("unexpected");
            }
            if (objM6946M != C4681g.f15729o) {
                if (objM6946M != C4681g.f15728n) {
                    c4687m.m9245b();
                    return objM6946M;
                }
                c4678d2.f15710c = 1;
                Object objM6938E = c4677c2.m6938E(c4687m, i12, andIncrement, c4678d2);
                return objM6938E == enumC18475a ? enumC18475a : objM6938E;
            }
            if (andIncrement < c4677c2.m6960q()) {
                c4687m.m9245b();
            }
            c4677c = c4677c2;
            c4687m2 = c4687m;
        }
        return new C4686l.a(c4677c.m6957n());
    }

    /* JADX INFO: renamed from: b */
    public static final C4687m m6930b(C4677c c4677c, long j10, C4687m c4687m) {
        Object objM9244a;
        C4677c c4677c2;
        c4677c.getClass();
        C4687m<Object> c4687m2 = C4681g.f15715a;
        C4680f c4680f = C4680f.f15714a;
        loop0: while (true) {
            objM9244a = C6875b.m9244a(c4687m, j10, c4680f);
            if (!C6896w.m9276c(objM9244a)) {
                AbstractC6895v abstractC6895vM9274a = C6896w.m9274a(objM9244a);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15695f;
                    AbstractC6895v abstractC6895v = (AbstractC6895v) atomicReferenceFieldUpdater.get(c4677c);
                    if (abstractC6895v.f23254c >= abstractC6895vM9274a.f23254c) {
                        break loop0;
                    }
                    if (!abstractC6895vM9274a.m9273j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(c4677c, abstractC6895v, abstractC6895vM9274a)) {
                            if (!abstractC6895v.m9271f()) {
                                break loop0;
                            }
                            abstractC6895v.m9248e();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(c4677c) == abstractC6895v);
                    if (abstractC6895vM9274a.m9271f()) {
                        abstractC6895vM9274a.m9248e();
                    }
                }
            } else {
                break;
            }
        }
        boolean zM9276c = C6896w.m9276c(objM9244a);
        AtomicLongFieldUpdater atomicLongFieldUpdater = f15692c;
        if (zM9276c) {
            c4677c.mo6943J();
            if (c4687m.f23254c * ((long) C4681g.f15716b) < atomicLongFieldUpdater.get(c4677c)) {
                c4687m.m9245b();
                return null;
            }
        } else {
            C4687m c4687m3 = (C4687m) C6896w.m9274a(objM9244a);
            long j11 = c4687m3.f23254c;
            if (j11 <= j10) {
                return c4687m3;
            }
            long j12 = ((long) C4681g.f15716b) * j11;
            while (true) {
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = f15691b;
                long j13 = atomicLongFieldUpdater2.get(c4677c);
                long j14 = 1152921504606846975L & j13;
                if (j14 >= j12) {
                    c4677c2 = c4677c;
                    break;
                }
                c4677c2 = c4677c;
                if (atomicLongFieldUpdater2.compareAndSet(c4677c2, j13, j14 + (((long) ((int) (j13 >> 60))) << 60))) {
                    break;
                }
                c4677c = c4677c2;
            }
            if (j11 * ((long) C4681g.f15716b) < atomicLongFieldUpdater.get(c4677c2)) {
                c4687m3.m9245b();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final void m6931c(C4677c c4677c, Object obj, C4111l c4111l) {
        c4677c.getClass();
        c4111l.resumeWith(C8541r.m11033a(c4677c.m6959p()));
    }

    /* JADX INFO: renamed from: d */
    public static final void m6932d(C4677c c4677c, InterfaceC8024f interfaceC8024f) {
        C4687m<E> c4687m;
        c4677c.getClass();
        C4687m<E> c4687m2 = (C4687m) f15696g.get(c4677c);
        while (!c4677c.m6963u()) {
            long andIncrement = f15692c.getAndIncrement(c4677c);
            long j10 = C4681g.f15716b;
            long j11 = andIncrement / j10;
            int i10 = (int) (andIncrement % j10);
            if (c4687m2.f23254c != j11) {
                C4687m<E> c4687mM6956m = c4677c.m6956m(j11, c4687m2);
                if (c4687mM6956m == null) {
                    continue;
                } else {
                    c4687m = c4687mM6956m;
                }
            } else {
                c4687m = c4687m2;
            }
            Object objM6946M = c4677c.m6946M(c4687m, i10, andIncrement, interfaceC8024f);
            c4687m2 = c4687m;
            if (objM6946M == C4681g.f15727m) {
                InterfaceC4084W0 interfaceC4084W0 = interfaceC8024f instanceof InterfaceC4084W0 ? (InterfaceC4084W0) interfaceC8024f : null;
                if (interfaceC4084W0 != null) {
                    interfaceC4084W0.mo6199c(c4687m2, i10);
                    return;
                }
                return;
            }
            if (objM6946M != C4681g.f15729o) {
                if (objM6946M == C4681g.f15728n) {
                    throw new IllegalStateException("unexpected");
                }
                c4687m2.m9245b();
                interfaceC8024f.mo10549b(objM6946M);
                return;
            }
            if (andIncrement < c4677c.m6960q()) {
                c4687m2.m9245b();
            }
            c4677c = c4677c;
            interfaceC8024f = interfaceC8024f;
        }
        interfaceC8024f.mo10549b(C4681g.f15726l);
    }

    /* JADX INFO: renamed from: f */
    public static final int m6933f(C4677c c4677c, C4687m c4687m, int i10, Object obj, long j10, Object obj2, boolean z10) {
        c4677c.getClass();
        c4687m.m6979n(i10, obj);
        if (z10) {
            return c4677c.m6947N(c4687m, i10, obj, j10, obj2, z10);
        }
        Object objM6977l = c4687m.m6977l(i10);
        if (objM6977l == null) {
            if (c4677c.m6951g(j10)) {
                if (c4687m.m6976k(null, i10, C4681g.f15718d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (c4687m.m6976k(null, i10, obj2)) {
                    return 2;
                }
            }
        } else if (objM6977l instanceof InterfaceC4084W0) {
            c4687m.m6979n(i10, null);
            if (c4677c.m6944K(objM6977l, obj)) {
                c4687m.m6980o(i10, C4681g.f15723i);
                return 0;
            }
            C6898y c6898y = C4681g.f15725k;
            if (c4687m.f15742f.getAndSet((i10 * 2) + 1, c6898y) == c6898y) {
                return 5;
            }
            c4687m.m6978m(i10, true);
            return 5;
        }
        return c4677c.m6947N(c4687m, i10, obj, j10, obj2, z10);
    }

    /* JADX INFO: renamed from: r */
    public static void m6934r(C4677c c4677c) {
        c4677c.getClass();
        AtomicLongFieldUpdater atomicLongFieldUpdater = f15694e;
        if ((atomicLongFieldUpdater.addAndGet(c4677c, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(c4677c) & 4611686018427387904L) != 0) {
            }
        }
    }

    @Override // p334Pj.InterfaceC4696v
    /* JADX INFO: renamed from: A */
    public final C8021c mo6935A() {
        e eVar = e.f15706a;
        C19981l.m26523e(eVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        C19968J.m26506d(3, eVar);
        f fVar = f.f15707a;
        C19981l.m26523e(fVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        C19968J.m26506d(3, fVar);
        return new C8021c(this, eVar, fVar, null);
    }

    @Override // p334Pj.InterfaceC4696v
    /* JADX INFO: renamed from: B */
    public final Object mo6936B() {
        C4687m<E> c4687m;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f15692c;
        long j10 = atomicLongFieldUpdater.get(this);
        long j11 = f15691b.get(this);
        if (m6962t(j11, true)) {
            return new C4686l.a(m6957n());
        }
        long j12 = j11 & 1152921504606846975L;
        C4686l.b bVar = C4686l.f15738b;
        if (j10 >= j12) {
            return bVar;
        }
        Object obj = C4681g.f15725k;
        C4687m<E> c4687m2 = (C4687m) f15696g.get(this);
        while (!this.m6963u()) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j13 = C4681g.f15716b;
            long j14 = andIncrement / j13;
            int i10 = (int) (andIncrement % j13);
            if (c4687m2.f23254c != j14) {
                C4687m<E> c4687mM6956m = this.m6956m(j14, c4687m2);
                if (c4687mM6956m == null) {
                    continue;
                } else {
                    c4687m = c4687mM6956m;
                }
            } else {
                c4687m = c4687m2;
            }
            C4677c<E> c4677c = this;
            Object objM6946M = c4677c.m6946M(c4687m, i10, andIncrement, obj);
            c4687m2 = c4687m;
            if (objM6946M == C4681g.f15727m) {
                InterfaceC4084W0 interfaceC4084W0 = obj instanceof InterfaceC4084W0 ? (InterfaceC4084W0) obj : null;
                if (interfaceC4084W0 != null) {
                    interfaceC4084W0.mo6199c(c4687m2, i10);
                }
                c4677c.m6948O(andIncrement);
                c4687m2.m9272i();
                return bVar;
            }
            if (objM6946M != C4681g.f15729o) {
                if (objM6946M == C4681g.f15728n) {
                    throw new IllegalStateException("unexpected");
                }
                c4687m2.m9245b();
                return objM6946M;
            }
            if (andIncrement < c4677c.m6960q()) {
                c4687m2.m9245b();
            }
            this = c4677c;
        }
        return new C4686l.a(this.m6957n());
    }

    @Override // p334Pj.InterfaceC4697w
    /* JADX INFO: renamed from: D */
    public final void mo6937D(C4692r.b bVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = f15699k;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, bVar)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            C6898y c6898y = C4681g.f15731q;
            if (obj != c6898y) {
                if (obj == C4681g.f15732r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
            C6898y c6898y2 = C4681g.f15732r;
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, c6898y, c6898y2)) {
                    bVar.invoke(m6957n());
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == c6898y);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: E */
    public final Object m6938E(C4687m c4687m, int i10, long j10, AbstractC18775c abstractC18775c) throws Throwable {
        C4679e c4679e;
        C4686l c4686l;
        C4687m<E> c4687m2;
        if (abstractC18775c instanceof C4679e) {
            c4679e = (C4679e) abstractC18775c;
            int i11 = c4679e.f15713c;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4679e.f15713c = i11 - Integer.MIN_VALUE;
            } else {
                c4679e = new C4679e(this, abstractC18775c);
            }
        } else {
            c4679e = new C4679e(this, abstractC18775c);
        }
        Object objM6244r = c4679e.f15711a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c4679e.f15713c;
        if (i12 == 0) {
            C8541r.m11034b(objM6244r);
            c4679e.f15713c = 1;
            C4111l c4111lM738g = C0414e.m738g(C12957W.m16698c(c4679e));
            try {
                C4695u c4695u = new C4695u(c4111lM738g);
                Object objM6946M = m6946M(c4687m, i10, j10, c4695u);
                if (objM6946M != C4681g.f15727m) {
                    if (objM6946M == C4681g.f15729o) {
                        if (j10 < m6960q()) {
                            c4687m.m9245b();
                        }
                        C4687m<E> c4687m3 = (C4687m) f15696g.get(this);
                        while (true) {
                            if (m6963u()) {
                                c4111lM738g.resumeWith(new C4686l(new C4686l.a(m6957n())));
                                break;
                            }
                            long andIncrement = f15692c.getAndIncrement(this);
                            long j11 = C4681g.f15716b;
                            long j12 = andIncrement / j11;
                            int i13 = (int) (andIncrement % j11);
                            if (c4687m3.f23254c != j12) {
                                C4687m<E> c4687mM6956m = m6956m(j12, c4687m3);
                                if (c4687mM6956m != null) {
                                    c4687m2 = c4687mM6956m;
                                }
                            } else {
                                c4687m2 = c4687m3;
                            }
                            Object objM6946M2 = m6946M(c4687m2, i13, andIncrement, c4695u);
                            C4687m<E> c4687m4 = c4687m2;
                            if (objM6946M2 == C4681g.f15727m) {
                                c4695u.mo6199c(c4687m4, i13);
                                break;
                            }
                            if (objM6946M2 == C4681g.f15729o) {
                                if (andIncrement < m6960q()) {
                                    c4687m4.m9245b();
                                }
                                c4687m3 = c4687m4;
                            } else {
                                if (objM6946M2 == C4681g.f15728n) {
                                    throw new IllegalStateException("unexpected");
                                }
                                c4687m4.m9245b();
                                c4686l = new C4686l(objM6946M2);
                            }
                        }
                    } else {
                        c4687m.m9245b();
                        c4686l = new C4686l(objM6946M);
                    }
                    c4111lM738g.mo6226E(c4686l, null);
                    break;
                }
                c4695u.mo6199c(c4687m, i10);
                objM6244r = c4111lM738g.m6244r();
                EnumC18475a enumC18475a2 = EnumC18475a.COROUTINE_SUSPENDED;
                if (objM6244r == enumC18475a) {
                    return enumC18475a;
                }
            } catch (Throwable th2) {
                c4111lM738g.m6234A();
                throw th2;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM6244r);
        }
        return ((C4686l) objM6244r).f15739a;
    }

    @Override // p334Pj.InterfaceC4696v
    /* JADX INFO: renamed from: F */
    public final Object mo6939F(Continuation<? super E> continuation) throws Throwable {
        C4687m<E> c4687m;
        Throwable th2;
        C4687m<E> c4687m2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15696g;
        C4687m<E> c4687m3 = (C4687m) atomicReferenceFieldUpdater.get(this);
        while (!this.m6963u()) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f15692c;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j10 = C4681g.f15716b;
            long j11 = andIncrement / j10;
            int i10 = (int) (andIncrement % j10);
            if (c4687m3.f23254c != j11) {
                C4687m<E> c4687mM6956m = this.m6956m(j11, c4687m3);
                if (c4687mM6956m == null) {
                    continue;
                } else {
                    c4687m = c4687mM6956m;
                }
            } else {
                c4687m = c4687m3;
            }
            C4677c<E> c4677c = this;
            Object objM6946M = c4677c.m6946M(c4687m, i10, andIncrement, null);
            C6898y c6898y = C4681g.f15727m;
            if (objM6946M == c6898y) {
                throw new IllegalStateException("unexpected");
            }
            C6898y c6898y2 = C4681g.f15729o;
            if (objM6946M == c6898y2) {
                if (andIncrement < c4677c.m6960q()) {
                    c4687m.m9245b();
                }
                this = c4677c;
                c4687m3 = c4687m;
            } else {
                if (objM6946M != C4681g.f15728n) {
                    c4687m.m9245b();
                    return objM6946M;
                }
                C4111l c4111lM738g = C0414e.m738g(C12957W.m16698c(continuation));
                try {
                    Object objM6946M2 = c4677c.m6946M(c4687m, i10, andIncrement, c4111lM738g);
                    if (objM6946M2 != c6898y) {
                        if (objM6946M2 == c6898y2) {
                            if (andIncrement < c4677c.m6960q()) {
                                c4687m.m9245b();
                            }
                            C4687m<E> c4687m4 = (C4687m) atomicReferenceFieldUpdater.get(c4677c);
                            while (true) {
                                if (c4677c.m6963u()) {
                                    c4111lM738g.resumeWith(C8541r.m11033a(c4677c.m6958o()));
                                    break;
                                }
                                C4111l c4111l = c4111lM738g;
                                try {
                                    long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(c4677c);
                                    long j12 = C4681g.f15716b;
                                    long j13 = andIncrement2 / j12;
                                    int i11 = (int) (andIncrement2 % j12);
                                    if (c4687m4.f23254c != j13) {
                                        try {
                                            C4687m<E> c4687mM6956m2 = c4677c.m6956m(j13, c4687m4);
                                            if (c4687mM6956m2 == null) {
                                                c4111lM738g = c4111l;
                                            } else {
                                                c4687m2 = c4687mM6956m2;
                                            }
                                        } catch (Throwable th3) {
                                            th2 = th3;
                                            c4111lM738g = c4111l;
                                            c4111lM738g.m6234A();
                                            throw th2;
                                        }
                                    } else {
                                        c4687m2 = c4687m4;
                                    }
                                    C4677c<E> c4677c2 = c4677c;
                                    objM6946M2 = c4677c2.m6946M(c4687m2, i11, andIncrement2, c4111l);
                                    c4677c = c4677c2;
                                    C4687m<E> c4687m5 = c4687m2;
                                    c4111lM738g = c4111l;
                                    if (objM6946M2 == C4681g.f15727m) {
                                        c4111lM738g.mo6199c(c4687m5, i11);
                                        break;
                                    }
                                    if (objM6946M2 == C4681g.f15729o) {
                                        if (andIncrement2 < c4677c.m6960q()) {
                                            c4687m5.m9245b();
                                        }
                                        c4687m4 = c4687m5;
                                    } else {
                                        if (objM6946M2 == C4681g.f15728n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        c4687m5.m9245b();
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    c4111lM738g = c4111l;
                                    th2 = th;
                                    c4111lM738g.m6234A();
                                    throw th2;
                                }
                            }
                        } else {
                            c4687m.m9245b();
                        }
                        c4111lM738g.mo6226E(objM6946M2, null);
                        break;
                    }
                    c4111lM738g.mo6199c(c4687m, i10);
                    Object objM6244r = c4111lM738g.m6244r();
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    return objM6244r;
                } catch (Throwable th5) {
                    th = th5;
                }
            }
        }
        Throwable thM6958o = this.m6958o();
        int i12 = C6897x.f23255a;
        throw thM6958o;
    }

    /* JADX INFO: renamed from: G */
    public final void m6940G(InterfaceC4084W0 interfaceC4084W0, boolean z10) {
        if (interfaceC4084W0 instanceof b) {
            ((b) interfaceC4084W0).getClass();
            throw null;
        }
        if (interfaceC4084W0 instanceof InterfaceC4107j) {
            ((Continuation) interfaceC4084W0).resumeWith(C8541r.m11033a(z10 ? m6958o() : m6959p()));
            return;
        }
        if (interfaceC4084W0 instanceof C4695u) {
            ((C4695u) interfaceC4084W0).f15753a.resumeWith(new C4686l(new C4686l.a(m6957n())));
            return;
        }
        if (!(interfaceC4084W0 instanceof a)) {
            if (interfaceC4084W0 instanceof InterfaceC8024f) {
                ((InterfaceC8024f) interfaceC4084W0).mo10550d(this, C4681g.f15726l);
                return;
            } else {
                throw new IllegalStateException(("Unexpected waiter: " + interfaceC4084W0).toString());
            }
        }
        a aVar = (a) interfaceC4084W0;
        C4111l<? super Boolean> c4111l = aVar.f15702b;
        C19981l.m26522d(c4111l);
        aVar.f15702b = null;
        aVar.f15701a = C4681g.f15726l;
        Throwable thM6957n = C4677c.this.m6957n();
        if (thM6957n == null) {
            c4111l.resumeWith(Boolean.FALSE);
        } else {
            c4111l.resumeWith(C8541r.m11033a(thM6957n));
        }
    }

    @Override // p334Pj.InterfaceC4697w
    /* JADX INFO: renamed from: H */
    public final boolean mo6941H(Throwable th2) {
        return m6952h(th2, false);
    }

    /* JADX WARN: Code duplicated, block: B:87:0x0158  */
    /* JADX WARN: Code duplicated, block: B:89:0x015c A[RETURN] */
    @Override // p334Pj.InterfaceC4697w
    /* JADX INFO: renamed from: I */
    public Object mo6942I(E e10, Continuation<? super Unit> continuation) throws Throwable {
        Unit unit;
        Object objM6244r;
        EnumC18475a enumC18475a;
        E e11;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15695f;
        C4687m c4687m = (C4687m) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f15691b;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zM6962t = m6962t(andIncrement, false);
            int i10 = C4681g.f15716b;
            long j11 = i10;
            long j12 = j10 / j11;
            int i11 = (int) (j10 % j11);
            if (c4687m.f23254c != j12) {
                C4687m c4687mM6930b = m6930b(this, j12, c4687m);
                if (c4687mM6930b != null) {
                    c4687m = c4687mM6930b;
                } else if (zM6962t) {
                    Object objM6968z = m6968z(e10, continuation);
                    if (objM6968z != EnumC18475a.COROUTINE_SUSPENDED) {
                        break;
                    }
                    return objM6968z;
                }
            }
            int iM6933f = m6933f(this, c4687m, i11, e10, j10, null, zM6962t);
            if (iM6933f == 0) {
                c4687m.m9245b();
                break;
            }
            if (iM6933f != 1) {
                if (iM6933f == 2) {
                    if (!zM6962t) {
                        break;
                    }
                    c4687m.m9272i();
                    Object objM6968z2 = m6968z(e10, continuation);
                    if (objM6968z2 != EnumC18475a.COROUTINE_SUSPENDED) {
                        break;
                    }
                    return objM6968z2;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = f15692c;
                if (iM6933f == 3) {
                    C4111l c4111lM738g = C0414e.m738g(C12957W.m16698c(continuation));
                    try {
                        int iM6933f2 = m6933f(this, c4687m, i11, e10, j10, c4111lM738g, false);
                        if (iM6933f2 == 0) {
                            c4687m.m9245b();
                            unit = Unit.f64582a;
                        } else {
                            if (iM6933f2 != 1) {
                                if (iM6933f2 != 2) {
                                    if (iM6933f2 != 4) {
                                        String str = "unexpected";
                                        if (iM6933f2 != 5) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        c4687m.m9245b();
                                        C4687m c4687m2 = (C4687m) atomicReferenceFieldUpdater.get(this);
                                        while (true) {
                                            long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                            long j13 = andIncrement2 & 1152921504606846975L;
                                            boolean zM6962t2 = m6962t(andIncrement2, false);
                                            int i12 = C4681g.f15716b;
                                            str = str;
                                            long j14 = i12;
                                            long j15 = j13 / j14;
                                            int i13 = (int) (j13 % j14);
                                            atomicLongFieldUpdater2 = atomicLongFieldUpdater2;
                                            if (c4687m2.f23254c != j15) {
                                                C4687m c4687mM6930b2 = m6930b(this, j15, c4687m2);
                                                if (c4687mM6930b2 != null) {
                                                    c4687m2 = c4687mM6930b2;
                                                } else if (zM6962t2) {
                                                    m6931c(this, e10, c4111lM738g);
                                                    break;
                                                }
                                            }
                                            e11 = e10;
                                            int iM6933f3 = m6933f(this, c4687m2, i13, e11, j13, c4111lM738g, zM6962t2);
                                            if (iM6933f3 == 0) {
                                                c4687m2.m9245b();
                                                unit = Unit.f64582a;
                                            } else if (iM6933f3 == 1) {
                                                unit = Unit.f64582a;
                                            } else if (iM6933f3 == 2) {
                                                if (!zM6962t2) {
                                                    c4111lM738g.mo6199c(c4687m2, i13 + i12);
                                                    break;
                                                }
                                                c4687m2.m9272i();
                                            } else {
                                                if (iM6933f3 == 3) {
                                                    throw new IllegalStateException(str);
                                                }
                                                if (iM6933f3 != 4) {
                                                    if (iM6933f3 == 5) {
                                                        c4687m2.m9245b();
                                                    }
                                                } else if (j13 < atomicLongFieldUpdater2.get(this)) {
                                                    c4687m2.m9245b();
                                                }
                                            }
                                        }
                                    } else {
                                        e11 = e10;
                                        if (j10 < atomicLongFieldUpdater2.get(this)) {
                                            c4687m.m9245b();
                                        }
                                    }
                                    m6931c(this, e11, c4111lM738g);
                                    break;
                                } else {
                                    c4111lM738g.mo6199c(c4687m, i11 + i10);
                                }
                                objM6244r = c4111lM738g.m6244r();
                                enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                                if (objM6244r != enumC18475a) {
                                    objM6244r = Unit.f64582a;
                                }
                                if (objM6244r == enumC18475a) {
                                    break;
                                }
                                return objM6244r;
                            }
                            unit = Unit.f64582a;
                        }
                        c4111lM738g.resumeWith(unit);
                        objM6244r = c4111lM738g.m6244r();
                        enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                        if (objM6244r != enumC18475a) {
                            objM6244r = Unit.f64582a;
                        }
                        if (objM6244r == enumC18475a) {
                            break;
                        }
                        return objM6244r;
                    } catch (Throwable th2) {
                        c4111lM738g.m6234A();
                        throw th2;
                    }
                }
                if (iM6933f == 4) {
                    if (j10 < atomicLongFieldUpdater2.get(this)) {
                        c4687m.m9245b();
                    }
                    Object objM6968z3 = m6968z(e10, continuation);
                    if (objM6968z3 != EnumC18475a.COROUTINE_SUSPENDED) {
                        break;
                    }
                    return objM6968z3;
                }
                if (iM6933f == 5) {
                    c4687m.m9245b();
                }
            } else {
                break;
            }
        }
        return Unit.f64582a;
    }

    @Override // p334Pj.InterfaceC4697w
    /* JADX INFO: renamed from: J */
    public final boolean mo6943J() {
        return m6962t(f15691b.get(this), false);
    }

    /* JADX INFO: renamed from: K */
    public final boolean m6944K(Object obj, E e10) {
        if (obj instanceof InterfaceC8024f) {
            return ((InterfaceC8024f) obj).mo10550d(this, e10);
        }
        if (obj instanceof C4695u) {
            C19981l.m26523e(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            return C4681g.m6970a(((C4695u) obj).f15753a, new C4686l(e10), null);
        }
        if (!(obj instanceof a)) {
            if (obj instanceof InterfaceC4107j) {
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
                return C4681g.m6970a((InterfaceC4107j) obj, e10, null);
            }
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
        C19981l.m26523e(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
        a aVar = (a) obj;
        C4111l<? super Boolean> c4111l = aVar.f15702b;
        C19981l.m26522d(c4111l);
        aVar.f15702b = null;
        aVar.f15701a = e10;
        Boolean bool = Boolean.TRUE;
        C4677c.this.getClass();
        return C4681g.m6970a(c4111l, bool, null);
    }

    /* JADX INFO: renamed from: L */
    public final boolean m6945L(Object obj, C4687m<E> c4687m, int i10) {
        EnumC8026h enumC8026h;
        if (obj instanceof InterfaceC4107j) {
            C19981l.m26523e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return C4681g.m6970a((InterfaceC4107j) obj, Unit.f64582a, null);
        }
        if (!(obj instanceof InterfaceC8024f)) {
            if (obj instanceof b) {
                ((b) obj).getClass();
                C4681g.m6970a(null, Boolean.TRUE, null);
                throw null;
            }
            throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
        }
        C19981l.m26523e(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
        int iM10556j = ((C8022d) obj).m10556j(this, Unit.f64582a);
        if (iM10556j == 0) {
            enumC8026h = EnumC8026h.SUCCESSFUL;
        } else if (iM10556j == 1) {
            enumC8026h = EnumC8026h.REREGISTER;
        } else if (iM10556j == 2) {
            enumC8026h = EnumC8026h.CANCELLED;
        } else {
            if (iM10556j != 3) {
                throw new IllegalStateException(("Unexpected internal result: " + iM10556j).toString());
            }
            enumC8026h = EnumC8026h.ALREADY_SELECTED;
        }
        if (enumC8026h == EnumC8026h.REREGISTER) {
            c4687m.m6979n(i10, null);
        }
        return enumC8026h == EnumC8026h.SUCCESSFUL;
    }

    /* JADX INFO: renamed from: M */
    public final Object m6946M(C4687m<E> c4687m, int i10, long j10, Object obj) {
        Object objM6977l = c4687m.m6977l(i10);
        AtomicReferenceArray atomicReferenceArray = c4687m.f15742f;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f15691b;
        if (objM6977l == null) {
            if (j10 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return C4681g.f15728n;
                }
                if (c4687m.m6976k(objM6977l, i10, obj)) {
                    m6955l();
                    return C4681g.f15727m;
                }
            }
        } else if (objM6977l == C4681g.f15718d && c4687m.m6976k(objM6977l, i10, C4681g.f15723i)) {
            m6955l();
            Object obj2 = atomicReferenceArray.get(i10 * 2);
            c4687m.m6979n(i10, null);
            return obj2;
        }
        while (true) {
            Object objM6977l2 = c4687m.m6977l(i10);
            if (objM6977l2 == null || objM6977l2 == C4681g.f15719e) {
                if (j10 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (c4687m.m6976k(objM6977l2, i10, C4681g.f15722h)) {
                        m6955l();
                        return C4681g.f15729o;
                    }
                } else {
                    if (obj == null) {
                        return C4681g.f15728n;
                    }
                    if (c4687m.m6976k(objM6977l2, i10, obj)) {
                        m6955l();
                        return C4681g.f15727m;
                    }
                }
            } else if (objM6977l2 != C4681g.f15718d) {
                C6898y c6898y = C4681g.f15724j;
                if (objM6977l2 == c6898y) {
                    return C4681g.f15729o;
                }
                if (objM6977l2 == C4681g.f15722h) {
                    return C4681g.f15729o;
                }
                if (objM6977l2 == C4681g.f15726l) {
                    m6955l();
                    return C4681g.f15729o;
                }
                if (objM6977l2 != C4681g.f15721g && c4687m.m6976k(objM6977l2, i10, C4681g.f15720f)) {
                    boolean z10 = objM6977l2 instanceof C4698x;
                    if (z10) {
                        objM6977l2 = ((C4698x) objM6977l2).f15754a;
                    }
                    if (m6945L(objM6977l2, c4687m, i10)) {
                        c4687m.m6980o(i10, C4681g.f15723i);
                        m6955l();
                        Object obj3 = atomicReferenceArray.get(i10 * 2);
                        c4687m.m6979n(i10, null);
                        return obj3;
                    }
                    c4687m.m6980o(i10, c6898y);
                    c4687m.m9272i();
                    if (z10) {
                        m6955l();
                    }
                    return C4681g.f15729o;
                }
            } else if (c4687m.m6976k(objM6977l2, i10, C4681g.f15723i)) {
                m6955l();
                Object obj4 = atomicReferenceArray.get(i10 * 2);
                c4687m.m6979n(i10, null);
                return obj4;
            }
        }
    }

    /* JADX INFO: renamed from: N */
    public final int m6947N(C4687m<E> c4687m, int i10, E e10, long j10, Object obj, boolean z10) {
        while (true) {
            Object objM6977l = c4687m.m6977l(i10);
            if (objM6977l == null) {
                if (!m6951g(j10) || z10) {
                    if (z10) {
                        if (c4687m.m6976k(null, i10, C4681g.f15724j)) {
                            c4687m.m9272i();
                            return 4;
                        }
                    } else {
                        if (obj == null) {
                            return 3;
                        }
                        if (c4687m.m6976k(null, i10, obj)) {
                            return 2;
                        }
                    }
                } else if (c4687m.m6976k(null, i10, C4681g.f15718d)) {
                    break;
                }
            } else {
                if (objM6977l != C4681g.f15719e) {
                    C6898y c6898y = C4681g.f15725k;
                    if (objM6977l == c6898y) {
                        c4687m.m6979n(i10, null);
                        return 5;
                    }
                    if (objM6977l == C4681g.f15722h) {
                        c4687m.m6979n(i10, null);
                        return 5;
                    }
                    if (objM6977l == C4681g.f15726l) {
                        c4687m.m6979n(i10, null);
                        mo6943J();
                        return 4;
                    }
                    c4687m.m6979n(i10, null);
                    if (objM6977l instanceof C4698x) {
                        objM6977l = ((C4698x) objM6977l).f15754a;
                    }
                    if (m6944K(objM6977l, e10)) {
                        c4687m.m6980o(i10, C4681g.f15723i);
                        return 0;
                    }
                    if (c4687m.f15742f.getAndSet((i10 * 2) + 1, c6898y) != c6898y) {
                        c4687m.m6978m(i10, true);
                    }
                    return 5;
                }
                if (c4687m.m6976k(objM6977l, i10, C4681g.f15718d)) {
                    break;
                }
            }
        }
        return 1;
    }

    /* JADX INFO: renamed from: O */
    public final void m6948O(long j10) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        C4677c<E> c4677c = this;
        if (c4677c.m6965w()) {
            return;
        }
        while (true) {
            atomicLongFieldUpdater = f15693d;
            if (atomicLongFieldUpdater.get(c4677c) > j10) {
                break;
            } else {
                c4677c = this;
            }
        }
        int i10 = C4681g.f15717c;
        int i11 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f15694e;
            if (i11 < i10) {
                long j11 = atomicLongFieldUpdater.get(c4677c);
                if (j11 == (4611686018427387903L & atomicLongFieldUpdater2.get(c4677c)) && j11 == atomicLongFieldUpdater.get(c4677c)) {
                    return;
                } else {
                    i11++;
                }
            } else {
                while (true) {
                    long j12 = atomicLongFieldUpdater2.get(c4677c);
                    if (atomicLongFieldUpdater2.compareAndSet(c4677c, j12, (j12 & 4611686018427387903L) + 4611686018427387904L)) {
                        break;
                    } else {
                        c4677c = this;
                    }
                }
                while (true) {
                    long j13 = atomicLongFieldUpdater.get(c4677c);
                    long j14 = atomicLongFieldUpdater2.get(c4677c);
                    long j15 = j14 & 4611686018427387903L;
                    boolean z10 = (j14 & 4611686018427387904L) != 0;
                    if (j13 == j15 && j13 == atomicLongFieldUpdater.get(c4677c)) {
                        break;
                    }
                    if (!z10) {
                        atomicLongFieldUpdater2.compareAndSet(this, j14, 4611686018427387904L + j15);
                    }
                    c4677c = this;
                }
                while (true) {
                    long j16 = atomicLongFieldUpdater2.get(c4677c);
                    if (atomicLongFieldUpdater2.compareAndSet(c4677c, j16, j16 & 4611686018427387903L)) {
                        return;
                    } else {
                        c4677c = this;
                    }
                }
            }
        }
    }

    @Override // p334Pj.InterfaceC4696v
    /* JADX INFO: renamed from: a */
    public final void mo6949a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        m6952h(cancellationException, true);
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
    @Override // p334Pj.InterfaceC4697w
    /* JADX INFO: renamed from: e */
    public Object mo6950e(E e10) {
        int iM6933f;
        InterfaceC4084W0 interfaceC4084W0;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f15691b;
        long j10 = atomicLongFieldUpdater.get(this);
        boolean z10 = false;
        long j11 = 1152921504606846975L;
        boolean z11 = m6962t(j10, false) ? false : !m6951g(j10 & 1152921504606846975L);
        C4686l.b bVar = C4686l.f15738b;
        if (z11) {
            return bVar;
        }
        Object obj = C4681g.f15724j;
        C4687m c4687m = (C4687m) f15695f.get(this);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j12 = andIncrement & j11;
            boolean zM6962t = m6962t(andIncrement, z10);
            int i10 = C4681g.f15716b;
            long j13 = i10;
            long j14 = j12 / j13;
            int i11 = (int) (j12 % j13);
            if (c4687m.f23254c == j14) {
                iM6933f = m6933f(this, c4687m, i11, e10, j12, obj, zM6962t);
                if (iM6933f != 0) {
                    c4687m.m9245b();
                    return Unit.f64582a;
                }
                if (iM6933f != 1) {
                    return Unit.f64582a;
                }
                if (iM6933f != 2) {
                    if (zM6962t) {
                        c4687m.m9272i();
                        return new C4686l.a(m6959p());
                    }
                    if (obj instanceof InterfaceC4084W0) {
                        interfaceC4084W0 = (InterfaceC4084W0) obj;
                    } else {
                        interfaceC4084W0 = null;
                    }
                    if (interfaceC4084W0 != null) {
                        interfaceC4084W0.mo6199c(c4687m, i11 + i10);
                    }
                    c4687m.m9272i();
                    return bVar;
                }
                if (iM6933f != 3) {
                    throw new IllegalStateException("unexpected");
                }
                if (iM6933f != 4) {
                    if (j12 < f15692c.get(this)) {
                        c4687m.m9245b();
                    }
                    return new C4686l.a(m6959p());
                }
                if (iM6933f == 5) {
                    c4687m.m9245b();
                }
                z10 = false;
            } else {
                C4687m c4687mM6930b = m6930b(this, j14, c4687m);
                if (c4687mM6930b != null) {
                    c4687m = c4687mM6930b;
                    iM6933f = m6933f(this, c4687m, i11, e10, j12, obj, zM6962t);
                    if (iM6933f != 0) {
                        c4687m.m9245b();
                        return Unit.f64582a;
                    }
                    if (iM6933f != 1) {
                        return Unit.f64582a;
                    }
                    if (iM6933f != 2) {
                        if (zM6962t) {
                            c4687m.m9272i();
                            return new C4686l.a(m6959p());
                        }
                        if (obj instanceof InterfaceC4084W0) {
                            interfaceC4084W0 = (InterfaceC4084W0) obj;
                        } else {
                            interfaceC4084W0 = null;
                        }
                        if (interfaceC4084W0 != null) {
                            interfaceC4084W0.mo6199c(c4687m, i11 + i10);
                        }
                        c4687m.m9272i();
                        return bVar;
                    }
                    if (iM6933f != 3) {
                        throw new IllegalStateException("unexpected");
                    }
                    if (iM6933f != 4) {
                        if (j12 < f15692c.get(this)) {
                            c4687m.m9245b();
                        }
                        return new C4686l.a(m6959p());
                    }
                    if (iM6933f == 5) {
                        c4687m.m9245b();
                    }
                    z10 = false;
                } else {
                    if (zM6962t) {
                        return new C4686l.a(m6959p());
                    }
                    z10 = false;
                }
            }
            j11 = 1152921504606846975L;
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m6951g(long j10) {
        return j10 < f15693d.get(this) || j10 < f15692c.get(this) + ((long) this.f15700a);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m6952h(Throwable th2, boolean z10) {
        C4677c<E> c4677c;
        boolean z11;
        long j10;
        long j11;
        long j12;
        Object obj;
        long j13;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f15691b;
        if (!z10) {
            c4677c = this;
            break;
        }
        while (true) {
            long j14 = atomicLongFieldUpdater.get(this);
            if (((int) (j14 >> 60)) != 0) {
                c4677c = this;
                break;
            }
            C4687m<Object> c4687m = C4681g.f15715a;
            c4677c = this;
            if (atomicLongFieldUpdater.compareAndSet(c4677c, j14, (j14 & 1152921504606846975L) + (((long) 1) << 60))) {
                break;
            }
            this = c4677c;
        }
        C6898y c6898y = C4681g.f15733s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15698j;
            if (atomicReferenceFieldUpdater.compareAndSet(c4677c, c6898y, th2)) {
                z11 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(c4677c) != c6898y) {
                z11 = false;
                break;
            }
        }
        if (z10) {
            do {
                j13 = atomicLongFieldUpdater.get(c4677c);
            } while (!atomicLongFieldUpdater.compareAndSet(c4677c, j13, (((long) 3) << 60) + (j13 & 1152921504606846975L)));
        } else {
            do {
                j10 = atomicLongFieldUpdater.get(c4677c);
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
            } while (!atomicLongFieldUpdater.compareAndSet(c4677c, j10, (j12 << 60) + j11));
        }
        c4677c.mo6943J();
        if (z11) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f15699k;
                obj = atomicReferenceFieldUpdater2.get(c4677c);
                C6898y c6898y2 = obj == null ? C4681g.f15731q : C4681g.f15732r;
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(c4677c, obj, c6898y2)) {
                        break loop3;
                    }
                } while (atomicReferenceFieldUpdater2.get(c4677c) == obj);
            }
            if (obj != null) {
                C19968J.m26506d(1, obj);
                ((InterfaceC21233l) obj).invoke(c4677c.m6957n());
                return z11;
            }
        }
        return z11;
    }

    /* JADX INFO: renamed from: i */
    public final C4687m<E> m6953i(long j10) {
        Object objM9252a;
        long j11;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj = f15697h.get(this);
        C4687m c4687m = (C4687m) f15695f.get(this);
        if (c4687m.f23254c > ((C4687m) obj).f23254c) {
            obj = c4687m;
        }
        C4687m c4687m2 = (C4687m) f15696g.get(this);
        if (c4687m2.f23254c > ((C4687m) obj).f23254c) {
            obj = c4687m2;
        }
        AbstractC6876c abstractC6876c = (AbstractC6876c) obj;
        loop0: while (true) {
            abstractC6876c.getClass();
            Object obj2 = AbstractC6876c.f23213a.get(abstractC6876c);
            C6898y c6898y = C6875b.f23212a;
            objM9252a = null;
            if (obj2 == c6898y) {
                break;
            }
            AbstractC6876c abstractC6876c2 = (AbstractC6876c) obj2;
            if (abstractC6876c2 == null) {
                do {
                    atomicReferenceFieldUpdater = AbstractC6876c.f23213a;
                    if (atomicReferenceFieldUpdater.compareAndSet(abstractC6876c, null, c6898y)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(abstractC6876c) == null);
            } else {
                abstractC6876c = abstractC6876c2;
            }
        }
        C4687m<E> c4687m3 = (C4687m) abstractC6876c;
        if (mo6964v()) {
            C4687m<E> c4687m4 = c4687m3;
            loop2: while (true) {
                int i10 = C4681g.f15716b - 1;
                while (true) {
                    if (-1 < i10) {
                        j11 = (c4687m4.f23254c * ((long) C4681g.f15716b)) + ((long) i10);
                        if (j11 >= f15692c.get(this)) {
                            while (true) {
                                Object objM6977l = c4687m4.m6977l(i10);
                                if (objM6977l != null && objM6977l != C4681g.f15719e) {
                                    if (objM6977l != C4681g.f15718d) {
                                        break;
                                    }
                                    break loop2;
                                }
                                if (c4687m4.m6976k(objM6977l, i10, C4681g.f15726l)) {
                                    c4687m4.m9272i();
                                    break;
                                }
                            }
                            i10--;
                        }
                    } else {
                        c4687m4 = (C4687m) ((AbstractC6876c) AbstractC6876c.f23214b.get(c4687m4));
                        if (c4687m4 == null) {
                        }
                    }
                    j11 = -1;
                    break;
                }
            }
            if (j11 != -1) {
                m6954k(j11);
            }
        }
        loop5: for (C4687m<E> c4687m5 = c4687m3; c4687m5 != null; c4687m5 = (C4687m) ((AbstractC6876c) AbstractC6876c.f23214b.get(c4687m5))) {
            for (int i11 = C4681g.f15716b - 1; -1 < i11; i11--) {
                if ((c4687m5.f23254c * ((long) C4681g.f15716b)) + ((long) i11) < j10) {
                    break loop5;
                }
                while (true) {
                    Object objM6977l2 = c4687m5.m6977l(i11);
                    if (objM6977l2 != null && objM6977l2 != C4681g.f15719e) {
                        if (!(objM6977l2 instanceof C4698x)) {
                            if (!(objM6977l2 instanceof InterfaceC4084W0)) {
                                break;
                            }
                            if (c4687m5.m6976k(objM6977l2, i11, C4681g.f15726l)) {
                                objM9252a = C6882i.m9252a(objM9252a, objM6977l2);
                                c4687m5.m6978m(i11, true);
                                break;
                            }
                        } else {
                            if (c4687m5.m6976k(objM6977l2, i11, C4681g.f15726l)) {
                                objM9252a = C6882i.m9252a(objM9252a, ((C4698x) objM6977l2).f15754a);
                                c4687m5.m6978m(i11, true);
                                break;
                            }
                        }
                    } else {
                        if (c4687m5.m6976k(objM6977l2, i11, C4681g.f15726l)) {
                            c4687m5.m9272i();
                            break;
                        }
                    }
                }
            }
        }
        if (objM9252a != null) {
            if (!(objM9252a instanceof ArrayList)) {
                m6940G((InterfaceC4084W0) objM9252a, true);
                return c4687m3;
            }
            ArrayList arrayList = (ArrayList) objM9252a;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                m6940G((InterfaceC4084W0) arrayList.get(size), true);
            }
        }
        return c4687m3;
    }

    @Override // p334Pj.InterfaceC4696v
    public final InterfaceC4684j<E> iterator() {
        return new a();
    }

    /* JADX INFO: renamed from: k */
    public final void m6954k(long j10) {
        C4687m<E> c4687m = (C4687m) f15696g.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f15692c;
            long j11 = atomicLongFieldUpdater.get(this);
            if (j10 < Math.max(((long) this.f15700a) + j11, f15693d.get(this))) {
                return;
            }
            this = this;
            if (atomicLongFieldUpdater.compareAndSet(this, j11, 1 + j11)) {
                long j12 = C4681g.f15716b;
                long j13 = j11 / j12;
                int i10 = (int) (j11 % j12);
                if (c4687m.f23254c != j13) {
                    C4687m<E> c4687mM6956m = this.m6956m(j13, c4687m);
                    if (c4687mM6956m != null) {
                        c4687m = c4687mM6956m;
                    }
                }
                C4687m<E> c4687m2 = c4687m;
                if (this.m6946M(c4687m2, i10, j11, null) != C4681g.f15729o || j11 < this.m6960q()) {
                    c4687m2.m9245b();
                }
                c4687m = c4687m2;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m6955l() {
        Object objM9244a;
        if (m6965w()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15697h;
        C4687m<E> c4687m = (C4687m) atomicReferenceFieldUpdater.get(this);
        while (true) {
            long andIncrement = f15693d.getAndIncrement(this);
            long j10 = andIncrement / ((long) C4681g.f15716b);
            if (m6960q() <= andIncrement) {
                if (c4687m.f23254c < j10 && c4687m.m9246c() != 0) {
                    m6966x(j10, c4687m);
                }
                m6934r(this);
                return;
            }
            if (c4687m.f23254c != j10) {
                C4680f c4680f = C4680f.f15714a;
                while (true) {
                    objM9244a = C6875b.m9244a(c4687m, j10, c4680f);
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
                C4687m<E> c4687m2 = null;
                if (C6896w.m9276c(objM9244a)) {
                    mo6943J();
                    m6966x(j10, c4687m);
                    m6934r(this);
                } else {
                    C4687m<E> c4687m3 = (C4687m) C6896w.m9274a(objM9244a);
                    long j11 = c4687m3.f23254c;
                    if (j11 > j10) {
                        long j12 = j11 * ((long) C4681g.f15716b);
                        if (f15693d.compareAndSet(this, 1 + andIncrement, j12)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = f15694e;
                            if ((atomicLongFieldUpdater.addAndGet(this, j12 - andIncrement) & 4611686018427387904L) != 0) {
                                while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
                                }
                            }
                        } else {
                            m6934r(this);
                        }
                    } else {
                        c4687m2 = c4687m3;
                    }
                }
                if (c4687m2 == null) {
                    continue;
                } else {
                    c4687m = c4687m2;
                }
            }
            int i10 = (int) (andIncrement % ((long) C4681g.f15716b));
            Object objM6977l = c4687m.m6977l(i10);
            boolean z10 = objM6977l instanceof InterfaceC4084W0;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f15692c;
            if (!z10 || andIncrement < atomicLongFieldUpdater2.get(this) || !c4687m.m6976k(objM6977l, i10, C4681g.f15721g)) {
                while (true) {
                    Object objM6977l2 = c4687m.m6977l(i10);
                    if (objM6977l2 instanceof InterfaceC4084W0) {
                        if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                            if (c4687m.m6976k(objM6977l2, i10, new C4698x((InterfaceC4084W0) objM6977l2))) {
                                m6934r(this);
                                return;
                            }
                        } else if (c4687m.m6976k(objM6977l2, i10, C4681g.f15721g)) {
                            if (!m6945L(objM6977l2, c4687m, i10)) {
                                c4687m.m6980o(i10, C4681g.f15724j);
                                c4687m.m9272i();
                                break;
                            } else {
                                c4687m.m6980o(i10, C4681g.f15718d);
                                m6934r(this);
                                return;
                            }
                        }
                    } else {
                        if (objM6977l2 == C4681g.f15724j) {
                            break;
                        }
                        if (objM6977l2 == null) {
                            if (c4687m.m6976k(objM6977l2, i10, C4681g.f15719e)) {
                                m6934r(this);
                                return;
                            }
                        } else if (objM6977l2 == C4681g.f15718d || objM6977l2 == C4681g.f15722h || objM6977l2 == C4681g.f15723i || objM6977l2 == C4681g.f15725k || objM6977l2 == C4681g.f15726l) {
                            m6934r(this);
                            return;
                        } else if (objM6977l2 != C4681g.f15720f) {
                            throw new IllegalStateException(("Unexpected cell state: " + objM6977l2).toString());
                        }
                    }
                }
                m6934r(this);
            } else if (m6945L(objM6977l, c4687m, i10)) {
                c4687m.m6980o(i10, C4681g.f15718d);
                m6934r(this);
                return;
            } else {
                c4687m.m6980o(i10, C4681g.f15724j);
                c4687m.m9272i();
                m6934r(this);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final C4687m<E> m6956m(long j10, C4687m<E> c4687m) {
        Object objM9244a;
        C4677c<E> c4677c;
        C4687m<Object> c4687m2 = C4681g.f15715a;
        C4680f c4680f = C4680f.f15714a;
        loop0: while (true) {
            objM9244a = C6875b.m9244a(c4687m, j10, c4680f);
            if (!C6896w.m9276c(objM9244a)) {
                AbstractC6895v abstractC6895vM9274a = C6896w.m9274a(objM9244a);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15696g;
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
        if (C6896w.m9276c(objM9244a)) {
            mo6943J();
            if (c4687m.f23254c * ((long) C4681g.f15716b) < m6960q()) {
                c4687m.m9245b();
                return null;
            }
        } else {
            C4687m<E> c4687m3 = (C4687m) C6896w.m9274a(objM9244a);
            boolean zM6965w = m6965w();
            long j11 = c4687m3.f23254c;
            if (!zM6965w && j10 <= f15693d.get(this) / ((long) C4681g.f15716b)) {
                loop3: while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f15697h;
                    AbstractC6895v abstractC6895v2 = (AbstractC6895v) atomicReferenceFieldUpdater2.get(this);
                    if (abstractC6895v2.f23254c >= j11 || !c4687m3.m9273j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater2.compareAndSet(this, abstractC6895v2, c4687m3)) {
                            if (!abstractC6895v2.m9271f()) {
                                break loop3;
                            }
                            abstractC6895v2.m9248e();
                            break loop3;
                        }
                    } while (atomicReferenceFieldUpdater2.get(this) == abstractC6895v2);
                    if (c4687m3.m9271f()) {
                        c4687m3.m9248e();
                    }
                }
            }
            if (j11 <= j10) {
                return c4687m3;
            }
            long j12 = j11 * ((long) C4681g.f15716b);
            while (true) {
                AtomicLongFieldUpdater atomicLongFieldUpdater = f15692c;
                long j13 = atomicLongFieldUpdater.get(this);
                if (j13 >= j12) {
                    c4677c = this;
                    break;
                }
                c4677c = this;
                if (atomicLongFieldUpdater.compareAndSet(c4677c, j13, j12)) {
                    break;
                }
                this = c4677c;
            }
            if (j11 * ((long) C4681g.f15716b) < c4677c.m6960q()) {
                c4687m3.m9245b();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public final Throwable m6957n() {
        return (Throwable) f15698j.get(this);
    }

    /* JADX INFO: renamed from: o */
    public final Throwable m6958o() {
        Throwable thM6957n = m6957n();
        return thM6957n == null ? new C4689o("Channel was closed") : thM6957n;
    }

    /* JADX INFO: renamed from: p */
    public final Throwable m6959p() {
        Throwable thM6957n = m6957n();
        return thM6957n == null ? new C4690p("Channel was closed") : thM6957n;
    }

    /* JADX INFO: renamed from: q */
    public final long m6960q() {
        return f15691b.get(this) & 1152921504606846975L;
    }

    @Override // p334Pj.InterfaceC4696v
    /* JADX INFO: renamed from: s */
    public final Object mo6961s(C5499n.a aVar) {
        return m6929C(this, aVar);
    }

    /* JADX INFO: renamed from: t */
    public final boolean m6962t(long j10, boolean z10) {
        int i10 = (int) (j10 >> 60);
        if (i10 != 0 && i10 != 1) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f15692c;
            if (i10 == 2) {
                m6953i(1152921504606846975L & j10);
                if (z10) {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15696g;
                        C4687m<E> c4687mM6956m = (C4687m) atomicReferenceFieldUpdater.get(this);
                        long j11 = atomicLongFieldUpdater.get(this);
                        if (m6960q() <= j11) {
                            break;
                        }
                        long j12 = C4681g.f15716b;
                        long j13 = j11 / j12;
                        if (c4687mM6956m.f23254c != j13 && (c4687mM6956m = m6956m(j13, c4687mM6956m)) == null) {
                            if (((C4687m) atomicReferenceFieldUpdater.get(this)).f23254c < j13) {
                                break;
                            }
                        } else {
                            c4687mM6956m.m9245b();
                            int i11 = (int) (j11 % j12);
                            while (true) {
                                Object objM6977l = c4687mM6956m.m6977l(i11);
                                if (objM6977l != null && objM6977l != C4681g.f15719e) {
                                    if (objM6977l != C4681g.f15718d && (objM6977l == C4681g.f15724j || objM6977l == C4681g.f15726l || objM6977l == C4681g.f15723i || objM6977l == C4681g.f15722h || (objM6977l != C4681g.f15721g && (objM6977l == C4681g.f15720f || j11 != atomicLongFieldUpdater.get(this))))) {
                                        break;
                                        break;
                                        break;
                                        break;
                                        break;
                                        break;
                                    }
                                } else if (c4687mM6956m.m6976k(objM6977l, i11, C4681g.f15722h)) {
                                    m6955l();
                                    break;
                                }
                            }
                            f15692c.compareAndSet(this, j11, j11 + 1);
                        }
                    }
                }
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException(C1357c.m2282a(i10, "unexpected close status: ").toString());
                }
                C4687m<E> c4687mM6953i = m6953i(1152921504606846975L & j10);
                Object objM9252a = null;
                loop0: do {
                    for (int i12 = C4681g.f15716b - 1; -1 < i12; i12--) {
                        long j14 = (c4687mM6953i.f23254c * ((long) C4681g.f15716b)) + ((long) i12);
                        while (true) {
                            Object objM6977l2 = c4687mM6953i.m6977l(i12);
                            if (objM6977l2 == C4681g.f15723i) {
                                break loop0;
                            }
                            if (objM6977l2 != C4681g.f15718d) {
                                if (objM6977l2 != C4681g.f15719e && objM6977l2 != null) {
                                    if (!(objM6977l2 instanceof InterfaceC4084W0) && !(objM6977l2 instanceof C4698x)) {
                                        C6898y c6898y = C4681g.f15721g;
                                        if (objM6977l2 == c6898y || objM6977l2 == C4681g.f15720f) {
                                            break loop0;
                                        }
                                        if (objM6977l2 != c6898y) {
                                            break;
                                        }
                                    } else {
                                        if (j14 < atomicLongFieldUpdater.get(this)) {
                                            break loop0;
                                        }
                                        InterfaceC4084W0 interfaceC4084W0 = objM6977l2 instanceof C4698x ? ((C4698x) objM6977l2).f15754a : (InterfaceC4084W0) objM6977l2;
                                        if (c4687mM6953i.m6976k(objM6977l2, i12, C4681g.f15726l)) {
                                            objM9252a = C6882i.m9252a(objM9252a, interfaceC4084W0);
                                            c4687mM6953i.m6979n(i12, null);
                                            c4687mM6953i.m9272i();
                                            break;
                                        }
                                    }
                                } else {
                                    if (c4687mM6953i.m6976k(objM6977l2, i12, C4681g.f15726l)) {
                                        c4687mM6953i.m9272i();
                                        break;
                                    }
                                }
                            } else {
                                if (j14 < atomicLongFieldUpdater.get(this)) {
                                    break loop0;
                                }
                                if (c4687mM6953i.m6976k(objM6977l2, i12, C4681g.f15726l)) {
                                    c4687mM6953i.m6979n(i12, null);
                                    c4687mM6953i.m9272i();
                                    break;
                                }
                            }
                        }
                    }
                    c4687mM6953i = (C4687m) ((AbstractC6876c) AbstractC6876c.f23214b.get(c4687mM6953i));
                } while (c4687mM6953i != null);
                if (objM9252a != null) {
                    if (objM9252a instanceof ArrayList) {
                        ArrayList arrayList = (ArrayList) objM9252a;
                        for (int size = arrayList.size() - 1; -1 < size; size--) {
                            m6940G((InterfaceC4084W0) arrayList.get(size), false);
                        }
                    } else {
                        m6940G((InterfaceC4084W0) objM9252a, false);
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
        int i10 = (int) (f15691b.get(this) >> 60);
        if (i10 == 2) {
            sb2.append("closed,");
        } else if (i10 == 3) {
            sb2.append("cancelled,");
        }
        sb2.append("capacity=" + this.f15700a + ',');
        sb2.append("data=[");
        int i11 = 0;
        List listM14390t = C10076o.m14390t(f15696g.get(this), f15695f.get(this), f15697h.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM14390t) {
            if (((C4687m) obj) != C4681g.f15715a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j10 = ((C4687m) next).f23254c;
            do {
                Object next2 = it.next();
                long j11 = ((C4687m) next2).f23254c;
                if (j10 > j11) {
                    next = next2;
                    j10 = j11;
                }
            } while (it.hasNext());
        }
        C4687m c4687m = (C4687m) next;
        long j12 = f15692c.get(this);
        long jM6960q = m6960q();
        loop2: while (true) {
            int i12 = C4681g.f15716b;
            for (int i13 = i11; i13 < i12; i13++) {
                long j13 = (c4687m.f23254c * ((long) C4681g.f15716b)) + ((long) i13);
                if (j13 >= jM6960q && j13 >= j12) {
                    break loop2;
                }
                Object objM6977l = c4687m.m6977l(i13);
                Object obj2 = c4687m.f15742f.get(i13 * 2);
                if (objM6977l instanceof InterfaceC4107j) {
                    string = (j13 >= j12 || j13 < jM6960q) ? (j13 >= jM6960q || j13 < j12) ? "cont" : "send" : "receive";
                } else if (objM6977l instanceof InterfaceC8024f) {
                    string = (j13 >= j12 || j13 < jM6960q) ? (j13 >= jM6960q || j13 < j12) ? "select" : "onSend" : "onReceive";
                } else if (objM6977l instanceof C4695u) {
                    string = "receiveCatching";
                } else if (objM6977l instanceof b) {
                    string = "sendBroadcast";
                } else if (objM6977l instanceof C4698x) {
                    string = "EB(" + objM6977l + ')';
                } else if (C19981l.m26521c(objM6977l, C4681g.f15720f) || C19981l.m26521c(objM6977l, C4681g.f15721g)) {
                    string = "resuming_sender";
                } else {
                    if (objM6977l != null && !objM6977l.equals(C4681g.f15719e) && !objM6977l.equals(C4681g.f15723i) && !objM6977l.equals(C4681g.f15722h) && !objM6977l.equals(C4681g.f15725k) && !objM6977l.equals(C4681g.f15724j) && !objM6977l.equals(C4681g.f15726l)) {
                        string = objM6977l.toString();
                    }
                }
                if (obj2 != null) {
                    sb2.append("(" + string + ',' + obj2 + "),");
                } else {
                    sb2.append(string + ',');
                }
            }
            c4687m = (C4687m) c4687m.m9246c();
            if (c4687m == null) {
                break;
            }
            i11 = 0;
        }
        if (C1709B.m2885p0(sb2) == ',') {
            C19981l.m26524f(sb2.deleteCharAt(sb2.length() - 1), "deleteCharAt(...)");
        }
        sb2.append("]");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: u */
    public final boolean m6963u() {
        return m6962t(f15691b.get(this), true);
    }

    /* JADX INFO: renamed from: v */
    public boolean mo6964v() {
        return false;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m6965w() {
        long j10 = f15693d.get(this);
        return j10 == 0 || j10 == Long.MAX_VALUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: x */
    public final void m6966x(long j10, C4687m<E> c4687m) {
        C4687m<E> c4687m2;
        C4687m<E> c4687m3;
        while (c4687m.f23254c < j10 && (c4687m3 = (C4687m) c4687m.m9246c()) != null) {
            c4687m = c4687m3;
        }
        while (true) {
            if (!c4687m.mo9247d() || (c4687m2 = (C4687m) c4687m.m9246c()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15697h;
                    AbstractC6895v abstractC6895v = (AbstractC6895v) atomicReferenceFieldUpdater.get(this);
                    if (abstractC6895v.f23254c >= c4687m.f23254c) {
                        return;
                    }
                    if (!c4687m.m9273j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, abstractC6895v, c4687m)) {
                            if (abstractC6895v.m9271f()) {
                                abstractC6895v.m9248e();
                                return;
                            }
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == abstractC6895v);
                    if (c4687m.m9271f()) {
                        c4687m.m9248e();
                    }
                }
            } else {
                c4687m = c4687m2;
            }
        }
    }

    @Override // p334Pj.InterfaceC4696v
    /* JADX INFO: renamed from: y */
    public final C8021c mo6967y() {
        c cVar = c.f15704a;
        C19981l.m26523e(cVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        C19968J.m26506d(3, cVar);
        d dVar = d.f15705a;
        C19981l.m26523e(dVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        C19968J.m26506d(3, dVar);
        return new C8021c(this, cVar, dVar, null);
    }

    /* JADX INFO: renamed from: z */
    public final Object m6968z(E e10, Continuation<? super Unit> continuation) throws Throwable {
        C4111l c4111l = new C4111l(1, C12957W.m16698c(continuation));
        c4111l.m6245s();
        c4111l.resumeWith(C8541r.m11033a(m6959p()));
        Object objM6244r = c4111l.m6244r();
        return objM6244r == EnumC18475a.COROUTINE_SUSPENDED ? objM6244r : Unit.f64582a;
    }
}
