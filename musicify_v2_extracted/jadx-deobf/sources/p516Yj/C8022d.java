package p516Yj;

import ai.C8541r;
import ai.InterfaceC8529f;
import bi.C10083v;
import com.apple.android.music.library3.C12957W;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p134G4.C1505A;
import p292Nj.C4111l;
import p292Nj.InterfaceC4084W0;
import p292Nj.InterfaceC4090a0;
import p292Nj.InterfaceC4105i;
import p292Nj.InterfaceC4107j;
import p436Uj.AbstractC6895v;
import p436Uj.C6898y;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: Yj.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8022d<R> implements InterfaceC4105i, InterfaceC8024f, InterfaceC4084W0 {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f27822f = AtomicReferenceFieldUpdater.newUpdater(C8022d.class, Object.class, "state$volatile");

    /* JADX INFO: renamed from: a */
    public final InterfaceC18310e f27823a;

    /* JADX INFO: renamed from: c */
    public Object f27825c;
    private volatile /* synthetic */ Object state$volatile = C8025g.f27841a;

    /* JADX INFO: renamed from: b */
    public ArrayList f27824b = new ArrayList(2);

    /* JADX INFO: renamed from: d */
    public int f27826d = -1;

    /* JADX INFO: renamed from: e */
    public Object f27827e = C8025g.f27844d;

    /* JADX INFO: renamed from: Yj.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a */
        public final Object f27828a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC21238q<Object, InterfaceC8024f<?>, Object, Unit> f27829b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC21238q<Object, Object, Object, Object> f27830c;

        /* JADX INFO: renamed from: d */
        public final C6898y f27831d;

        /* JADX INFO: renamed from: e */
        public final InterfaceC8529f f27832e;

        /* JADX INFO: renamed from: f */
        public final InterfaceC21238q<InterfaceC8024f<?>, Object, Object, InterfaceC21238q<Throwable, Object, InterfaceC18310e, Unit>> f27833f;

        /* JADX INFO: renamed from: g */
        public Object f27834g;

        /* JADX INFO: renamed from: h */
        public int f27835h = -1;

        public a(Object obj, InterfaceC21238q interfaceC21238q, InterfaceC21238q interfaceC21238q2, C6898y c6898y, InterfaceC8529f interfaceC8529f, InterfaceC21238q interfaceC21238q3) {
            this.f27828a = obj;
            this.f27829b = interfaceC21238q;
            this.f27830c = interfaceC21238q2;
            this.f27831d = c6898y;
            this.f27832e = interfaceC8529f;
            this.f27833f = interfaceC21238q3;
        }

        /* JADX INFO: renamed from: a */
        public final void m10557a() {
            Object obj = this.f27834g;
            if (obj instanceof AbstractC6895v) {
                ((AbstractC6895v) obj).mo6975h(this.f27835h, C8022d.this.f27823a);
                return;
            }
            InterfaceC4090a0 interfaceC4090a0 = obj instanceof InterfaceC4090a0 ? (InterfaceC4090a0) obj : null;
            if (interfaceC4090a0 != null) {
                interfaceC4090a0.dispose();
            }
        }
    }

    public C8022d(InterfaceC18310e interfaceC18310e) {
        this.f27823a = interfaceC18310e;
    }

    @Override // p292Nj.InterfaceC4105i
    /* JADX INFO: renamed from: a */
    public final void mo6206a(Throwable th2) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f27822f;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == C8025g.f27842b) {
                return;
            }
            C6898y c6898y = C8025g.f27843c;
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, c6898y)) {
                    ArrayList arrayList = this.f27824b;
                    if (arrayList == null) {
                        return;
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((a) it.next()).m10557a();
                    }
                    this.f27827e = C8025g.f27844d;
                    this.f27824b = null;
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    @Override // p516Yj.InterfaceC8024f
    /* JADX INFO: renamed from: b */
    public final void mo10549b(Object obj) {
        this.f27827e = obj;
    }

    @Override // p292Nj.InterfaceC4084W0
    /* JADX INFO: renamed from: c */
    public final void mo6199c(AbstractC6895v<?> abstractC6895v, int i10) {
        this.f27825c = abstractC6895v;
        this.f27826d = i10;
    }

    @Override // p516Yj.InterfaceC8024f
    /* JADX INFO: renamed from: d */
    public final boolean mo10550d(Object obj, Object obj2) {
        return m10556j(obj, obj2) == 0;
    }

    /* JADX INFO: renamed from: e */
    public final Object m10551e(AbstractC18775c abstractC18775c) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f27822f;
        Object obj = atomicReferenceFieldUpdater.get(this);
        C19981l.m26523e(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation.ClauseData<R of kotlinx.coroutines.selects.SelectImplementation>");
        a aVar = (a) obj;
        Object obj2 = this.f27827e;
        ArrayList<a> arrayList = this.f27824b;
        if (arrayList != null) {
            for (a aVar2 : arrayList) {
                if (aVar2 != aVar) {
                    aVar2.m10557a();
                }
            }
            atomicReferenceFieldUpdater.set(this, C8025g.f27842b);
            this.f27827e = C8025g.f27844d;
            this.f27824b = null;
        }
        Object objInvoke = aVar.f27830c.invoke(aVar.f27828a, aVar.f27831d, obj2);
        C6898y c6898y = C8025g.f27845e;
        InterfaceC8529f interfaceC8529f = aVar.f27832e;
        return aVar.f27831d == c6898y ? ((InterfaceC21233l) interfaceC8529f).invoke(abstractC18775c) : ((InterfaceC21237p) interfaceC8529f).invoke(objInvoke, abstractC18775c);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public final Object m10552f(AbstractC18775c abstractC18775c) throws Throwable {
        C8023e c8023e;
        if (abstractC18775c instanceof C8023e) {
            c8023e = (C8023e) abstractC18775c;
            int i10 = c8023e.f27840d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c8023e.f27840d = i10 - Integer.MIN_VALUE;
            } else {
                c8023e = new C8023e(this, abstractC18775c);
            }
        } else {
            c8023e = new C8023e(this, abstractC18775c);
        }
        Object obj = c8023e.f27838b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c8023e.f27840d;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            c8023e.f27837a = this;
            c8023e.f27840d = 1;
            C4111l c4111l = new C4111l(1, C12957W.m16698c(c8023e));
            c4111l.m6245s();
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f27822f;
                Object obj2 = atomicReferenceFieldUpdater.get(this);
                C6898y c6898y = C8025g.f27841a;
                if (obj2 == c6898y) {
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, c4111l)) {
                            c4111l.m6248v(this);
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj2);
                } else {
                    if (!(obj2 instanceof List)) {
                        if (!(obj2 instanceof a)) {
                            throw new IllegalStateException(("unexpected state: " + obj2).toString());
                        }
                        Unit unit = Unit.f64582a;
                        a aVar = (a) obj2;
                        Object obj3 = this.f27827e;
                        InterfaceC21238q<InterfaceC8024f<?>, Object, Object, InterfaceC21238q<Throwable, Object, InterfaceC18310e, Unit>> interfaceC21238q = aVar.f27833f;
                        c4111l.mo6226E(unit, interfaceC21238q != null ? interfaceC21238q.invoke(this, aVar.f27831d, obj3) : null);
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, c6898y)) {
                            Iterator it = ((Iterable) obj2).iterator();
                            while (it.hasNext()) {
                                C8022d<R>.a aVarM10553g = m10553g(it.next());
                                C19981l.m26522d(aVarM10553g);
                                aVarM10553g.f27834g = null;
                                aVarM10553g.f27835h = -1;
                                m10555i(aVarM10553g, true);
                            }
                            break;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj2);
                }
            }
            Object objM6244r = c4111l.m6244r();
            if (objM6244r != EnumC18475a.COROUTINE_SUSPENDED) {
                objM6244r = Unit.f64582a;
            }
            if (objM6244r != enumC18475a) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        this = c8023e.f27837a;
        C8541r.m11034b(obj);
        c8023e.f27837a = null;
        c8023e.f27840d = 2;
        Object objM10551e = this.m10551e(c8023e);
        return objM10551e == enumC18475a ? enumC18475a : objM10551e;
    }

    /* JADX INFO: renamed from: g */
    public final C8022d<R>.a m10553g(Object obj) {
        ArrayList arrayList = this.f27824b;
        Object obj2 = null;
        if (arrayList == null) {
            return null;
        }
        for (Object obj3 : arrayList) {
            if (((a) obj3).f27828a == obj) {
                obj2 = obj3;
                break;
            }
        }
        C8022d<R>.a aVar = (a) obj2;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
    }

    /* JADX INFO: renamed from: h */
    public final <Q> void m10554h(C8021c c8021c, InterfaceC21237p<? super Q, ? super Continuation<? super R>, ? extends Object> interfaceC21237p) {
        m10555i(new a(c8021c.f27819a, c8021c.m10548b(), c8021c.m10547a(), null, interfaceC21237p, null), false);
    }

    /* JADX INFO: renamed from: i */
    public final void m10555i(C8022d<R>.a aVar, boolean z10) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f27822f;
        if (atomicReferenceFieldUpdater.get(this) instanceof a) {
            return;
        }
        Object obj = aVar.f27828a;
        if (!z10) {
            ArrayList arrayList = this.f27824b;
            C19981l.m26522d(arrayList);
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((a) it.next()).f27828a == obj) {
                        throw new IllegalStateException(C1505A.m2595b(obj, "Cannot use select clauses on the same object: ").toString());
                    }
                }
            }
        }
        aVar.f27829b.invoke(obj, this, aVar.f27831d);
        if (this.f27827e != C8025g.f27844d) {
            atomicReferenceFieldUpdater.set(this, aVar);
            return;
        }
        if (!z10) {
            ArrayList arrayList2 = this.f27824b;
            C19981l.m26522d(arrayList2);
            arrayList2.add(aVar);
        }
        aVar.f27834g = this.f27825c;
        aVar.f27835h = this.f27826d;
        this.f27825c = null;
        this.f27826d = -1;
    }

    /* JADX INFO: renamed from: j */
    public final int m10556j(Object obj, Object obj2) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f27822f;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (!(obj3 instanceof InterfaceC4107j)) {
                if (C19981l.m26521c(obj3, C8025g.f27842b) || (obj3 instanceof a)) {
                    return 3;
                }
                if (C19981l.m26521c(obj3, C8025g.f27843c)) {
                    return 2;
                }
                if (C19981l.m26521c(obj3, C8025g.f27841a)) {
                    List listM568l = C0354c.m568l(obj);
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj3, listM568l)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj3) {
                        }
                    }
                    return 1;
                }
                if (!(obj3 instanceof List)) {
                    throw new IllegalStateException(("Unexpected state: " + obj3).toString());
                }
                ArrayList arrayListM14466v0 = C10083v.m14466v0(obj, (Collection) obj3);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj3, arrayListM14466v0)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj3) {
                    }
                }
                return 1;
            }
            C8022d<R>.a aVarM10553g = m10553g(obj);
            if (aVarM10553g != null) {
                InterfaceC21238q<InterfaceC8024f<?>, Object, Object, InterfaceC21238q<Throwable, Object, InterfaceC18310e, Unit>> interfaceC21238q = aVarM10553g.f27833f;
                InterfaceC21238q<Throwable, Object, InterfaceC18310e, Unit> interfaceC21238qInvoke = interfaceC21238q != null ? interfaceC21238q.invoke(this, aVarM10553g.f27831d, obj2) : null;
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, aVarM10553g)) {
                        InterfaceC4107j interfaceC4107j = (InterfaceC4107j) obj3;
                        this.f27827e = obj2;
                        C6898y c6898yMo6229f = interfaceC4107j.mo6229f(Unit.f64582a, interfaceC21238qInvoke);
                        if (c6898yMo6229f == null) {
                            this.f27827e = C8025g.f27844d;
                            return 2;
                        }
                        interfaceC4107j.mo6227N(c6898yMo6229f);
                        return 0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj3);
            } else {
                continue;
            }
        }
    }
}
