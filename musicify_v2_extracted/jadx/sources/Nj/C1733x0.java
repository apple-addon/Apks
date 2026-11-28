package Nj;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.InterfaceC2824d;

/* JADX INFO: renamed from: Nj.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC2824d
public class C1733x0 implements InterfaceC1721r0, F0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f13666a = AtomicReferenceFieldUpdater.newUpdater(C1733x0.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f13667b = AtomicReferenceFieldUpdater.newUpdater(C1733x0.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: Nj.x0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends C1709l<T> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final C1733x0 f13668j;

        public a(Continuation<? super T> continuation, C1733x0 c1733x0) {
            super(1, continuation);
            this.f13668j = c1733x0;
        }

        @Override // Nj.C1709l
        public final Throwable p(C1733x0 c1733x0) {
            Throwable thC;
            C1733x0 c1733x1 = this.f13668j;
            c1733x1.getClass();
            Object obj = C1733x0.f13666a.get(c1733x1);
            if (!(obj instanceof c) || (thC = ((c) obj).c()) == null) {
                return obj instanceof C1726u ? ((C1726u) obj).f13662a : c1733x0.i();
            }
            return thC;
        }

        @Override // Nj.C1709l
        public final String z() {
            return "AwaitContinuation";
        }
    }

    /* JADX INFO: renamed from: Nj.x0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC1731w0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final C1733x0 f13669e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final c f13670f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final C1719q f13671g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Object f13672h;

        public b(C1733x0 c1733x0, c cVar, C1719q c1719q, Object obj) {
            this.f13669e = c1733x0;
            this.f13670f = cVar;
            this.f13671g = c1719q;
            this.f13672h = obj;
        }

        @Override // Nj.AbstractC1731w0
        public final boolean i() {
            return false;
        }

        @Override // Nj.AbstractC1731w0
        public final void j(Throwable th2) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C1733x0.f13666a;
            C1733x0 c1733x0 = this.f13669e;
            c1733x0.getClass();
            C1719q c1719q = this.f13671g;
            C1719q c1719qP0 = C1733x0.p0(c1719q);
            c cVar = this.f13670f;
            Object obj = this.f13672h;
            if (c1719qP0 == null || !c1733x0.y0(cVar, c1719qP0, obj)) {
                cVar.f13676a.c(new Uj.k(2), 2);
                C1719q c1719qP1 = C1733x0.p0(c1719q);
                if (c1719qP1 == null || !c1733x0.y0(cVar, c1719qP1, obj)) {
                    c1733x0.K(c1733x0.X(cVar, obj));
                }
            }
        }
    }

    /* JADX INFO: renamed from: Nj.x0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC1712m0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ AtomicIntegerFieldUpdater f13673b = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isCompleting$volatile");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ AtomicReferenceFieldUpdater f13674c = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_rootCause$volatile");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ AtomicReferenceFieldUpdater f13675d = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_exceptionsHolder$volatile");
        private volatile /* synthetic */ Object _exceptionsHolder$volatile;
        private volatile /* synthetic */ int _isCompleting$volatile = 0;
        private volatile /* synthetic */ Object _rootCause$volatile;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final B0 f13676a;

        public c(B0 b10, Throwable th2) {
            this.f13676a = b10;
            this._rootCause$volatile = th2;
        }

        public final void a(Throwable th2) {
            Throwable thC = c();
            if (thC == null) {
                f13674c.set(this, th2);
                return;
            }
            if (th2 == thC) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13675d;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                atomicReferenceFieldUpdater.set(this, th2);
                return;
            }
            if (!(obj instanceof Throwable)) {
                if (obj instanceof ArrayList) {
                    ((ArrayList) obj).add(th2);
                    return;
                } else {
                    throw new IllegalStateException(("State is " + obj).toString());
                }
            }
            if (th2 == obj) {
                return;
            }
            ArrayList arrayList = new ArrayList(4);
            arrayList.add(obj);
            arrayList.add(th2);
            atomicReferenceFieldUpdater.set(this, arrayList);
        }

        @Override // Nj.InterfaceC1712m0
        public final B0 b() {
            return this.f13676a;
        }

        public final Throwable c() {
            return (Throwable) f13674c.get(this);
        }

        public final boolean d() {
            return c() != null;
        }

        public final ArrayList e(Throwable th2) {
            ArrayList arrayList;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13675d;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                arrayList = new ArrayList(4);
            } else if (obj instanceof Throwable) {
                ArrayList arrayList2 = new ArrayList(4);
                arrayList2.add(obj);
                arrayList = arrayList2;
            } else {
                if (!(obj instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + obj).toString());
                }
                arrayList = (ArrayList) obj;
            }
            Throwable thC = c();
            if (thC != null) {
                arrayList.add(0, thC);
            }
            if (th2 != null && !th2.equals(thC)) {
                arrayList.add(th2);
            }
            atomicReferenceFieldUpdater.set(this, y0.f13683e);
            return arrayList;
        }

        @Override // Nj.InterfaceC1712m0
        public final boolean isActive() {
            return c() == null;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Finishing[cancelling=");
            sb2.append(d());
            sb2.append(", completing=");
            sb2.append(f13673b.get(this) == 1);
            sb2.append(", rootCause=");
            sb2.append(c());
            sb2.append(", exceptions=");
            sb2.append(f13675d.get(this));
            sb2.append(", list=");
            sb2.append(this.f13676a);
            sb2.append(']');
            return sb2.toString();
        }
    }

    public C1733x0(boolean z10) {
        this._state$volatile = z10 ? y0.f13685g : y0.f13684f;
    }

    public static C1719q p0(Uj.m mVar) {
        while (mVar.g()) {
            Uj.m mVarD = mVar.d();
            if (mVarD == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Uj.m.f22944b;
                Object obj = atomicReferenceFieldUpdater.get(mVar);
                while (true) {
                    mVar = (Uj.m) obj;
                    if (!mVar.g()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(mVar);
                }
            } else {
                mVar = mVarD;
            }
        }
        while (true) {
            mVar = mVar.f();
            if (!mVar.g()) {
                if (mVar instanceof C1719q) {
                    return (C1719q) mVar;
                }
                if (mVar instanceof B0) {
                    return null;
                }
            }
        }
    }

    public static String w0(Object obj) {
        if (!(obj instanceof c)) {
            if (obj instanceof InterfaceC1712m0) {
                return ((InterfaceC1712m0) obj).isActive() ? "Active" : "New";
            }
            return obj instanceof C1726u ? "Cancelled" : "Completed";
        }
        c cVar = (c) obj;
        if (cVar.d()) {
            return "Cancelling";
        }
        return c.f13673b.get(cVar) == 1 ? "Completing" : "Active";
    }

    @Override // Nj.InterfaceC1721r0
    public final InterfaceC1688a0 G(p308oi.l<? super Throwable, Unit> lVar) {
        return k0(true, new C1720q0(lVar));
    }

    @Override // Nj.InterfaceC1721r0
    public final Object L(Continuation<? super Unit> continuation) throws Throwable {
        Object obj;
        do {
            obj = f13666a.get(this);
            if (!(obj instanceof InterfaceC1712m0)) {
                C1727u0.i(continuation.getContext());
                return Unit.f62964a;
            }
        } while (v0(obj) < 0);
        C1709l c1709l = new C1709l(1, com.apple.android.music.library3.W.c(continuation));
        c1709l.s();
        c1709l.v(new C1690b0(C1727u0.l(this, new H0(c1709l))));
        Object objR = c1709l.r();
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        if (objR != aVar) {
            objR = Unit.f62964a;
        }
        return objR == aVar ? objR : Unit.f62964a;
    }

    public void M(Object obj) {
        K(obj);
    }

    public final Object O(Continuation<Object> continuation) throws Throwable {
        Object obj;
        do {
            obj = f13666a.get(this);
            if (!(obj instanceof InterfaceC1712m0)) {
                if (obj instanceof C1726u) {
                    throw ((C1726u) obj).f13662a;
                }
                return y0.a(obj);
            }
        } while (v0(obj) < 0);
        a aVar = new a(com.apple.android.music.library3.W.c(continuation), this);
        aVar.s();
        aVar.v(new C1690b0(C1727u0.l(this, new G0(aVar))));
        Object objR = aVar.r();
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        return objR;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0047 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:101:? A[LOOP:2: B:59:0x00bf->B:101:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x0041 A[PHI: r0
      0x0041: PHI (r0v1 java.lang.Object) = (r0v0 java.lang.Object), (r0v11 java.lang.Object) binds: [B:3:0x0008, B:16:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x0045  */
    /* JADX WARN: Code duplicated, block: B:26:0x0062  */
    /* JADX WARN: Code duplicated, block: B:27:0x0064  */
    /* JADX WARN: Code duplicated, block: B:29:0x0067 A[Catch: all -> 0x007f, TRY_LEAVE, TryCatch #0 {all -> 0x007f, blocks: (B:24:0x0052, B:29:0x0067, B:32:0x006d, B:40:0x0087, B:36:0x007a, B:39:0x0081), top: B:84:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x006d A[Catch: all -> 0x007f, TRY_ENTER, TryCatch #0 {all -> 0x007f, blocks: (B:24:0x0052, B:29:0x0067, B:32:0x006d, B:40:0x0087, B:36:0x007a, B:39:0x0081), top: B:84:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0078 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x007a A[Catch: all -> 0x007f, TryCatch #0 {all -> 0x007f, blocks: (B:24:0x0052, B:29:0x0067, B:32:0x006d, B:40:0x0087, B:36:0x007a, B:39:0x0081), top: B:84:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0090  */
    /* JADX WARN: Code duplicated, block: B:45:0x0094  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:81:0x0112 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:82:0x0113  */
    /* JADX WARN: Code duplicated, block: B:84:0x0052 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0100 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0051 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x00c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x00e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x00e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x00b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0047 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0047 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x0045, please report this as an issue */
    public final boolean P(Object obj) {
        Throwable thW;
        Object obj2;
        c cVar;
        boolean z10;
        Throwable thC;
        Uj.y yVar;
        InterfaceC1712m0 interfaceC1712m0;
        B0 b0G0;
        c cVar2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object objX0;
        Object objX1 = y0.f13679a;
        if (b0()) {
            do {
                Object obj3 = f13666a.get(this);
                if (obj3 instanceof InterfaceC1712m0) {
                    if (obj3 instanceof c) {
                        c cVar3 = (c) obj3;
                        cVar3.getClass();
                        if (c.f13673b.get(cVar3) == 1) {
                        }
                    }
                    objX1 = x0(obj3, new C1726u(W(obj), false));
                }
                objX1 = y0.f13679a;
                break;
            } while (objX1 == y0.f13681c);
            if (objX1 != y0.f13680b) {
                if (objX1 == y0.f13679a) {
                    thW = null;
                    loop1: while (true) {
                        obj2 = f13666a.get(this);
                        if (obj2 instanceof c) {
                            synchronized (obj2) {
                                try {
                                    cVar = (c) obj2;
                                    cVar.getClass();
                                    if (c.f13675d.get(cVar) == y0.f13683e) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    if (z10) {
                                        yVar = y0.f13682d;
                                    } else {
                                        boolean zD = ((c) obj2).d();
                                        if (obj == null || !zD) {
                                            if (thW == null) {
                                                thW = W(obj);
                                            }
                                            ((c) obj2).a(thW);
                                        }
                                        thC = zD ? null : ((c) obj2).c();
                                        if (thC != null) {
                                            q0(((c) obj2).f13676a, thC);
                                        }
                                        yVar = y0.f13679a;
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        } else if (obj2 instanceof InterfaceC1712m0) {
                            if (thW == null) {
                                thW = W(obj);
                            }
                            interfaceC1712m0 = (InterfaceC1712m0) obj2;
                            if (interfaceC1712m0.isActive()) {
                                b0G0 = g0(interfaceC1712m0);
                                if (b0G0 == null) {
                                    continue;
                                } else {
                                    cVar2 = new c(b0G0, thW);
                                    while (true) {
                                        atomicReferenceFieldUpdater = f13666a;
                                        if (atomicReferenceFieldUpdater.compareAndSet(this, interfaceC1712m0, cVar2)) {
                                            q0(b0G0, thW);
                                            yVar = y0.f13679a;
                                        } else if (atomicReferenceFieldUpdater.get(this) != interfaceC1712m0) {
                                        }
                                    }
                                }
                            } else {
                                objX0 = x0(obj2, new C1726u(thW, false));
                                if (objX0 != y0.f13679a) {
                                    throw new IllegalStateException(("Cannot happen in " + obj2).toString());
                                }
                                if (objX0 != y0.f13681c) {
                                    objX1 = objX0;
                                    break;
                                }
                            }
                        } else {
                            yVar = y0.f13682d;
                        }
                        objX1 = yVar;
                        break;
                    }
                }
                if (objX1 != y0.f13679a && objX1 != y0.f13680b) {
                    if (objX1 == y0.f13682d) {
                        return false;
                    }
                    K(objX1);
                    return true;
                }
            }
        } else {
            if (objX1 == y0.f13679a) {
                thW = null;
                loop1: while (true) {
                    obj2 = f13666a.get(this);
                    if (obj2 instanceof c) {
                        synchronized (obj2) {
                            cVar = (c) obj2;
                            cVar.getClass();
                            if (c.f13675d.get(cVar) == y0.f13683e) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z10) {
                                yVar = y0.f13682d;
                            } else {
                                boolean zD2 = ((c) obj2).d();
                                if (obj == null) {
                                    if (thW == null) {
                                        thW = W(obj);
                                    }
                                    ((c) obj2).a(thW);
                                } else {
                                    if (thW == null) {
                                        thW = W(obj);
                                    }
                                    ((c) obj2).a(thW);
                                }
                                if (zD2) {
                                }
                                if (thC != null) {
                                    q0(((c) obj2).f13676a, thC);
                                }
                                yVar = y0.f13679a;
                            }
                        }
                    } else if (obj2 instanceof InterfaceC1712m0) {
                        if (thW == null) {
                            thW = W(obj);
                        }
                        interfaceC1712m0 = (InterfaceC1712m0) obj2;
                        if (interfaceC1712m0.isActive()) {
                            b0G0 = g0(interfaceC1712m0);
                            if (b0G0 == null) {
                                continue;
                            } else {
                                cVar2 = new c(b0G0, thW);
                                while (true) {
                                    atomicReferenceFieldUpdater = f13666a;
                                    if (atomicReferenceFieldUpdater.compareAndSet(this, interfaceC1712m0, cVar2)) {
                                        q0(b0G0, thW);
                                        yVar = y0.f13679a;
                                    } else if (atomicReferenceFieldUpdater.get(this) != interfaceC1712m0) {
                                    }
                                }
                            }
                        } else {
                            objX0 = x0(obj2, new C1726u(thW, false));
                            if (objX0 != y0.f13679a) {
                                throw new IllegalStateException(("Cannot happen in " + obj2).toString());
                            }
                            if (objX0 != y0.f13681c) {
                                objX1 = objX0;
                                break;
                            }
                        }
                    } else {
                        yVar = y0.f13682d;
                    }
                    objX1 = yVar;
                    break;
                }
            }
            if (objX1 != y0.f13679a) {
                if (objX1 == y0.f13682d) {
                    return false;
                }
                K(objX1);
                return true;
            }
        }
        return true;
    }

    public void Q(CancellationException cancellationException) {
        P(cancellationException);
    }

    public final boolean R(Throwable th2) {
        if (!l0()) {
            boolean z10 = th2 instanceof CancellationException;
            InterfaceC1717p interfaceC1717p = (InterfaceC1717p) f13667b.get(this);
            if (interfaceC1717p == null || interfaceC1717p == D0.f13562a) {
                return z10;
            }
            return interfaceC1717p.a(th2) || z10;
        }
        return true;
    }

    @Override // Nj.InterfaceC1721r0
    public final InterfaceC1688a0 S(boolean z10, boolean z11, C1729v0 c1729v0) {
        return k0(z11, z10 ? new C1718p0(c1729v0) : new C1720q0(c1729v0));
    }

    public String T() {
        return "Job was cancelled";
    }

    public boolean U(Throwable th2) {
        if (th2 instanceof CancellationException) {
            return true;
        }
        return P(th2) && a0();
    }

    public final void V(InterfaceC1712m0 interfaceC1712m0, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13667b;
        InterfaceC1717p interfaceC1717p = (InterfaceC1717p) atomicReferenceFieldUpdater.get(this);
        if (interfaceC1717p != null) {
            interfaceC1717p.dispose();
            atomicReferenceFieldUpdater.set(this, D0.f13562a);
        }
        C1728v c1728v = null;
        C1726u c1726u = obj instanceof C1726u ? (C1726u) obj : null;
        Throwable th2 = c1726u != null ? c1726u.f13662a : null;
        if (interfaceC1712m0 instanceof AbstractC1731w0) {
            try {
                ((AbstractC1731w0) interfaceC1712m0).j(th2);
                return;
            } catch (Throwable th3) {
                i0(new C1728v("Exception in completion handler " + interfaceC1712m0 + " for " + this, th3));
                return;
            }
        }
        B0 b0B = interfaceC1712m0.b();
        if (b0B != null) {
            b0B.c(new Uj.k(1), 1);
            Object obj2 = Uj.m.f22943a.get(b0B);
            kotlin.jvm.internal.l.e(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            for (Uj.m mVarF = (Uj.m) obj2; !mVarF.equals(b0B); mVarF = mVarF.f()) {
                if (mVarF instanceof AbstractC1731w0) {
                    try {
                        ((AbstractC1731w0) mVarF).j(th2);
                    } catch (Throwable th4) {
                        if (c1728v != null) {
                            L0.a.g(c1728v, th4);
                        } else {
                            c1728v = new C1728v("Exception in completion handler " + mVarF + " for " + this, th4);
                            Unit unit = Unit.f62964a;
                        }
                    }
                }
            }
            if (c1728v != null) {
                i0(c1728v);
            }
        }
    }

    public final Throwable W(Object obj) {
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th2 = (Throwable) obj;
            return th2 == null ? new C1723s0(T(), null, this) : th2;
        }
        kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((F0) obj).w();
    }

    public final Object X(c cVar, Object obj) {
        Throwable thZ;
        C1726u c1726u = obj instanceof C1726u ? (C1726u) obj : null;
        Throwable th2 = c1726u != null ? c1726u.f13662a : null;
        synchronized (cVar) {
            cVar.d();
            ArrayList<Throwable> arrayListE = cVar.e(th2);
            thZ = Z(cVar, arrayListE);
            if (thZ != null && arrayListE.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListE.size()));
                for (Throwable th3 : arrayListE) {
                    if (th3 != thZ && th3 != thZ && !(th3 instanceof CancellationException) && setNewSetFromMap.add(th3)) {
                        L0.a.g(thZ, th3);
                    }
                }
            }
        }
        if (thZ != null && thZ != th2) {
            obj = new C1726u(thZ, false);
        }
        if (thZ != null && (R(thZ) || h0(thZ))) {
            kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            C1726u.f13661b.compareAndSet((C1726u) obj, 0, 1);
        }
        r0(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13666a;
        Object c1714n0 = obj instanceof InterfaceC1712m0 ? new C1714n0((InterfaceC1712m0) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, cVar, c1714n0) && atomicReferenceFieldUpdater.get(this) == cVar) {
        }
        V(cVar, obj);
        return obj;
    }

    public final Object Y() throws Throwable {
        Object obj = f13666a.get(this);
        if (obj instanceof InterfaceC1712m0) {
            throw new IllegalStateException("This job has not completed yet");
        }
        if (obj instanceof C1726u) {
            throw ((C1726u) obj).f13662a;
        }
        return y0.a(obj);
    }

    public final Throwable Z(c cVar, ArrayList arrayList) {
        Object next;
        Object obj = null;
        if (arrayList.isEmpty()) {
            if (cVar.d()) {
                return new C1723s0(T(), null, this);
            }
            return null;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Throwable) next) instanceof CancellationException);
        Throwable th2 = (Throwable) next;
        if (th2 != null) {
            return th2;
        }
        Throwable th3 = (Throwable) arrayList.get(0);
        if (th3 instanceof Q0) {
            for (Object obj2 : arrayList) {
                Throwable th4 = (Throwable) obj2;
                if (th4 != th3 && (th4 instanceof Q0)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th5 = (Throwable) obj;
            if (th5 != null) {
                return th5;
            }
        }
        return th3;
    }

    @Override // Nj.InterfaceC1721r0
    public void a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new C1723s0(T(), null, this);
        }
        Q(cancellationException);
    }

    public boolean a0() {
        return true;
    }

    public boolean b0() {
        return this instanceof C1722s;
    }

    public Object c() {
        return Y();
    }

    @Override // Nj.InterfaceC1721r0
    public final boolean e0() {
        Object obj = f13666a.get(this);
        if (obj instanceof C1726u) {
            return true;
        }
        return (obj instanceof c) && ((c) obj).d();
    }

    @Override // p108ei.e
    public final <R> R fold(R r10, p308oi.p<? super R, ? super ei.e.a, ? extends R> pVar) {
        return pVar.invoke(r10, this);
    }

    public final B0 g0(InterfaceC1712m0 interfaceC1712m0) {
        B0 b0B = interfaceC1712m0.b();
        if (b0B != null) {
            return b0B;
        }
        if (interfaceC1712m0 instanceof C1694d0) {
            return new B0();
        }
        if (interfaceC1712m0 instanceof AbstractC1731w0) {
            u0((AbstractC1731w0) interfaceC1712m0);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + interfaceC1712m0).toString());
    }

    @Override // p108ei.e
    public final <E extends ei.e.a> E get(ei.e.b<E> bVar) {
        return (E) ei.e.a.C0675a.a(this, bVar);
    }

    @Override // ei.e.a
    public final ei.e.b<?> getKey() {
        return InterfaceC1721r0.a.f13653a;
    }

    public boolean h0(Throwable th2) {
        return false;
    }

    @Override // Nj.InterfaceC1721r0
    public final CancellationException i() {
        CancellationException c1723s0;
        Object obj = f13666a.get(this);
        if (!(obj instanceof c)) {
            if (obj instanceof InterfaceC1712m0) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(obj instanceof C1726u)) {
                return new C1723s0(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th2 = ((C1726u) obj).f13662a;
            c1723s0 = th2 instanceof CancellationException ? (CancellationException) th2 : null;
            return c1723s0 == null ? new C1723s0(T(), th2, this) : c1723s0;
        }
        Throwable thC = ((c) obj).c();
        if (thC == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        c1723s0 = thC instanceof CancellationException ? (CancellationException) thC : null;
        if (c1723s0 == null) {
            if (strConcat == null) {
                strConcat = T();
            }
            c1723s0 = new C1723s0(strConcat, thC, this);
        }
        return c1723s0;
    }

    @Override // Nj.InterfaceC1721r0
    public boolean isActive() {
        Object obj = f13666a.get(this);
        return (obj instanceof InterfaceC1712m0) && ((InterfaceC1712m0) obj).isActive();
    }

    public final void j0(InterfaceC1721r0 interfaceC1721r0) {
        D0 d10 = D0.f13562a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13667b;
        if (interfaceC1721r0 == null) {
            atomicReferenceFieldUpdater.set(this, d10);
            return;
        }
        interfaceC1721r0.start();
        InterfaceC1717p interfaceC1717pP = interfaceC1721r0.p(this);
        atomicReferenceFieldUpdater.set(this, interfaceC1717pP);
        if (z()) {
            interfaceC1717pP.dispose();
            atomicReferenceFieldUpdater.set(this, d10);
        }
    }

    public final InterfaceC1688a0 k0(boolean z10, AbstractC1731w0 abstractC1731w0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        boolean z11;
        boolean zC;
        abstractC1731w0.f13664d = this;
        loop0: while (true) {
            atomicReferenceFieldUpdater = f13666a;
            Object obj = atomicReferenceFieldUpdater.get(this);
            boolean z12 = obj instanceof C1694d0;
            D0 d10 = D0.f13562a;
            z11 = true;
            if (!z12) {
                if (!(obj instanceof InterfaceC1712m0)) {
                    z11 = false;
                    break;
                }
                InterfaceC1712m0 interfaceC1712m0 = (InterfaceC1712m0) obj;
                B0 b0B = interfaceC1712m0.b();
                if (b0B == null) {
                    kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    u0((AbstractC1731w0) obj);
                } else {
                    if (abstractC1731w0.i()) {
                        c cVar = interfaceC1712m0 instanceof c ? (c) interfaceC1712m0 : null;
                        Throwable thC = cVar != null ? cVar.c() : null;
                        if (thC == null) {
                            zC = b0B.c(abstractC1731w0, 5);
                        } else if (z10) {
                            abstractC1731w0.j(thC);
                            return d10;
                        }
                    } else {
                        zC = b0B.c(abstractC1731w0, 1);
                    }
                    if (zC) {
                        break;
                    }
                }
            } else {
                C1694d0 c1694d0 = (C1694d0) obj;
                if (c1694d0.f13613a) {
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj, abstractC1731w0)) {
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj);
                } else {
                    t0(c1694d0);
                }
            }
            return d10;
        }
        if (z11) {
            return abstractC1731w0;
        }
        if (z10) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            C1726u c1726u = obj2 instanceof C1726u ? (C1726u) obj2 : null;
            abstractC1731w0.j(c1726u != null ? c1726u.f13662a : null);
        }
        return d10;
    }

    public boolean l0() {
        return this instanceof C1695e;
    }

    public final boolean m0(Object obj) {
        Object objX0;
        do {
            objX0 = x0(f13666a.get(this), obj);
            if (objX0 == y0.f13679a) {
                return false;
            }
            if (objX0 == y0.f13680b) {
                return true;
            }
        } while (objX0 == y0.f13681c);
        K(objX0);
        return true;
    }

    @Override // p108ei.e
    public final p108ei.e minusKey(ei.e.b<?> bVar) {
        return ei.e.a.C0675a.b(this, bVar);
    }

    public final Object n0(Object obj) {
        Object objX0;
        do {
            objX0 = x0(f13666a.get(this), obj);
            if (objX0 == y0.f13679a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                C1726u c1726u = obj instanceof C1726u ? (C1726u) obj : null;
                throw new IllegalStateException(str, c1726u != null ? c1726u.f13662a : null);
            }
        } while (objX0 == y0.f13681c);
        return objX0;
    }

    public String o0() {
        return getClass().getSimpleName();
    }

    @Override // Nj.InterfaceC1721r0
    public final InterfaceC1717p p(C1733x0 c1733x0) {
        C1719q c1719q = new C1719q(c1733x0);
        c1719q.f13664d = this;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13666a;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C1694d0) {
                C1694d0 c1694d0 = (C1694d0) obj;
                if (c1694d0.f13613a) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c1719q)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                        }
                    }
                    break loop0;
                }
                t0(c1694d0);
            } else {
                boolean z10 = obj instanceof InterfaceC1712m0;
                D0 d10 = D0.f13562a;
                Throwable thC = null;
                if (!z10) {
                    Object obj2 = atomicReferenceFieldUpdater.get(this);
                    C1726u c1726u = obj2 instanceof C1726u ? (C1726u) obj2 : null;
                    c1719q.j(c1726u != null ? c1726u.f13662a : null);
                    return d10;
                }
                B0 b0B = ((InterfaceC1712m0) obj).b();
                if (b0B != null) {
                    if (b0B.c(c1719q, 7)) {
                        break;
                    }
                    boolean zC = b0B.c(c1719q, 3);
                    Object obj3 = atomicReferenceFieldUpdater.get(this);
                    if (obj3 instanceof c) {
                        thC = ((c) obj3).c();
                    } else {
                        C1726u c1726u2 = obj3 instanceof C1726u ? (C1726u) obj3 : null;
                        if (c1726u2 != null) {
                            thC = c1726u2.f13662a;
                        }
                    }
                    c1719q.j(thC);
                    if (zC) {
                        break;
                    }
                    return d10;
                }
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                u0((AbstractC1731w0) obj);
            }
        }
        return c1719q;
    }

    @Override // p108ei.e
    public final p108ei.e plus(p108ei.e eVar) {
        return ei.e.a.C0675a.c(this, eVar);
    }

    public final void q0(B0 b10, Throwable th2) {
        b10.c(new Uj.k(4), 4);
        Object obj = Uj.m.f22943a.get(b10);
        kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        C1728v c1728v = null;
        for (Uj.m mVarF = (Uj.m) obj; !mVarF.equals(b10); mVarF = mVarF.f()) {
            if ((mVarF instanceof AbstractC1731w0) && ((AbstractC1731w0) mVarF).i()) {
                try {
                    ((AbstractC1731w0) mVarF).j(th2);
                } catch (Throwable th3) {
                    if (c1728v != null) {
                        L0.a.g(c1728v, th3);
                    } else {
                        c1728v = new C1728v("Exception in completion handler " + mVarF + " for " + this, th3);
                        Unit unit = Unit.f62964a;
                    }
                }
            }
        }
        if (c1728v != null) {
            i0(c1728v);
        }
        R(th2);
    }

    @Override // Nj.InterfaceC1721r0
    public final boolean start() {
        int iV0;
        do {
            iV0 = v0(f13666a.get(this));
            if (iV0 == 0) {
                return false;
            }
        } while (iV0 != 1);
        return true;
    }

    public final void t0(C1694d0 c1694d0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        B0 b10 = new B0();
        Object c1710l0 = b10;
        if (!c1694d0.f13613a) {
            c1710l0 = new C1710l0(b10);
        }
        do {
            atomicReferenceFieldUpdater = f13666a;
            if (atomicReferenceFieldUpdater.compareAndSet(this, c1694d0, c1710l0)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == c1694d0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(o0() + '{' + w0(f13666a.get(this)) + '}');
        sb2.append('@');
        sb2.append(K.e(this));
        return sb2.toString();
    }

    public boolean u(Object obj) {
        return m0(obj);
    }

    public final void u0(AbstractC1731w0 abstractC1731w0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        B0 b10 = new B0();
        abstractC1731w0.getClass();
        Uj.m.f22944b.set(b10, abstractC1731w0);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = Uj.m.f22943a;
        atomicReferenceFieldUpdater2.set(b10, abstractC1731w0);
        loop0: while (atomicReferenceFieldUpdater2.get(abstractC1731w0) == abstractC1731w0) {
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(abstractC1731w0, abstractC1731w0, b10)) {
                    b10.e(abstractC1731w0);
                    break loop0;
                }
            } while (atomicReferenceFieldUpdater2.get(abstractC1731w0) == abstractC1731w0);
        }
        Uj.m mVarF = abstractC1731w0.f();
        do {
            atomicReferenceFieldUpdater = f13666a;
            if (atomicReferenceFieldUpdater.compareAndSet(this, abstractC1731w0, mVarF)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == abstractC1731w0);
    }

    public final int v0(Object obj) {
        boolean z10 = obj instanceof C1694d0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13666a;
        if (z10) {
            if (((C1694d0) obj).f13613a) {
                return 0;
            }
            C1694d0 c1694d0 = y0.f13685g;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c1694d0)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            s0();
            return 1;
        }
        if (!(obj instanceof C1710l0)) {
            return 0;
        }
        B0 b10 = ((C1710l0) obj).f13642a;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, b10)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        s0();
        return 1;
    }

    @Override // Nj.F0
    public final CancellationException w() {
        Throwable thC;
        Object obj = f13666a.get(this);
        if (obj instanceof c) {
            thC = ((c) obj).c();
        } else if (obj instanceof C1726u) {
            thC = ((C1726u) obj).f13662a;
        } else {
            if (obj instanceof InterfaceC1712m0) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + obj).toString());
            }
            thC = null;
        }
        CancellationException cancellationException = thC instanceof CancellationException ? (CancellationException) thC : null;
        return cancellationException == null ? new C1723s0("Parent job is ".concat(w0(obj)), thC, this) : cancellationException;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v4 */
    public final Object x0(Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        if (!(obj instanceof InterfaceC1712m0)) {
            return y0.f13679a;
        }
        if (((obj instanceof C1694d0) || (obj instanceof AbstractC1731w0)) && !(obj instanceof C1719q) && !(obj2 instanceof C1726u)) {
            InterfaceC1712m0 interfaceC1712m0 = (InterfaceC1712m0) obj;
            Object c1714n0 = obj2 instanceof InterfaceC1712m0 ? new C1714n0((InterfaceC1712m0) obj2) : obj2;
            do {
                atomicReferenceFieldUpdater = f13666a;
                if (atomicReferenceFieldUpdater.compareAndSet(this, interfaceC1712m0, c1714n0)) {
                    r0(obj2);
                    V(interfaceC1712m0, obj2);
                    return obj2;
                }
            } while (atomicReferenceFieldUpdater.get(this) == interfaceC1712m0);
            return y0.f13681c;
        }
        InterfaceC1712m0 interfaceC1712m1 = (InterfaceC1712m0) obj;
        B0 b0G0 = g0(interfaceC1712m1);
        if (b0G0 == null) {
            return y0.f13681c;
        }
        c cVar = interfaceC1712m1 instanceof c ? (c) interfaceC1712m1 : null;
        if (cVar == null) {
            cVar = new c(b0G0, null);
        }
        kotlin.jvm.internal.F f10 = new kotlin.jvm.internal.F();
        synchronized (cVar) {
            try {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = c.f13673b;
                if (atomicIntegerFieldUpdater.get(cVar) == 1) {
                    return y0.f13679a;
                }
                atomicIntegerFieldUpdater.set(cVar, 1);
                if (cVar != interfaceC1712m1) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f13666a;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, interfaceC1712m1, cVar)) {
                        if (atomicReferenceFieldUpdater2.get(this) != interfaceC1712m1) {
                            return y0.f13681c;
                        }
                    }
                }
                boolean zD = cVar.d();
                C1726u c1726u = obj2 instanceof C1726u ? (C1726u) obj2 : null;
                if (c1726u != null) {
                    cVar.a(c1726u.f13662a);
                }
                ?? C10 = zD ? 0 : cVar.c();
                f10.f62969a = C10;
                Unit unit = Unit.f62964a;
                if (C10 != 0) {
                    q0(b0G0, C10);
                }
                C1719q c1719qP0 = p0(b0G0);
                if (c1719qP0 != null && y0(cVar, c1719qP0, obj2)) {
                    return y0.f13680b;
                }
                b0G0.c(new Uj.k(2), 2);
                C1719q c1719qP1 = p0(b0G0);
                return (c1719qP1 == null || !y0(cVar, c1719qP1, obj2)) ? X(cVar, obj2) : y0.f13680b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean y0(c cVar, C1719q c1719q, Object obj) {
        do {
            b bVar = new b(this, cVar, c1719q, obj);
            C1733x0 c1733x0 = c1719q.f13651e;
            if ((c1733x0 != null ? c1733x0.k0(false, bVar) : c1733x0.S(false, false, new C1729v0(1, bVar, AbstractC1731w0.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0))) != D0.f13562a) {
                return true;
            }
            c1719q = p0(c1719q);
        } while (c1719q != null);
        return false;
    }

    @Override // Nj.InterfaceC1721r0
    public final boolean z() {
        return !(f13666a.get(this) instanceof InterfaceC1712m0);
    }

    public void s0() {
    }

    public void K(Object obj) {
    }

    public void i0(C1728v c1728v) {
        throw c1728v;
    }

    public void r0(Object obj) {
    }
}
