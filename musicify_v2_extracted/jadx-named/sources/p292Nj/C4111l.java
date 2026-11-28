package p292Nj;

import ai.C8540q;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.InterfaceC18776d;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p190Ij.C2430b;
import p436Uj.AbstractC6895v;
import p436Uj.C6880g;
import p436Uj.C6881h;
import p436Uj.C6898y;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: Nj.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4111l<T> extends AbstractC4083W<T> implements InterfaceC4107j<T>, InterfaceC18776d, InterfaceC4084W0 {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f13811f = AtomicIntegerFieldUpdater.newUpdater(C4111l.class, "_decisionAndIndex$volatile");

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f13812g = AtomicReferenceFieldUpdater.newUpdater(C4111l.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f13813h = AtomicReferenceFieldUpdater.newUpdater(C4111l.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: d */
    public final Continuation<T> f13814d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC18310e f13815e;

    public C4111l(int i10, Continuation continuation) {
        super(i10);
        this.f13814d = continuation;
        this.f13815e = continuation.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C4091b.f13774a;
    }

    /* JADX INFO: renamed from: D */
    public static Object m6232D(InterfaceC4049E0 interfaceC4049E0, Object obj, int i10, InterfaceC21238q interfaceC21238q) {
        if (obj instanceof C4129u) {
            return obj;
        }
        if (i10 != 1 && i10 != 2) {
            return obj;
        }
        if (interfaceC21238q != null || (interfaceC4049E0 instanceof InterfaceC4105i)) {
            return new C4127t(obj, interfaceC4049E0 instanceof InterfaceC4105i ? (InterfaceC4105i) interfaceC4049E0 : null, interfaceC21238q, (CancellationException) null, 16);
        }
        return obj;
    }

    /* JADX INFO: renamed from: y */
    public static void m6233y(InterfaceC4049E0 interfaceC4049E0, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + interfaceC4049E0 + ", already has " + obj).toString());
    }

    /* JADX INFO: renamed from: A */
    public final void m6234A() {
        Continuation<T> continuation = this.f13814d;
        Throwable th2 = null;
        C6880g c6880g = continuation instanceof C6880g ? (C6880g) continuation : null;
        if (c6880g != null) {
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C6880g.f23218h;
                Object obj = atomicReferenceFieldUpdater.get(c6880g);
                C6898y c6898y = C6881h.f23224b;
                if (obj != c6898y) {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(c6880g, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(c6880g) != obj) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    th2 = (Throwable) obj;
                    break;
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(c6880g, c6898y, this)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(c6880g) == c6898y);
            }
            if (th2 == null) {
                return;
            }
            m6241n();
            mo6231q(th2);
        }
    }

    /* JADX INFO: renamed from: B */
    public final <R> void m6235B(R r10, int i10, InterfaceC21238q<? super Throwable, ? super R, ? super InterfaceC18310e, Unit> interfaceC21238q) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13812g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof InterfaceC4049E0)) {
                if (obj instanceof C4115n) {
                    C4115n c4115n = (C4115n) obj;
                    c4115n.getClass();
                    if (C4115n.f13818c.compareAndSet(c4115n, 0, 1)) {
                        if (interfaceC21238q != null) {
                            m6239l(interfaceC21238q, c4115n.f13836a, r10);
                            return;
                        }
                        return;
                    }
                }
                throw new IllegalStateException(("Already resumed, but proposed with update " + r10).toString());
            }
            Object objM6232D = m6232D((InterfaceC4049E0) obj, r10, i10, interfaceC21238q);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, objM6232D)) {
                    if (!m6250x()) {
                        m6241n();
                    }
                    m6242o(i10);
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m6236C(AbstractC4044C abstractC4044C, Unit unit) {
        Continuation<T> continuation = this.f13814d;
        C6880g c6880g = continuation instanceof C6880g ? (C6880g) continuation : null;
        m6235B(unit, (c6880g != null ? c6880g.f23219d : null) == abstractC4044C ? 4 : this.f13766c, null);
    }

    @Override // p292Nj.InterfaceC4107j
    /* JADX INFO: renamed from: E */
    public final <R extends T> void mo6226E(R r10, InterfaceC21238q<? super Throwable, ? super R, ? super InterfaceC18310e, Unit> interfaceC21238q) {
        m6235B(r10, this.f13766c, interfaceC21238q);
    }

    /* JADX INFO: renamed from: F */
    public final C6898y m6237F(Object obj, InterfaceC21238q interfaceC21238q) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13812g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            boolean z10 = obj2 instanceof InterfaceC4049E0;
            C6898y c6898y = C4113m.f13817a;
            if (!z10) {
                boolean z11 = obj2 instanceof C4127t;
                return null;
            }
            Object objM6232D = m6232D((InterfaceC4049E0) obj2, obj, this.f13766c, interfaceC21238q);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objM6232D)) {
                    if (!m6250x()) {
                        m6241n();
                    }
                    return c6898y;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    @Override // p292Nj.InterfaceC4107j
    /* JADX INFO: renamed from: N */
    public final void mo6227N(Object obj) {
        m6242o(this.f13766c);
    }

    @Override // p292Nj.AbstractC4083W
    /* JADX INFO: renamed from: a */
    public final void mo6193a(CancellationException cancellationException) {
        CancellationException cancellationException2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13812g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof InterfaceC4049E0) {
                throw new IllegalStateException("Not completed");
            }
            if (obj instanceof C4129u) {
                return;
            }
            if (!(obj instanceof C4127t)) {
                cancellationException2 = cancellationException;
                C4127t c4127t = new C4127t(obj, (InterfaceC4105i) null, (InterfaceC21238q) null, cancellationException2, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c4127t)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            C4127t c4127t2 = (C4127t) obj;
            if (c4127t2.f13833e != null) {
                throw new IllegalStateException("Must be called at most once");
            }
            C4127t c4127tM6254a = C4127t.m6254a(c4127t2, null, cancellationException, 15);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, c4127tM6254a)) {
                    InterfaceC4105i interfaceC4105i = c4127t2.f13830b;
                    if (interfaceC4105i != null) {
                        m6238k(interfaceC4105i, cancellationException);
                    }
                    InterfaceC21238q<Throwable, R, InterfaceC18310e, Unit> interfaceC21238q = c4127t2.f13831c;
                    if (interfaceC21238q != 0) {
                        m6239l(interfaceC21238q, cancellationException, c4127t2.f13829a);
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
            cancellationException2 = cancellationException;
            cancellationException = cancellationException2;
        }
    }

    @Override // p292Nj.AbstractC4083W
    /* JADX INFO: renamed from: b */
    public final Continuation<T> mo6194b() {
        return this.f13814d;
    }

    @Override // p292Nj.InterfaceC4084W0
    /* JADX INFO: renamed from: c */
    public final void mo6199c(AbstractC6895v<?> abstractC6895v, int i10) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i11;
        do {
            atomicIntegerFieldUpdater = f13811f;
            i11 = atomicIntegerFieldUpdater.get(this);
            if ((i11 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, ((i11 >> 29) << 29) + i10));
        m6248v(abstractC6895v);
    }

    @Override // p292Nj.InterfaceC4107j
    /* JADX INFO: renamed from: d */
    public final void mo6228d(final InterfaceC21233l interfaceC21233l, Object obj) {
        m6235B(obj, this.f13766c, new InterfaceC21238q() { // from class: Nj.k
            @Override // p803oi.InterfaceC21238q
            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                interfaceC21233l.invoke((Throwable) obj2);
                return Unit.f64582a;
            }
        });
    }

    @Override // p292Nj.AbstractC4083W
    /* JADX INFO: renamed from: e */
    public final Throwable mo6195e(Object obj) {
        Throwable thMo6195e = super.mo6195e(obj);
        if (thMo6195e != null) {
            return thMo6195e;
        }
        return null;
    }

    @Override // p292Nj.InterfaceC4107j
    /* JADX INFO: renamed from: f */
    public final C6898y mo6229f(Object obj, InterfaceC21238q interfaceC21238q) {
        return m6237F(obj, interfaceC21238q);
    }

    @Override // p292Nj.InterfaceC4107j
    /* JADX INFO: renamed from: g */
    public final C6898y mo6230g(Object obj) {
        return m6237F(obj, null);
    }

    @Override // gi.InterfaceC18776d
    public final InterfaceC18776d getCallerFrame() {
        Continuation<T> continuation = this.f13814d;
        if (continuation instanceof InterfaceC18776d) {
            return (InterfaceC18776d) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final InterfaceC18310e getContext() {
        return this.f13815e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p292Nj.AbstractC4083W
    /* JADX INFO: renamed from: h */
    public final <T> T mo6196h(Object obj) {
        return obj instanceof C4127t ? (T) ((C4127t) obj).f13829a : obj;
    }

    @Override // p292Nj.InterfaceC4107j
    public final boolean isActive() {
        return f13812g.get(this) instanceof InterfaceC4049E0;
    }

    @Override // p292Nj.AbstractC4083W
    /* JADX INFO: renamed from: j */
    public final Object mo6198j() {
        return f13812g.get(this);
    }

    /* JADX INFO: renamed from: k */
    public final void m6238k(InterfaceC4105i interfaceC4105i, Throwable th2) {
        try {
            interfaceC4105i.mo6206a(th2);
        } catch (Throwable th3) {
            C4048E.m6138a(this.f13815e, new C4131v("Exception in invokeOnCancellation handler for " + this, th3));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l */
    public final <R> void m6239l(InterfaceC21238q<? super Throwable, ? super R, ? super InterfaceC18310e, Unit> interfaceC21238q, Throwable th2, R r10) {
        InterfaceC18310e interfaceC18310e = this.f13815e;
        try {
            interfaceC21238q.invoke(th2, r10, interfaceC18310e);
        } catch (Throwable th3) {
            C4048E.m6138a(interfaceC18310e, new C4131v("Exception in resume onCancellation handler for " + this, th3));
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m6240m(AbstractC6895v<?> abstractC6895v, Throwable th2) {
        InterfaceC18310e interfaceC18310e = this.f13815e;
        int i10 = f13811f.get(this) & 536870911;
        if (i10 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            abstractC6895v.mo6975h(i10, interfaceC18310e);
        } catch (Throwable th3) {
            C4048E.m6138a(interfaceC18310e, new C4131v("Exception in invokeOnCancellation handler for " + this, th3));
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m6241n() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13813h;
        InterfaceC4090a0 interfaceC4090a0 = (InterfaceC4090a0) atomicReferenceFieldUpdater.get(this);
        if (interfaceC4090a0 == null) {
            return;
        }
        interfaceC4090a0.dispose();
        atomicReferenceFieldUpdater.set(this, C4047D0.f13736a);
    }

    /* JADX INFO: renamed from: o */
    public final void m6242o(int i10) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i11;
        do {
            atomicIntegerFieldUpdater = f13811f;
            i11 = atomicIntegerFieldUpdater.get(this);
            int i12 = i11 >> 29;
            if (i12 != 0) {
                if (i12 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                boolean z10 = i10 == 4;
                Continuation<T> continuation = this.f13814d;
                if (!z10 && (continuation instanceof C6880g)) {
                    boolean z11 = i10 == 1 || i10 == 2;
                    int i13 = this.f13766c;
                    if (z11 == (i13 == 1 || i13 == 2)) {
                        C6880g c6880g = (C6880g) continuation;
                        AbstractC4044C abstractC4044C = c6880g.f23219d;
                        InterfaceC18310e context = c6880g.f23220e.getContext();
                        if (C6881h.m9251c(abstractC4044C, context)) {
                            C6881h.m9250b(abstractC4044C, context, this);
                            return;
                        }
                        AbstractC4098e0 abstractC4098e0M6172a = C4067N0.m6172a();
                        if (abstractC4098e0M6172a.f13791b >= 4294967296L) {
                            abstractC4098e0M6172a.m6208A0(this);
                            return;
                        }
                        abstractC4098e0M6172a.m6209D0(true);
                        try {
                            C2430b.m3833g(this, continuation, true);
                            do {
                            } while (abstractC4098e0M6172a.m6211M0());
                        } catch (Throwable th2) {
                            try {
                                m6197i(th2);
                            } finally {
                                abstractC4098e0M6172a.m6212z0(true);
                            }
                        }
                        return;
                    }
                }
                C2430b.m3833g(this, continuation, z10);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, C16311C.BUFFER_FLAG_ENCRYPTED + (536870911 & i11)));
    }

    /* JADX INFO: renamed from: p */
    public Throwable mo6243p(C4136x0 c4136x0) {
        return c4136x0.mo6134i();
    }

    @Override // p292Nj.InterfaceC4107j
    /* JADX INFO: renamed from: q */
    public final boolean mo6231q(Throwable th2) {
        Throwable cancellationException;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13812g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof InterfaceC4049E0)) {
                return false;
            }
            boolean z10 = (obj instanceof InterfaceC4105i) || (obj instanceof AbstractC6895v);
            if (th2 == null) {
                cancellationException = new CancellationException("Continuation " + this + " was cancelled normally");
            } else {
                cancellationException = th2;
            }
            C4115n c4115n = new C4115n(cancellationException, z10);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, c4115n)) {
                    InterfaceC4049E0 interfaceC4049E0 = (InterfaceC4049E0) obj;
                    if (interfaceC4049E0 instanceof InterfaceC4105i) {
                        m6238k((InterfaceC4105i) obj, th2);
                    } else if (interfaceC4049E0 instanceof AbstractC6895v) {
                        m6240m((AbstractC6895v) obj, th2);
                    }
                    if (!m6250x()) {
                        m6241n();
                    }
                    m6242o(this.f13766c);
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    /* JADX INFO: renamed from: r */
    public final Object m6244r() throws Throwable {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i10;
        boolean zM6250x = m6250x();
        do {
            atomicIntegerFieldUpdater = f13811f;
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                if (zM6250x) {
                    m6234A();
                }
                Object obj = f13812g.get(this);
                if (obj instanceof C4129u) {
                    throw ((C4129u) obj).f13836a;
                }
                int i12 = this.f13766c;
                if (i12 == 1 || i12 == 2) {
                    InterfaceC4124r0 interfaceC4124r0 = (InterfaceC4124r0) this.f13815e.get(InterfaceC4124r0.a.f13827a);
                    if (interfaceC4124r0 != null && !interfaceC4124r0.isActive()) {
                        CancellationException cancellationExceptionMo6134i = interfaceC4124r0.mo6134i();
                        mo6193a(cancellationExceptionMo6134i);
                        throw cancellationExceptionMo6134i;
                    }
                }
                return mo6196h(obj);
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, 536870912 + (536870911 & i10)));
        if (((InterfaceC4090a0) f13813h.get(this)) == null) {
            m6246t();
        }
        if (zM6250x) {
            m6234A();
        }
        return EnumC18475a.COROUTINE_SUSPENDED;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Throwable thM11032a = C8540q.m11032a(obj);
        if (thM11032a != null) {
            obj = new C4129u(thM11032a, false);
        }
        m6235B(obj, this.f13766c, null);
    }

    /* JADX INFO: renamed from: s */
    public final void m6245s() {
        InterfaceC4090a0 interfaceC4090a0M6246t = m6246t();
        if (interfaceC4090a0M6246t != null && m6249w()) {
            interfaceC4090a0M6246t.dispose();
            f13813h.set(this, C4047D0.f13736a);
        }
    }

    /* JADX INFO: renamed from: t */
    public final InterfaceC4090a0 m6246t() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        InterfaceC4124r0 interfaceC4124r0 = (InterfaceC4124r0) this.f13815e.get(InterfaceC4124r0.a.f13827a);
        if (interfaceC4124r0 == null) {
            return null;
        }
        InterfaceC4090a0 interfaceC4090a0M6268l = C4130u0.m6268l(interfaceC4124r0, new C4117o(this));
        do {
            atomicReferenceFieldUpdater = f13813h;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, interfaceC4090a0M6268l)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return interfaceC4090a0M6268l;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(mo6251z());
        sb2.append('(');
        sb2.append(C4060K.m6160l(this.f13814d));
        sb2.append("){");
        Object obj = f13812g.get(this);
        if (obj instanceof InterfaceC4049E0) {
            str = "Active";
        } else {
            str = obj instanceof C4115n ? "Cancelled" : "Completed";
        }
        sb2.append(str);
        sb2.append("}@");
        sb2.append(C4060K.m6153e(this));
        return sb2.toString();
    }

    /* JADX INFO: renamed from: u */
    public final void m6247u(InterfaceC21233l<? super Throwable, Unit> interfaceC21233l) {
        m6248v(new InterfaceC4105i.a(interfaceC21233l));
    }

    /* JADX INFO: renamed from: v */
    public final void m6248v(InterfaceC4049E0 interfaceC4049E0) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13812g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C4091b) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, interfaceC4049E0)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            if ((obj instanceof InterfaceC4105i) || (obj instanceof AbstractC6895v)) {
                m6233y(interfaceC4049E0, obj);
                throw null;
            }
            if (obj instanceof C4129u) {
                C4129u c4129u = (C4129u) obj;
                c4129u.getClass();
                if (!C4129u.f13835b.compareAndSet(c4129u, 0, 1)) {
                    m6233y(interfaceC4049E0, obj);
                    throw null;
                }
                if (obj instanceof C4115n) {
                    if (obj == null) {
                        c4129u = null;
                    }
                    Throwable th2 = c4129u != null ? c4129u.f13836a : null;
                    if (interfaceC4049E0 instanceof InterfaceC4105i) {
                        m6238k((InterfaceC4105i) interfaceC4049E0, th2);
                        return;
                    } else {
                        C19981l.m26523e(interfaceC4049E0, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                        m6240m((AbstractC6895v) interfaceC4049E0, th2);
                        return;
                    }
                }
                return;
            }
            if (!(obj instanceof C4127t)) {
                if (interfaceC4049E0 instanceof AbstractC6895v) {
                    return;
                }
                C19981l.m26523e(interfaceC4049E0, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                C4127t c4127t = new C4127t(obj, (InterfaceC4105i) interfaceC4049E0, (InterfaceC21238q) null, (CancellationException) null, 28);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c4127t)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            C4127t c4127t2 = (C4127t) obj;
            if (c4127t2.f13830b != null) {
                m6233y(interfaceC4049E0, obj);
                throw null;
            }
            if (interfaceC4049E0 instanceof AbstractC6895v) {
                return;
            }
            C19981l.m26523e(interfaceC4049E0, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
            InterfaceC4105i interfaceC4105i = (InterfaceC4105i) interfaceC4049E0;
            Throwable th3 = c4127t2.f13833e;
            if (th3 != null) {
                m6238k(interfaceC4105i, th3);
                return;
            }
            C4127t c4127tM6254a = C4127t.m6254a(c4127t2, interfaceC4105i, null, 29);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c4127tM6254a)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                }
            }
            return;
        }
    }

    /* JADX INFO: renamed from: w */
    public final boolean m6249w() {
        return !(f13812g.get(this) instanceof InterfaceC4049E0);
    }

    /* JADX INFO: renamed from: x */
    public final boolean m6250x() {
        if (this.f13766c != 2) {
            return false;
        }
        Continuation<T> continuation = this.f13814d;
        C19981l.m26523e(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return C6880g.f23218h.get((C6880g) continuation) != null;
    }

    /* JADX INFO: renamed from: z */
    public String mo6251z() {
        return "CancellableContinuation";
    }
}
