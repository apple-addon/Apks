package Yj;

import G4.A;
import Nj.C1709l;
import Nj.InterfaceC1688a0;
import Nj.InterfaceC1703i;
import Nj.InterfaceC1705j;
import Nj.W0;
import Uj.v;
import Uj.y;
import com.apple.android.music.library3.W;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2826f;
import p020ai.r;
import p308oi.p;
import p308oi.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d<R> implements InterfaceC1703i, f, W0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f27435f = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "state$volatile");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p108ei.e f27436a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f27438c;
    private volatile /* synthetic */ Object state$volatile = g.f27454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f27437b = new ArrayList(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27439d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f27440e = g.f27457d;

    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f27441a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final q<Object, f<?>, Object, Unit> f27442b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final q<Object, Object, Object, Object> f27443c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final y f27444d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final InterfaceC2826f f27445e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final q<f<?>, Object, Object, q<Throwable, Object, p108ei.e, Unit>> f27446f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Object f27447g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f27448h = -1;

        public a(Object obj, q qVar, q qVar2, y yVar, InterfaceC2826f interfaceC2826f, q qVar3) {
            this.f27441a = obj;
            this.f27442b = qVar;
            this.f27443c = qVar2;
            this.f27444d = yVar;
            this.f27445e = interfaceC2826f;
            this.f27446f = qVar3;
        }

        public final void a() {
            Object obj = this.f27447g;
            if (obj instanceof v) {
                ((v) obj).h(this.f27448h, d.this.f27436a);
                return;
            }
            InterfaceC1688a0 interfaceC1688a0 = obj instanceof InterfaceC1688a0 ? (InterfaceC1688a0) obj : null;
            if (interfaceC1688a0 != null) {
                interfaceC1688a0.dispose();
            }
        }
    }

    public d(p108ei.e eVar) {
        this.f27436a = eVar;
    }

    @Override // Nj.InterfaceC1703i
    public final void a(Throwable th2) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f27435f;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == g.f27455b) {
                return;
            }
            y yVar = g.f27456c;
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, yVar)) {
                    ArrayList arrayList = this.f27437b;
                    if (arrayList == null) {
                        return;
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((a) it.next()).a();
                    }
                    this.f27440e = g.f27457d;
                    this.f27437b = null;
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    @Override // Yj.f
    public final void b(Object obj) {
        this.f27440e = obj;
    }

    @Override // Nj.W0
    public final void c(v<?> vVar, int i10) {
        this.f27438c = vVar;
        this.f27439d = i10;
    }

    @Override // Yj.f
    public final boolean d(Object obj, Object obj2) {
        return j(obj, obj2) == 0;
    }

    public final Object e(p150gi.c cVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f27435f;
        Object obj = atomicReferenceFieldUpdater.get(this);
        l.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation.ClauseData<R of kotlinx.coroutines.selects.SelectImplementation>");
        a aVar = (a) obj;
        Object obj2 = this.f27440e;
        ArrayList<a> arrayList = this.f27437b;
        if (arrayList != null) {
            for (a aVar2 : arrayList) {
                if (aVar2 != aVar) {
                    aVar2.a();
                }
            }
            atomicReferenceFieldUpdater.set(this, g.f27455b);
            this.f27440e = g.f27457d;
            this.f27437b = null;
        }
        Object objInvoke = aVar.f27443c.invoke(aVar.f27441a, aVar.f27444d, obj2);
        y yVar = g.f27458e;
        InterfaceC2826f interfaceC2826f = aVar.f27445e;
        return aVar.f27444d == yVar ? ((p308oi.l) interfaceC2826f).invoke(cVar) : ((p) interfaceC2826f).invoke(objInvoke, cVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(p150gi.c cVar) throws Throwable {
        e eVar;
        if (cVar instanceof e) {
            eVar = (e) cVar;
            int i10 = eVar.f27453d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f27453d = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(this, cVar);
            }
        } else {
            eVar = new e(this, cVar);
        }
        Object obj = eVar.f27451b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = eVar.f27453d;
        if (i11 == 0) {
            r.b(obj);
            eVar.f27450a = this;
            eVar.f27453d = 1;
            C1709l c1709l = new C1709l(1, W.c(eVar));
            c1709l.s();
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f27435f;
                Object obj2 = atomicReferenceFieldUpdater.get(this);
                y yVar = g.f27454a;
                if (obj2 == yVar) {
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, c1709l)) {
                            c1709l.v(this);
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj2);
                } else {
                    if (!(obj2 instanceof List)) {
                        if (!(obj2 instanceof a)) {
                            throw new IllegalStateException(("unexpected state: " + obj2).toString());
                        }
                        Unit unit = Unit.f62964a;
                        a aVar2 = (a) obj2;
                        Object obj3 = this.f27440e;
                        q<f<?>, Object, Object, q<Throwable, Object, p108ei.e, Unit>> qVar = aVar2.f27446f;
                        c1709l.E(unit, qVar != null ? qVar.invoke(this, aVar2.f27444d, obj3) : null);
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, yVar)) {
                            Iterator it = ((Iterable) obj2).iterator();
                            while (it.hasNext()) {
                                d<R>.a aVarG = g(it.next());
                                l.d(aVarG);
                                aVarG.f27447g = null;
                                aVarG.f27448h = -1;
                                i(aVarG, true);
                            }
                            break;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj2);
                }
            }
            Object objR = c1709l.r();
            if (objR != p129fi.a.COROUTINE_SUSPENDED) {
                objR = Unit.f62964a;
            }
            if (objR != aVar) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        this = eVar.f27450a;
        r.b(obj);
        eVar.f27450a = null;
        eVar.f27453d = 2;
        Object objE = this.e(eVar);
        return objE == aVar ? aVar : objE;
    }

    public final d<R>.a g(Object obj) {
        ArrayList arrayList = this.f27437b;
        Object obj2 = null;
        if (arrayList == null) {
            return null;
        }
        for (Object obj3 : arrayList) {
            if (((a) obj3).f27441a == obj) {
                obj2 = obj3;
                break;
            }
        }
        d<R>.a aVar = (a) obj2;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
    }

    public final <Q> void h(c cVar, p<? super Q, ? super Continuation<? super R>, ? extends Object> pVar) {
        i(new a(cVar.f27432a, cVar.b(), cVar.a(), null, pVar, null), false);
    }

    public final void i(d<R>.a aVar, boolean z10) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f27435f;
        if (atomicReferenceFieldUpdater.get(this) instanceof a) {
            return;
        }
        Object obj = aVar.f27441a;
        if (!z10) {
            ArrayList arrayList = this.f27437b;
            l.d(arrayList);
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((a) it.next()).f27441a == obj) {
                        throw new IllegalStateException(A.b(obj, "Cannot use select clauses on the same object: ").toString());
                    }
                }
            }
        }
        aVar.f27442b.invoke(obj, this, aVar.f27444d);
        if (this.f27440e != g.f27457d) {
            atomicReferenceFieldUpdater.set(this, aVar);
            return;
        }
        if (!z10) {
            ArrayList arrayList2 = this.f27437b;
            l.d(arrayList2);
            arrayList2.add(aVar);
        }
        aVar.f27447g = this.f27438c;
        aVar.f27448h = this.f27439d;
        this.f27438c = null;
        this.f27439d = -1;
    }

    public final int j(Object obj, Object obj2) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f27435f;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (!(obj3 instanceof InterfaceC1705j)) {
                if (l.c(obj3, g.f27455b) || (obj3 instanceof a)) {
                    return 3;
                }
                if (l.c(obj3, g.f27456c)) {
                    return 2;
                }
                if (l.c(obj3, g.f27454a)) {
                    List listL = Bd.c.l(obj);
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj3, listL)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj3) {
                        }
                    }
                    return 1;
                }
                if (!(obj3 instanceof List)) {
                    throw new IllegalStateException(("Unexpected state: " + obj3).toString());
                }
                ArrayList arrayListV0 = p042bi.v.v0(obj, (Collection) obj3);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj3, arrayListV0)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj3) {
                    }
                }
                return 1;
            }
            d<R>.a aVarG = g(obj);
            if (aVarG != null) {
                q<f<?>, Object, Object, q<Throwable, Object, p108ei.e, Unit>> qVar = aVarG.f27446f;
                q<Throwable, Object, p108ei.e, Unit> qVarInvoke = qVar != null ? qVar.invoke(this, aVarG.f27444d, obj2) : null;
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, aVarG)) {
                        InterfaceC1705j interfaceC1705j = (InterfaceC1705j) obj3;
                        this.f27440e = obj2;
                        y yVarF = interfaceC1705j.f(Unit.f62964a, qVarInvoke);
                        if (yVarF == null) {
                            this.f27440e = g.f27457d;
                            return 2;
                        }
                        interfaceC1705j.N(yVarF);
                        return 0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj3);
            } else {
                continue;
            }
        }
    }
}
