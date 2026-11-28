package p292Nj;

import ai.InterfaceC8527d;
import com.apple.android.music.library3.C12957W;
import fi.EnumC18475a;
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
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p234L0.C3408a;
import p436Uj.C6884k;
import p436Uj.C6886m;
import p436Uj.C6898y;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Nj.x0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC8527d
public class C4136x0 implements InterfaceC4124r0, InterfaceC4051F0 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f13840a = AtomicReferenceFieldUpdater.newUpdater(C4136x0.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f13841b = AtomicReferenceFieldUpdater.newUpdater(C4136x0.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: Nj.x0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends C4111l<T> {

        /* JADX INFO: renamed from: j */
        public final C4136x0 f13842j;

        public a(Continuation<? super T> continuation, C4136x0 c4136x0) {
            super(1, continuation);
            this.f13842j = c4136x0;
        }

        @Override // p292Nj.C4111l
        /* JADX INFO: renamed from: p */
        public final Throwable mo6243p(C4136x0 c4136x0) {
            Throwable thM6302c;
            C4136x0 c4136x1 = this.f13842j;
            c4136x1.getClass();
            Object obj = C4136x0.f13840a.get(c4136x1);
            if (!(obj instanceof c) || (thM6302c = ((c) obj).m6302c()) == null) {
                return obj instanceof C4129u ? ((C4129u) obj).f13836a : c4136x0.mo6134i();
            }
            return thM6302c;
        }

        @Override // p292Nj.C4111l
        /* JADX INFO: renamed from: z */
        public final String mo6251z() {
            return "AwaitContinuation";
        }
    }

    /* JADX INFO: renamed from: Nj.x0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC4134w0 {

        /* JADX INFO: renamed from: e */
        public final C4136x0 f13843e;

        /* JADX INFO: renamed from: f */
        public final c f13844f;

        /* JADX INFO: renamed from: g */
        public final C4121q f13845g;

        /* JADX INFO: renamed from: h */
        public final Object f13846h;

        public b(C4136x0 c4136x0, c cVar, C4121q c4121q, Object obj) {
            this.f13843e = c4136x0;
            this.f13844f = cVar;
            this.f13845g = c4121q;
            this.f13846h = obj;
        }

        @Override // p292Nj.AbstractC4134w0
        /* JADX INFO: renamed from: i */
        public final boolean mo6140i() {
            return false;
        }

        @Override // p292Nj.AbstractC4134w0
        /* JADX INFO: renamed from: j */
        public final void mo6141j(Throwable th2) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C4136x0.f13840a;
            C4136x0 c4136x0 = this.f13843e;
            c4136x0.getClass();
            C4121q c4121q = this.f13845g;
            C4121q c4121qM6276p0 = C4136x0.m6276p0(c4121q);
            c cVar = this.f13844f;
            Object obj = this.f13846h;
            if (c4121qM6276p0 == null || !c4136x0.m6300y0(cVar, c4121qM6276p0, obj)) {
                cVar.f13850a.m9256c(new C6884k(2), 2);
                C4121q c4121qM6276p1 = C4136x0.m6276p0(c4121q);
                if (c4121qM6276p1 == null || !c4136x0.m6300y0(cVar, c4121qM6276p1, obj)) {
                    c4136x0.mo6192K(c4136x0.m6284X(cVar, obj));
                }
            }
        }
    }

    /* JADX INFO: renamed from: Nj.x0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC4114m0 {

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ AtomicIntegerFieldUpdater f13847b = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isCompleting$volatile");

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ AtomicReferenceFieldUpdater f13848c = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_rootCause$volatile");

        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ AtomicReferenceFieldUpdater f13849d = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_exceptionsHolder$volatile");
        private volatile /* synthetic */ Object _exceptionsHolder$volatile;
        private volatile /* synthetic */ int _isCompleting$volatile = 0;
        private volatile /* synthetic */ Object _rootCause$volatile;

        /* JADX INFO: renamed from: a */
        public final C4043B0 f13850a;

        public c(C4043B0 c4043b0, Throwable th2) {
            this.f13850a = c4043b0;
            this._rootCause$volatile = th2;
        }

        /* JADX INFO: renamed from: a */
        public final void m6301a(Throwable th2) {
            Throwable thM6302c = m6302c();
            if (thM6302c == null) {
                f13848c.set(this, th2);
                return;
            }
            if (th2 == thM6302c) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13849d;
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

        @Override // p292Nj.InterfaceC4114m0
        /* JADX INFO: renamed from: b */
        public final C4043B0 mo6122b() {
            return this.f13850a;
        }

        /* JADX INFO: renamed from: c */
        public final Throwable m6302c() {
            return (Throwable) f13848c.get(this);
        }

        /* JADX INFO: renamed from: d */
        public final boolean m6303d() {
            return m6302c() != null;
        }

        /* JADX INFO: renamed from: e */
        public final ArrayList m6304e(Throwable th2) {
            ArrayList arrayList;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13849d;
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
            Throwable thM6302c = m6302c();
            if (thM6302c != null) {
                arrayList.add(0, thM6302c);
            }
            if (th2 != null && !th2.equals(thM6302c)) {
                arrayList.add(th2);
            }
            atomicReferenceFieldUpdater.set(this, C4138y0.f13857e);
            return arrayList;
        }

        @Override // p292Nj.InterfaceC4114m0
        public final boolean isActive() {
            return m6302c() == null;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Finishing[cancelling=");
            sb2.append(m6303d());
            sb2.append(", completing=");
            sb2.append(f13847b.get(this) == 1);
            sb2.append(", rootCause=");
            sb2.append(m6302c());
            sb2.append(", exceptions=");
            sb2.append(f13849d.get(this));
            sb2.append(", list=");
            sb2.append(this.f13850a);
            sb2.append(']');
            return sb2.toString();
        }
    }

    public C4136x0(boolean z10) {
        this._state$volatile = z10 ? C4138y0.f13859g : C4138y0.f13858f;
    }

    /* JADX INFO: renamed from: p0 */
    public static C4121q m6276p0(C6886m c6886m) {
        while (c6886m.mo9255g()) {
            C6886m c6886mM9257d = c6886m.m9257d();
            if (c6886mM9257d == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C6886m.f23236b;
                Object obj = atomicReferenceFieldUpdater.get(c6886m);
                while (true) {
                    c6886m = (C6886m) obj;
                    if (!c6886m.mo9255g()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(c6886m);
                }
            } else {
                c6886m = c6886mM9257d;
            }
        }
        while (true) {
            c6886m = c6886m.m9259f();
            if (!c6886m.mo9255g()) {
                if (c6886m instanceof C4121q) {
                    return (C4121q) c6886m;
                }
                if (c6886m instanceof C4043B0) {
                    return null;
                }
            }
        }
    }

    /* JADX INFO: renamed from: w0 */
    public static String m6277w0(Object obj) {
        if (!(obj instanceof c)) {
            if (obj instanceof InterfaceC4114m0) {
                return ((InterfaceC4114m0) obj).isActive() ? "Active" : "New";
            }
            return obj instanceof C4129u ? "Cancelled" : "Completed";
        }
        c cVar = (c) obj;
        if (cVar.m6303d()) {
            return "Cancelling";
        }
        return c.f13847b.get(cVar) == 1 ? "Completing" : "Active";
    }

    @Override // p292Nj.InterfaceC4124r0
    /* JADX INFO: renamed from: G */
    public final InterfaceC4090a0 mo6129G(InterfaceC21233l<? super Throwable, Unit> interfaceC21233l) {
        return m6290k0(true, new C4122q0(interfaceC21233l));
    }

    @Override // p292Nj.InterfaceC4124r0
    /* JADX INFO: renamed from: L */
    public final Object mo6130L(Continuation<? super Unit> continuation) throws Throwable {
        Object obj;
        do {
            obj = f13840a.get(this);
            if (!(obj instanceof InterfaceC4114m0)) {
                C4130u0.m6265i(continuation.getContext());
                return Unit.f64582a;
            }
        } while (m6298v0(obj) < 0);
        C4111l c4111l = new C4111l(1, C12957W.m16698c(continuation));
        c4111l.m6245s();
        c4111l.m6248v(new C4092b0(C4130u0.m6268l(this, new C4055H0(c4111l))));
        Object objM6244r = c4111l.m6244r();
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        if (objM6244r != enumC18475a) {
            objM6244r = Unit.f64582a;
        }
        return objM6244r == enumC18475a ? objM6244r : Unit.f64582a;
    }

    /* JADX INFO: renamed from: M */
    public void mo6191M(Object obj) {
        mo6192K(obj);
    }

    /* JADX INFO: renamed from: O */
    public final Object m6278O(Continuation<Object> continuation) throws Throwable {
        Object obj;
        do {
            obj = f13840a.get(this);
            if (!(obj instanceof InterfaceC4114m0)) {
                if (obj instanceof C4129u) {
                    throw ((C4129u) obj).f13836a;
                }
                return C4138y0.m6305a(obj);
            }
        } while (m6298v0(obj) < 0);
        a aVar = new a(C12957W.m16698c(continuation), this);
        aVar.m6245s();
        aVar.m6248v(new C4092b0(C4130u0.m6268l(this, new C4053G0(aVar))));
        Object objM6244r = aVar.m6244r();
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM6244r;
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
    /* JADX INFO: renamed from: P */
    public final boolean m6279P(Object obj) {
        Throwable thM6283W;
        Object obj2;
        c cVar;
        boolean z10;
        Throwable thM6302c;
        C6898y c6898y;
        InterfaceC4114m0 interfaceC4114m0;
        C4043B0 c4043b0M6288g0;
        c cVar2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object objM6299x0;
        Object objM6299x1 = C4138y0.f13853a;
        if (mo6256b0()) {
            do {
                Object obj3 = f13840a.get(this);
                if (obj3 instanceof InterfaceC4114m0) {
                    if (obj3 instanceof c) {
                        c cVar3 = (c) obj3;
                        cVar3.getClass();
                        if (c.f13847b.get(cVar3) == 1) {
                        }
                    }
                    objM6299x1 = m6299x0(obj3, new C4129u(m6283W(obj), false));
                }
                objM6299x1 = C4138y0.f13853a;
                break;
            } while (objM6299x1 == C4138y0.f13855c);
            if (objM6299x1 != C4138y0.f13854b) {
                if (objM6299x1 == C4138y0.f13853a) {
                    thM6283W = null;
                    loop1: while (true) {
                        obj2 = f13840a.get(this);
                        if (obj2 instanceof c) {
                            synchronized (obj2) {
                                try {
                                    cVar = (c) obj2;
                                    cVar.getClass();
                                    if (c.f13849d.get(cVar) == C4138y0.f13857e) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    if (z10) {
                                        c6898y = C4138y0.f13856d;
                                    } else {
                                        boolean zM6303d = ((c) obj2).m6303d();
                                        if (obj == null || !zM6303d) {
                                            if (thM6283W == null) {
                                                thM6283W = m6283W(obj);
                                            }
                                            ((c) obj2).m6301a(thM6283W);
                                        }
                                        thM6302c = zM6303d ? null : ((c) obj2).m6302c();
                                        if (thM6302c != null) {
                                            m6294q0(((c) obj2).f13850a, thM6302c);
                                        }
                                        c6898y = C4138y0.f13853a;
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        } else if (obj2 instanceof InterfaceC4114m0) {
                            if (thM6283W == null) {
                                thM6283W = m6283W(obj);
                            }
                            interfaceC4114m0 = (InterfaceC4114m0) obj2;
                            if (interfaceC4114m0.isActive()) {
                                c4043b0M6288g0 = m6288g0(interfaceC4114m0);
                                if (c4043b0M6288g0 == null) {
                                    continue;
                                } else {
                                    cVar2 = new c(c4043b0M6288g0, thM6283W);
                                    while (true) {
                                        atomicReferenceFieldUpdater = f13840a;
                                        if (atomicReferenceFieldUpdater.compareAndSet(this, interfaceC4114m0, cVar2)) {
                                            m6294q0(c4043b0M6288g0, thM6283W);
                                            c6898y = C4138y0.f13853a;
                                        } else if (atomicReferenceFieldUpdater.get(this) != interfaceC4114m0) {
                                        }
                                    }
                                }
                            } else {
                                objM6299x0 = m6299x0(obj2, new C4129u(thM6283W, false));
                                if (objM6299x0 != C4138y0.f13853a) {
                                    throw new IllegalStateException(("Cannot happen in " + obj2).toString());
                                }
                                if (objM6299x0 != C4138y0.f13855c) {
                                    objM6299x1 = objM6299x0;
                                    break;
                                }
                            }
                        } else {
                            c6898y = C4138y0.f13856d;
                        }
                        objM6299x1 = c6898y;
                        break;
                    }
                }
                if (objM6299x1 != C4138y0.f13853a && objM6299x1 != C4138y0.f13854b) {
                    if (objM6299x1 == C4138y0.f13856d) {
                        return false;
                    }
                    mo6192K(objM6299x1);
                    return true;
                }
            }
        } else {
            if (objM6299x1 == C4138y0.f13853a) {
                thM6283W = null;
                loop1: while (true) {
                    obj2 = f13840a.get(this);
                    if (obj2 instanceof c) {
                        synchronized (obj2) {
                            cVar = (c) obj2;
                            cVar.getClass();
                            if (c.f13849d.get(cVar) == C4138y0.f13857e) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z10) {
                                c6898y = C4138y0.f13856d;
                            } else {
                                boolean zM6303d2 = ((c) obj2).m6303d();
                                if (obj == null) {
                                    if (thM6283W == null) {
                                        thM6283W = m6283W(obj);
                                    }
                                    ((c) obj2).m6301a(thM6283W);
                                } else {
                                    if (thM6283W == null) {
                                        thM6283W = m6283W(obj);
                                    }
                                    ((c) obj2).m6301a(thM6283W);
                                }
                                if (zM6303d2) {
                                }
                                if (thM6302c != null) {
                                    m6294q0(((c) obj2).f13850a, thM6302c);
                                }
                                c6898y = C4138y0.f13853a;
                            }
                        }
                    } else if (obj2 instanceof InterfaceC4114m0) {
                        if (thM6283W == null) {
                            thM6283W = m6283W(obj);
                        }
                        interfaceC4114m0 = (InterfaceC4114m0) obj2;
                        if (interfaceC4114m0.isActive()) {
                            c4043b0M6288g0 = m6288g0(interfaceC4114m0);
                            if (c4043b0M6288g0 == null) {
                                continue;
                            } else {
                                cVar2 = new c(c4043b0M6288g0, thM6283W);
                                while (true) {
                                    atomicReferenceFieldUpdater = f13840a;
                                    if (atomicReferenceFieldUpdater.compareAndSet(this, interfaceC4114m0, cVar2)) {
                                        m6294q0(c4043b0M6288g0, thM6283W);
                                        c6898y = C4138y0.f13853a;
                                    } else if (atomicReferenceFieldUpdater.get(this) != interfaceC4114m0) {
                                    }
                                }
                            }
                        } else {
                            objM6299x0 = m6299x0(obj2, new C4129u(thM6283W, false));
                            if (objM6299x0 != C4138y0.f13853a) {
                                throw new IllegalStateException(("Cannot happen in " + obj2).toString());
                            }
                            if (objM6299x0 != C4138y0.f13855c) {
                                objM6299x1 = objM6299x0;
                                break;
                            }
                        }
                    } else {
                        c6898y = C4138y0.f13856d;
                    }
                    objM6299x1 = c6898y;
                    break;
                }
            }
            if (objM6299x1 != C4138y0.f13853a) {
                if (objM6299x1 == C4138y0.f13856d) {
                    return false;
                }
                mo6192K(objM6299x1);
                return true;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: Q */
    public void mo6280Q(CancellationException cancellationException) {
        m6279P(cancellationException);
    }

    /* JADX INFO: renamed from: R */
    public final boolean m6281R(Throwable th2) {
        if (!mo6291l0()) {
            boolean z10 = th2 instanceof CancellationException;
            InterfaceC4119p interfaceC4119p = (InterfaceC4119p) f13841b.get(this);
            if (interfaceC4119p == null || interfaceC4119p == C4047D0.f13736a) {
                return z10;
            }
            return interfaceC4119p.mo6137a(th2) || z10;
        }
        return true;
    }

    @Override // p292Nj.InterfaceC4124r0
    /* JADX INFO: renamed from: S */
    public final InterfaceC4090a0 mo6131S(boolean z10, boolean z11, C4132v0 c4132v0) {
        return m6290k0(z11, z10 ? new C4120p0(c4132v0) : new C4122q0(c4132v0));
    }

    /* JADX INFO: renamed from: T */
    public String mo6202T() {
        return "Job was cancelled";
    }

    /* JADX INFO: renamed from: U */
    public boolean mo6162U(Throwable th2) {
        if (th2 instanceof CancellationException) {
            return true;
        }
        return m6279P(th2) && mo6255a0();
    }

    /* JADX INFO: renamed from: V */
    public final void m6282V(InterfaceC4114m0 interfaceC4114m0, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13841b;
        InterfaceC4119p interfaceC4119p = (InterfaceC4119p) atomicReferenceFieldUpdater.get(this);
        if (interfaceC4119p != null) {
            interfaceC4119p.dispose();
            atomicReferenceFieldUpdater.set(this, C4047D0.f13736a);
        }
        C4131v c4131v = null;
        C4129u c4129u = obj instanceof C4129u ? (C4129u) obj : null;
        Throwable th2 = c4129u != null ? c4129u.f13836a : null;
        if (interfaceC4114m0 instanceof AbstractC4134w0) {
            try {
                ((AbstractC4134w0) interfaceC4114m0).mo6141j(th2);
                return;
            } catch (Throwable th3) {
                mo6203i0(new C4131v("Exception in completion handler " + interfaceC4114m0 + " for " + this, th3));
                return;
            }
        }
        C4043B0 c4043b0Mo6122b = interfaceC4114m0.mo6122b();
        if (c4043b0Mo6122b != null) {
            c4043b0Mo6122b.m9256c(new C6884k(1), 1);
            Object obj2 = C6886m.f23235a.get(c4043b0Mo6122b);
            C19981l.m26523e(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            for (C6886m c6886mM9259f = (C6886m) obj2; !c6886mM9259f.equals(c4043b0Mo6122b); c6886mM9259f = c6886mM9259f.m9259f()) {
                if (c6886mM9259f instanceof AbstractC4134w0) {
                    try {
                        ((AbstractC4134w0) c6886mM9259f).mo6141j(th2);
                    } catch (Throwable th4) {
                        if (c4131v != null) {
                            C3408a.m5302g(c4131v, th4);
                        } else {
                            c4131v = new C4131v("Exception in completion handler " + c6886mM9259f + " for " + this, th4);
                            Unit unit = Unit.f64582a;
                        }
                    }
                }
            }
            if (c4131v != null) {
                mo6203i0(c4131v);
            }
        }
    }

    /* JADX INFO: renamed from: W */
    public final Throwable m6283W(Object obj) {
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th2 = (Throwable) obj;
            return th2 == null ? new C4126s0(mo6202T(), null, this) : th2;
        }
        C19981l.m26523e(obj, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((InterfaceC4051F0) obj).mo6139w();
    }

    /* JADX INFO: renamed from: X */
    public final Object m6284X(c cVar, Object obj) {
        Throwable thM6286Z;
        C4129u c4129u = obj instanceof C4129u ? (C4129u) obj : null;
        Throwable th2 = c4129u != null ? c4129u.f13836a : null;
        synchronized (cVar) {
            cVar.m6303d();
            ArrayList<Throwable> arrayListM6304e = cVar.m6304e(th2);
            thM6286Z = m6286Z(cVar, arrayListM6304e);
            if (thM6286Z != null && arrayListM6304e.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListM6304e.size()));
                for (Throwable th3 : arrayListM6304e) {
                    if (th3 != thM6286Z && th3 != thM6286Z && !(th3 instanceof CancellationException) && setNewSetFromMap.add(th3)) {
                        C3408a.m5302g(thM6286Z, th3);
                    }
                }
            }
        }
        if (thM6286Z != null && thM6286Z != th2) {
            obj = new C4129u(thM6286Z, false);
        }
        if (thM6286Z != null && (m6281R(thM6286Z) || mo6149h0(thM6286Z))) {
            C19981l.m26523e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            C4129u.f13835b.compareAndSet((C4129u) obj, 0, 1);
        }
        mo6204r0(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13840a;
        Object c4116n0 = obj instanceof InterfaceC4114m0 ? new C4116n0((InterfaceC4114m0) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, cVar, c4116n0) && atomicReferenceFieldUpdater.get(this) == cVar) {
        }
        m6282V(cVar, obj);
        return obj;
    }

    /* JADX INFO: renamed from: Y */
    public final Object m6285Y() throws Throwable {
        Object obj = f13840a.get(this);
        if (obj instanceof InterfaceC4114m0) {
            throw new IllegalStateException("This job has not completed yet");
        }
        if (obj instanceof C4129u) {
            throw ((C4129u) obj).f13836a;
        }
        return C4138y0.m6305a(obj);
    }

    /* JADX INFO: renamed from: Z */
    public final Throwable m6286Z(c cVar, ArrayList arrayList) {
        Object next;
        Object obj = null;
        if (arrayList.isEmpty()) {
            if (cVar.m6303d()) {
                return new C4126s0(mo6202T(), null, this);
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
        if (th3 instanceof C4073Q0) {
            for (Object obj2 : arrayList) {
                Throwable th4 = (Throwable) obj2;
                if (th4 != th3 && (th4 instanceof C4073Q0)) {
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

    @Override // p292Nj.InterfaceC4124r0
    /* JADX INFO: renamed from: a */
    public void mo6132a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new C4126s0(mo6202T(), null, this);
        }
        mo6280Q(cancellationException);
    }

    /* JADX INFO: renamed from: a0 */
    public boolean mo6255a0() {
        return true;
    }

    /* JADX INFO: renamed from: b0 */
    public boolean mo6256b0() {
        return this instanceof C4125s;
    }

    /* JADX INFO: renamed from: c */
    public Object m6287c() {
        return m6285Y();
    }

    @Override // p292Nj.InterfaceC4124r0
    /* JADX INFO: renamed from: e0 */
    public final boolean mo6133e0() {
        Object obj = f13840a.get(this);
        if (obj instanceof C4129u) {
            return true;
        }
        return (obj instanceof c) && ((c) obj).m6303d();
    }

    @Override // p625ei.InterfaceC18310e
    public final <R> R fold(R r10, InterfaceC21237p<? super R, ? super InterfaceC18310e.a, ? extends R> interfaceC21237p) {
        return interfaceC21237p.invoke(r10, this);
    }

    /* JADX INFO: renamed from: g0 */
    public final C4043B0 m6288g0(InterfaceC4114m0 interfaceC4114m0) {
        C4043B0 c4043b0Mo6122b = interfaceC4114m0.mo6122b();
        if (c4043b0Mo6122b != null) {
            return c4043b0Mo6122b;
        }
        if (interfaceC4114m0 instanceof C4096d0) {
            return new C4043B0();
        }
        if (interfaceC4114m0 instanceof AbstractC4134w0) {
            m6297u0((AbstractC4134w0) interfaceC4114m0);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + interfaceC4114m0).toString());
    }

    @Override // p625ei.InterfaceC18310e
    public final <E extends InterfaceC18310e.a> E get(InterfaceC18310e.b<E> bVar) {
        return (E) InterfaceC18310e.a.C26213a.m24330a(this, bVar);
    }

    @Override // p625ei.InterfaceC18310e.a
    public final InterfaceC18310e.b<?> getKey() {
        return InterfaceC4124r0.a.f13827a;
    }

    /* JADX INFO: renamed from: h0 */
    public boolean mo6149h0(Throwable th2) {
        return false;
    }

    @Override // p292Nj.InterfaceC4124r0
    /* JADX INFO: renamed from: i */
    public final CancellationException mo6134i() {
        CancellationException c4126s0;
        Object obj = f13840a.get(this);
        if (!(obj instanceof c)) {
            if (obj instanceof InterfaceC4114m0) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(obj instanceof C4129u)) {
                return new C4126s0(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th2 = ((C4129u) obj).f13836a;
            c4126s0 = th2 instanceof CancellationException ? (CancellationException) th2 : null;
            return c4126s0 == null ? new C4126s0(mo6202T(), th2, this) : c4126s0;
        }
        Throwable thM6302c = ((c) obj).m6302c();
        if (thM6302c == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        c4126s0 = thM6302c instanceof CancellationException ? (CancellationException) thM6302c : null;
        if (c4126s0 == null) {
            if (strConcat == null) {
                strConcat = mo6202T();
            }
            c4126s0 = new C4126s0(strConcat, thM6302c, this);
        }
        return c4126s0;
    }

    @Override // p292Nj.InterfaceC4124r0
    public boolean isActive() {
        Object obj = f13840a.get(this);
        return (obj instanceof InterfaceC4114m0) && ((InterfaceC4114m0) obj).isActive();
    }

    /* JADX INFO: renamed from: j0 */
    public final void m6289j0(InterfaceC4124r0 interfaceC4124r0) {
        C4047D0 c4047d0 = C4047D0.f13736a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13841b;
        if (interfaceC4124r0 == null) {
            atomicReferenceFieldUpdater.set(this, c4047d0);
            return;
        }
        interfaceC4124r0.start();
        InterfaceC4119p interfaceC4119pMo6135p = interfaceC4124r0.mo6135p(this);
        atomicReferenceFieldUpdater.set(this, interfaceC4119pMo6135p);
        if (mo6136z()) {
            interfaceC4119pMo6135p.dispose();
            atomicReferenceFieldUpdater.set(this, c4047d0);
        }
    }

    /* JADX INFO: renamed from: k0 */
    public final InterfaceC4090a0 m6290k0(boolean z10, AbstractC4134w0 abstractC4134w0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        boolean z11;
        boolean zM9256c;
        abstractC4134w0.f13838d = this;
        loop0: while (true) {
            atomicReferenceFieldUpdater = f13840a;
            Object obj = atomicReferenceFieldUpdater.get(this);
            boolean z12 = obj instanceof C4096d0;
            C4047D0 c4047d0 = C4047D0.f13736a;
            z11 = true;
            if (!z12) {
                if (!(obj instanceof InterfaceC4114m0)) {
                    z11 = false;
                    break;
                }
                InterfaceC4114m0 interfaceC4114m0 = (InterfaceC4114m0) obj;
                C4043B0 c4043b0Mo6122b = interfaceC4114m0.mo6122b();
                if (c4043b0Mo6122b == null) {
                    C19981l.m26523e(obj, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    m6297u0((AbstractC4134w0) obj);
                } else {
                    if (abstractC4134w0.mo6140i()) {
                        c cVar = interfaceC4114m0 instanceof c ? (c) interfaceC4114m0 : null;
                        Throwable thM6302c = cVar != null ? cVar.m6302c() : null;
                        if (thM6302c == null) {
                            zM9256c = c4043b0Mo6122b.m9256c(abstractC4134w0, 5);
                        } else if (z10) {
                            abstractC4134w0.mo6141j(thM6302c);
                            return c4047d0;
                        }
                    } else {
                        zM9256c = c4043b0Mo6122b.m9256c(abstractC4134w0, 1);
                    }
                    if (zM9256c) {
                        break;
                    }
                }
            } else {
                C4096d0 c4096d0 = (C4096d0) obj;
                if (c4096d0.f13787a) {
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj, abstractC4134w0)) {
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj);
                } else {
                    m6295t0(c4096d0);
                }
            }
            return c4047d0;
        }
        if (z11) {
            return abstractC4134w0;
        }
        if (z10) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            C4129u c4129u = obj2 instanceof C4129u ? (C4129u) obj2 : null;
            abstractC4134w0.mo6141j(c4129u != null ? c4129u.f13836a : null);
        }
        return c4047d0;
    }

    /* JADX INFO: renamed from: l0 */
    public boolean mo6291l0() {
        return this instanceof C4097e;
    }

    /* JADX INFO: renamed from: m0 */
    public final boolean m6292m0(Object obj) {
        Object objM6299x0;
        do {
            objM6299x0 = m6299x0(f13840a.get(this), obj);
            if (objM6299x0 == C4138y0.f13853a) {
                return false;
            }
            if (objM6299x0 == C4138y0.f13854b) {
                return true;
            }
        } while (objM6299x0 == C4138y0.f13855c);
        mo6192K(objM6299x0);
        return true;
    }

    @Override // p625ei.InterfaceC18310e
    public final InterfaceC18310e minusKey(InterfaceC18310e.b<?> bVar) {
        return InterfaceC18310e.a.C26213a.m24331b(this, bVar);
    }

    /* JADX INFO: renamed from: n0 */
    public final Object m6293n0(Object obj) {
        Object objM6299x0;
        do {
            objM6299x0 = m6299x0(f13840a.get(this), obj);
            if (objM6299x0 == C4138y0.f13853a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                C4129u c4129u = obj instanceof C4129u ? (C4129u) obj : null;
                throw new IllegalStateException(str, c4129u != null ? c4129u.f13836a : null);
            }
        } while (objM6299x0 == C4138y0.f13855c);
        return objM6299x0;
    }

    /* JADX INFO: renamed from: o0 */
    public String mo6176o0() {
        return getClass().getSimpleName();
    }

    @Override // p292Nj.InterfaceC4124r0
    /* JADX INFO: renamed from: p */
    public final InterfaceC4119p mo6135p(C4136x0 c4136x0) {
        C4121q c4121q = new C4121q(c4136x0);
        c4121q.f13838d = this;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13840a;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C4096d0) {
                C4096d0 c4096d0 = (C4096d0) obj;
                if (c4096d0.f13787a) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c4121q)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                        }
                    }
                    break loop0;
                }
                m6295t0(c4096d0);
            } else {
                boolean z10 = obj instanceof InterfaceC4114m0;
                C4047D0 c4047d0 = C4047D0.f13736a;
                Throwable thM6302c = null;
                if (!z10) {
                    Object obj2 = atomicReferenceFieldUpdater.get(this);
                    C4129u c4129u = obj2 instanceof C4129u ? (C4129u) obj2 : null;
                    c4121q.mo6141j(c4129u != null ? c4129u.f13836a : null);
                    return c4047d0;
                }
                C4043B0 c4043b0Mo6122b = ((InterfaceC4114m0) obj).mo6122b();
                if (c4043b0Mo6122b != null) {
                    if (c4043b0Mo6122b.m9256c(c4121q, 7)) {
                        break;
                    }
                    boolean zM9256c = c4043b0Mo6122b.m9256c(c4121q, 3);
                    Object obj3 = atomicReferenceFieldUpdater.get(this);
                    if (obj3 instanceof c) {
                        thM6302c = ((c) obj3).m6302c();
                    } else {
                        C4129u c4129u2 = obj3 instanceof C4129u ? (C4129u) obj3 : null;
                        if (c4129u2 != null) {
                            thM6302c = c4129u2.f13836a;
                        }
                    }
                    c4121q.mo6141j(thM6302c);
                    if (zM9256c) {
                        break;
                    }
                    return c4047d0;
                }
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                m6297u0((AbstractC4134w0) obj);
            }
        }
        return c4121q;
    }

    @Override // p625ei.InterfaceC18310e
    public final InterfaceC18310e plus(InterfaceC18310e interfaceC18310e) {
        return InterfaceC18310e.a.C26213a.m24332c(this, interfaceC18310e);
    }

    /* JADX INFO: renamed from: q0 */
    public final void m6294q0(C4043B0 c4043b0, Throwable th2) {
        c4043b0.m9256c(new C6884k(4), 4);
        Object obj = C6886m.f23235a.get(c4043b0);
        C19981l.m26523e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        C4131v c4131v = null;
        for (C6886m c6886mM9259f = (C6886m) obj; !c6886mM9259f.equals(c4043b0); c6886mM9259f = c6886mM9259f.m9259f()) {
            if ((c6886mM9259f instanceof AbstractC4134w0) && ((AbstractC4134w0) c6886mM9259f).mo6140i()) {
                try {
                    ((AbstractC4134w0) c6886mM9259f).mo6141j(th2);
                } catch (Throwable th3) {
                    if (c4131v != null) {
                        C3408a.m5302g(c4131v, th3);
                    } else {
                        c4131v = new C4131v("Exception in completion handler " + c6886mM9259f + " for " + this, th3);
                        Unit unit = Unit.f64582a;
                    }
                }
            }
        }
        if (c4131v != null) {
            mo6203i0(c4131v);
        }
        m6281R(th2);
    }

    @Override // p292Nj.InterfaceC4124r0
    public final boolean start() {
        int iM6298v0;
        do {
            iM6298v0 = m6298v0(f13840a.get(this));
            if (iM6298v0 == 0) {
                return false;
            }
        } while (iM6298v0 != 1);
        return true;
    }

    /* JADX INFO: renamed from: t0 */
    public final void m6295t0(C4096d0 c4096d0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C4043B0 c4043b0 = new C4043B0();
        Object c4112l0 = c4043b0;
        if (!c4096d0.f13787a) {
            c4112l0 = new C4112l0(c4043b0);
        }
        do {
            atomicReferenceFieldUpdater = f13840a;
            if (atomicReferenceFieldUpdater.compareAndSet(this, c4096d0, c4112l0)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == c4096d0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(mo6176o0() + '{' + m6277w0(f13840a.get(this)) + '}');
        sb2.append('@');
        sb2.append(C4060K.m6153e(this));
        return sb2.toString();
    }

    /* JADX INFO: renamed from: u */
    public boolean m6296u(Object obj) {
        return m6292m0(obj);
    }

    /* JADX INFO: renamed from: u0 */
    public final void m6297u0(AbstractC4134w0 abstractC4134w0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C4043B0 c4043b0 = new C4043B0();
        abstractC4134w0.getClass();
        C6886m.f23236b.set(c4043b0, abstractC4134w0);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C6886m.f23235a;
        atomicReferenceFieldUpdater2.set(c4043b0, abstractC4134w0);
        loop0: while (atomicReferenceFieldUpdater2.get(abstractC4134w0) == abstractC4134w0) {
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(abstractC4134w0, abstractC4134w0, c4043b0)) {
                    c4043b0.m9258e(abstractC4134w0);
                    break loop0;
                }
            } while (atomicReferenceFieldUpdater2.get(abstractC4134w0) == abstractC4134w0);
        }
        C6886m c6886mM9259f = abstractC4134w0.m9259f();
        do {
            atomicReferenceFieldUpdater = f13840a;
            if (atomicReferenceFieldUpdater.compareAndSet(this, abstractC4134w0, c6886mM9259f)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == abstractC4134w0);
    }

    /* JADX INFO: renamed from: v0 */
    public final int m6298v0(Object obj) {
        boolean z10 = obj instanceof C4096d0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13840a;
        if (z10) {
            if (((C4096d0) obj).f13787a) {
                return 0;
            }
            C4096d0 c4096d0 = C4138y0.f13859g;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c4096d0)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            mo6121s0();
            return 1;
        }
        if (!(obj instanceof C4112l0)) {
            return 0;
        }
        C4043B0 c4043b0 = ((C4112l0) obj).f13816a;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c4043b0)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        mo6121s0();
        return 1;
    }

    @Override // p292Nj.InterfaceC4051F0
    /* JADX INFO: renamed from: w */
    public final CancellationException mo6139w() {
        Throwable thM6302c;
        Object obj = f13840a.get(this);
        if (obj instanceof c) {
            thM6302c = ((c) obj).m6302c();
        } else if (obj instanceof C4129u) {
            thM6302c = ((C4129u) obj).f13836a;
        } else {
            if (obj instanceof InterfaceC4114m0) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + obj).toString());
            }
            thM6302c = null;
        }
        CancellationException cancellationException = thM6302c instanceof CancellationException ? (CancellationException) thM6302c : null;
        return cancellationException == null ? new C4126s0("Parent job is ".concat(m6277w0(obj)), thM6302c, this) : cancellationException;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX INFO: renamed from: x0 */
    public final Object m6299x0(Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        if (!(obj instanceof InterfaceC4114m0)) {
            return C4138y0.f13853a;
        }
        if (((obj instanceof C4096d0) || (obj instanceof AbstractC4134w0)) && !(obj instanceof C4121q) && !(obj2 instanceof C4129u)) {
            InterfaceC4114m0 interfaceC4114m0 = (InterfaceC4114m0) obj;
            Object c4116n0 = obj2 instanceof InterfaceC4114m0 ? new C4116n0((InterfaceC4114m0) obj2) : obj2;
            do {
                atomicReferenceFieldUpdater = f13840a;
                if (atomicReferenceFieldUpdater.compareAndSet(this, interfaceC4114m0, c4116n0)) {
                    mo6204r0(obj2);
                    m6282V(interfaceC4114m0, obj2);
                    return obj2;
                }
            } while (atomicReferenceFieldUpdater.get(this) == interfaceC4114m0);
            return C4138y0.f13855c;
        }
        InterfaceC4114m0 interfaceC4114m1 = (InterfaceC4114m0) obj;
        C4043B0 c4043b0M6288g0 = m6288g0(interfaceC4114m1);
        if (c4043b0M6288g0 == null) {
            return C4138y0.f13855c;
        }
        c cVar = interfaceC4114m1 instanceof c ? (c) interfaceC4114m1 : null;
        if (cVar == null) {
            cVar = new c(c4043b0M6288g0, null);
        }
        C19964F c19964f = new C19964F();
        synchronized (cVar) {
            try {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = c.f13847b;
                if (atomicIntegerFieldUpdater.get(cVar) == 1) {
                    return C4138y0.f13853a;
                }
                atomicIntegerFieldUpdater.set(cVar, 1);
                if (cVar != interfaceC4114m1) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f13840a;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, interfaceC4114m1, cVar)) {
                        if (atomicReferenceFieldUpdater2.get(this) != interfaceC4114m1) {
                            return C4138y0.f13855c;
                        }
                    }
                }
                boolean zM6303d = cVar.m6303d();
                C4129u c4129u = obj2 instanceof C4129u ? (C4129u) obj2 : null;
                if (c4129u != null) {
                    cVar.m6301a(c4129u.f13836a);
                }
                ?? M6302c = zM6303d ? 0 : cVar.m6302c();
                c19964f.f64587a = M6302c;
                Unit unit = Unit.f64582a;
                if (M6302c != 0) {
                    m6294q0(c4043b0M6288g0, M6302c);
                }
                C4121q c4121qM6276p0 = m6276p0(c4043b0M6288g0);
                if (c4121qM6276p0 != null && m6300y0(cVar, c4121qM6276p0, obj2)) {
                    return C4138y0.f13854b;
                }
                c4043b0M6288g0.m9256c(new C6884k(2), 2);
                C4121q c4121qM6276p1 = m6276p0(c4043b0M6288g0);
                return (c4121qM6276p1 == null || !m6300y0(cVar, c4121qM6276p1, obj2)) ? m6284X(cVar, obj2) : C4138y0.f13854b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: y0 */
    public final boolean m6300y0(c cVar, C4121q c4121q, Object obj) {
        do {
            b bVar = new b(this, cVar, c4121q, obj);
            C4136x0 c4136x0 = c4121q.f13825e;
            if ((c4136x0 != null ? c4136x0.m6290k0(false, bVar) : c4136x0.mo6131S(false, false, new C4132v0(1, bVar, AbstractC4134w0.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0))) != C4047D0.f13736a) {
                return true;
            }
            c4121q = m6276p0(c4121q);
        } while (c4121q != null);
        return false;
    }

    @Override // p292Nj.InterfaceC4124r0
    /* JADX INFO: renamed from: z */
    public final boolean mo6136z() {
        return !(f13840a.get(this) instanceof InterfaceC4114m0);
    }

    /* JADX INFO: renamed from: s0 */
    public void mo6121s0() {
    }

    /* JADX INFO: renamed from: K */
    public void mo6192K(Object obj) {
    }

    /* JADX INFO: renamed from: i0 */
    public void mo6203i0(C4131v c4131v) {
        throw c4131v;
    }

    /* JADX INFO: renamed from: r0 */
    public void mo6204r0(Object obj) {
    }
}
