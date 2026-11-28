package p750le;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.SparseIntArray;
import androidx.biometric.RunnableC8667e;
import com.google.android.gms.common.api.Status;
import ie.RunnableC19161p;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import je.C19512b;
import je.C19514d;
import ke.AbstractC19925f;
import ke.AbstractC19926g;
import ke.C19920a;
import ke.C19932m;
import ne.AbstractC20834b;
import ne.C20838d;
import ne.C20854l;
import ne.C20856m;
import p102Ee.C1075g;
import p108F.C1199a;
import p135G5.C1557m;
import p144Ge.HandlerC1671f;
import p174I3.C2212d;
import p391Se.InterfaceC6199f;
import p452Ve.C7202l;
import pe.C21636d;

/* JADX INFO: renamed from: le.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20385y implements AbstractC19926g.a, AbstractC19926g.b {

    /* JADX INFO: renamed from: f */
    public final LinkedList f66103f;

    /* JADX INFO: renamed from: g */
    public final C19920a.f f66104g;

    /* JADX INFO: renamed from: h */
    public final C20352a f66105h;

    /* JADX INFO: renamed from: i */
    public final C20378r f66106i;

    /* JADX INFO: renamed from: j */
    public final HashSet f66107j;

    /* JADX INFO: renamed from: k */
    public final HashMap f66108k;

    /* JADX INFO: renamed from: l */
    public final int f66109l;

    /* JADX INFO: renamed from: m */
    public final BinderC20341O f66110m;

    /* JADX INFO: renamed from: n */
    public boolean f66111n;

    /* JADX INFO: renamed from: o */
    public final ArrayList f66112o;

    /* JADX INFO: renamed from: p */
    public C19512b f66113p;

    /* JADX INFO: renamed from: q */
    public int f66114q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ C20360e f66115r;

    /* JADX WARN: Multi-variable type inference failed */
    public C20385y(C20360e c20360e, AbstractC19925f abstractC19925f) {
        Objects.requireNonNull(c20360e);
        this.f66115r = c20360e;
        this.f66103f = new LinkedList();
        this.f66107j = new HashSet();
        this.f66108k = new HashMap();
        this.f66112o = new ArrayList();
        this.f66113p = null;
        this.f66114q = 0;
        Looper looper = c20360e.f66046H.getLooper();
        C20838d.a aVarM26401a = abstractC19925f.m26401a();
        C20838d c20838d = new C20838d(aVarM26401a.f67632a, aVarM26401a.f67633b, aVarM26401a.f67634c, aVarM26401a.f67635d);
        C19920a.a aVar = abstractC19925f.f64486d.f64471a;
        C20856m.m27427h(aVar);
        C19920a.f fVarMo4729b = aVar.mo4729b(abstractC19925f.f64483a, looper, c20838d, abstractC19925f.f64487e, this, this);
        C1075g c1075g = abstractC19925f.f64485c;
        if (c1075g != null && (fVarMo4729b instanceof AbstractC20834b)) {
            ((AbstractC20834b) fVarMo4729b).f67600W = c1075g;
        } else if (c1075g == null || !(fVarMo4729b instanceof ServiceConnectionC20370j)) {
            String str = abstractC19925f.f64484b;
            if (str != null && (fVarMo4729b instanceof AbstractC20834b)) {
                ((AbstractC20834b) fVarMo4729b).f67599V = str;
            }
            if (str != null && (fVarMo4729b instanceof ServiceConnectionC20370j)) {
                ((ServiceConnectionC20370j) fVarMo4729b).getClass();
            }
        } else {
            ((ServiceConnectionC20370j) fVarMo4729b).getClass();
        }
        this.f66104g = fVarMo4729b;
        this.f66105h = abstractC19925f.f64488f;
        this.f66106i = new C20378r();
        this.f66109l = abstractC19925f.f64490h;
        if (!fVarMo4729b.mo1503g()) {
            this.f66110m = null;
            return;
        }
        Context context = c20360e.f66052e;
        HandlerC1671f handlerC1671f = c20360e.f66046H;
        C20838d.a aVarM26401a2 = abstractC19925f.m26401a();
        this.f66110m = new BinderC20341O(context, handlerC1671f, new C20838d(aVarM26401a2.f67632a, aVarM26401a2.f67633b, aVarM26401a2.f67634c, aVarM26401a2.f67635d));
    }

    @Override // p750le.InterfaceC20358d
    /* JADX INFO: renamed from: A */
    public final void mo26806A(int i10) {
        C20360e c20360e = this.f66115r;
        if (Looper.myLooper() == c20360e.f66046H.getLooper()) {
            m26846b(i10);
        } else {
            c20360e.f66046H.post(new RunnableC20383w(this, i10));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m26845a() {
        C19920a.f fVar = this.f66104g;
        C20360e c20360e = this.f66115r;
        C20856m.m27422c(c20360e.f66046H);
        this.f66113p = null;
        m26854j(C19512b.f62728f);
        if (this.f66111n) {
            HandlerC1671f handlerC1671f = c20360e.f66046H;
            C20352a c20352a = this.f66105h;
            handlerC1671f.removeMessages(11, c20352a);
            c20360e.f66046H.removeMessages(9, c20352a);
            this.f66111n = false;
        }
        Iterator it = this.f66108k.values().iterator();
        while (it.hasNext()) {
            C20337K c20337k = ((C20336J) it.next()).f66001a;
            if (m26855k(c20337k.f66078b) != null) {
                it.remove();
            } else {
                try {
                    c20337k.f66003d.f66082a.accept(fVar, new C7202l());
                } catch (DeadObjectException unused) {
                    mo26806A(3);
                    fVar.mo26389a("DeadObjectException thrown while calling register listener method.");
                } catch (RemoteException | RuntimeException unused2) {
                    it.remove();
                }
            }
        }
        m26848d();
        m26852h();
    }

    /* JADX INFO: renamed from: b */
    public final void m26846b(int i10) {
        C20856m.m27422c(this.f66115r.f66046H);
        this.f66113p = null;
        this.f66111n = true;
        String strMo26399o = this.f66104g.mo26399o();
        C20378r c20378r = this.f66106i;
        c20378r.getClass();
        StringBuilder sb2 = new StringBuilder("The connection to Google Play services was lost");
        if (i10 == 1) {
            sb2.append(" due to service disconnection.");
        } else if (i10 == 3) {
            sb2.append(" due to dead object exception.");
        }
        if (strMo26399o != null) {
            sb2.append(" Last reason for disconnect: ");
            sb2.append(strMo26399o);
        }
        c20378r.m26844a(true, new Status(20, sb2.toString(), null, null));
        C20360e c20360e = this.f66115r;
        HandlerC1671f handlerC1671f = c20360e.f66046H;
        C20352a c20352a = this.f66105h;
        handlerC1671f.sendMessageDelayed(Message.obtain(handlerC1671f, 9, c20352a), 5000L);
        HandlerC1671f handlerC1671f2 = c20360e.f66046H;
        handlerC1671f2.sendMessageDelayed(Message.obtain(handlerC1671f2, 11, c20352a), 120000L);
        SparseIntArray sparseIntArray = c20360e.f66054g.f67553a;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        Iterator it = this.f66108k.values().iterator();
        while (it.hasNext()) {
            ((C20336J) it.next()).getClass();
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m26847c(C19512b c19512b) {
        synchronized (C20360e.f66044T) {
            try {
                C20360e c20360e = this.f66115r;
                if (c20360e.f66058l == null || !c20360e.f66059x.contains(this.f66105h)) {
                    return false;
                }
                C20379s c20379s = c20360e.f66058l;
                int i10 = this.f66109l;
                c20379s.getClass();
                C20353a0 c20353a0 = new C20353a0(c19512b, i10);
                AtomicReference atomicReference = c20379s.f66039c;
                while (!atomicReference.compareAndSet(null, c20353a0)) {
                    if (atomicReference.get() != null) {
                        return true;
                    }
                }
                c20379s.f66040d.post(new RunnableC20355b0(c20379s, c20353a0));
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m26848d() {
        LinkedList linkedList = this.f66103f;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC20350Y abstractC20350Y = (AbstractC20350Y) arrayList.get(i10);
            if (!this.f66104g.mo26396k()) {
                return;
            }
            if (m26849e(abstractC20350Y)) {
                linkedList.remove(abstractC20350Y);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m26849e(AbstractC20350Y abstractC20350Y) {
        if (abstractC20350Y instanceof AbstractC20334H) {
            AbstractC20334H abstractC20334H = (AbstractC20334H) abstractC20350Y;
            C19514d c19514dM26855k = m26855k(abstractC20334H.mo26804f(this));
            if (c19514dM26855k != null) {
                String name = this.f66104g.getClass().getName();
                String str = c19514dM26855k.f62737a;
                long jM25883a0 = c19514dM26855k.m25883a0();
                int length = name.length();
                new StringBuilder(length + 53 + String.valueOf(str).length() + 2 + String.valueOf(jM25883a0).length() + 2);
                C20360e c20360e = this.f66115r;
                if (!c20360e.f66047L || !abstractC20334H.mo26805g(this)) {
                    abstractC20334H.mo26810b(new C19932m(c19514dM26855k));
                    return true;
                }
                C20386z c20386z = new C20386z(this.f66105h, c19514dM26855k);
                ArrayList arrayList = this.f66112o;
                int iIndexOf = arrayList.indexOf(c20386z);
                if (iIndexOf >= 0) {
                    C20386z c20386z2 = (C20386z) arrayList.get(iIndexOf);
                    c20360e.f66046H.removeMessages(15, c20386z2);
                    c20360e.f66046H.sendMessageDelayed(Message.obtain(c20360e.f66046H, 15, c20386z2), 5000L);
                    return false;
                }
                arrayList.add(c20386z);
                c20360e.f66046H.sendMessageDelayed(Message.obtain(c20360e.f66046H, 15, c20386z), 5000L);
                c20360e.f66046H.sendMessageDelayed(Message.obtain(c20360e.f66046H, 16, c20386z), 120000L);
                C19512b c19512b = new C19512b(2, null, null);
                if (m26847c(c19512b)) {
                    String str2 = c19514dM26855k.f62737a;
                    long jM25883a1 = c19514dM26855k.m25883a0();
                    new StringBuilder(String.valueOf(str2).length() + 61 + String.valueOf(jM25883a1).length());
                    return false;
                }
                if (!c20360e.m26828g(c19512b, this.f66109l)) {
                    return false;
                }
                String str3 = c19514dM26855k.f62737a;
                long jM25883a2 = c19514dM26855k.m25883a0();
                new StringBuilder(String.valueOf(str3).length() + 55 + String.valueOf(jM25883a2).length());
                return false;
            }
            C19920a.f fVar = this.f66104g;
            abstractC20350Y.mo26813c(this.f66106i, fVar.mo1503g());
            try {
                abstractC20350Y.mo26811d(this);
                return true;
            } catch (DeadObjectException unused) {
                mo26806A(1);
                fVar.mo26389a("DeadObjectException thrown while running ApiCallRunner.");
            }
        } else {
            C19920a.f fVar2 = this.f66104g;
            abstractC20350Y.mo26813c(this.f66106i, fVar2.mo1503g());
            try {
                abstractC20350Y.mo26811d(this);
                return true;
            } catch (DeadObjectException unused2) {
                mo26806A(1);
                fVar2.mo26389a("DeadObjectException thrown while running ApiCallRunner.");
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m26850f(Status status, RuntimeException runtimeException, boolean z10) {
        C20856m.m27422c(this.f66115r.f66046H);
        if ((status == null) == (runtimeException == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.f66103f.iterator();
        while (it.hasNext()) {
            AbstractC20350Y abstractC20350Y = (AbstractC20350Y) it.next();
            if (!z10 || abstractC20350Y.f66024a == 2) {
                if (status != null) {
                    abstractC20350Y.mo26809a(status);
                } else {
                    abstractC20350Y.mo26810b(runtimeException);
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m26851g(Status status) {
        C20856m.m27422c(this.f66115r.f66046H);
        m26850f(status, null, false);
    }

    /* JADX INFO: renamed from: h */
    public final void m26852h() {
        C20360e c20360e = this.f66115r;
        HandlerC1671f handlerC1671f = c20360e.f66046H;
        C20352a c20352a = this.f66105h;
        handlerC1671f.removeMessages(12, c20352a);
        HandlerC1671f handlerC1671f2 = c20360e.f66046H;
        handlerC1671f2.sendMessageDelayed(handlerC1671f2.obtainMessage(12, c20352a), c20360e.f66048a);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m26853i(boolean z10) {
        C20856m.m27422c(this.f66115r.f66046H);
        C19920a.f fVar = this.f66104g;
        if (!fVar.mo26396k() || !this.f66108k.isEmpty()) {
            return false;
        }
        C20378r c20378r = this.f66106i;
        if (c20378r.f66095a.isEmpty() && c20378r.f66096b.isEmpty()) {
            fVar.mo26389a("Timing out service connection.");
            return true;
        }
        if (!z10) {
            return false;
        }
        m26852h();
        return false;
    }

    /* JADX INFO: renamed from: j */
    public final void m26854j(C19512b c19512b) {
        HashSet hashSet = this.f66107j;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
            return;
        }
        C20351Z c20351z = (C20351Z) it.next();
        if (C20854l.m27418a(c19512b, C19512b.f62728f)) {
            this.f66104g.mo26391c();
        }
        c20351z.getClass();
        throw null;
    }

    @Override // p750le.InterfaceC20358d
    /* JADX INFO: renamed from: j1 */
    public final void mo26807j1() {
        C20360e c20360e = this.f66115r;
        if (Looper.myLooper() == c20360e.f66046H.getLooper()) {
            m26845a();
        } else {
            c20360e.f66046H.post(new RunnableC19161p(this));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    public final C19514d m26855k(C19514d[] c19514dArr) {
        if (c19514dArr == null || c19514dArr.length == 0) {
            return null;
        }
        C19514d[] c19514dArrMo26398n = this.f66104g.mo26398n();
        if (c19514dArrMo26398n == null) {
            c19514dArrMo26398n = new C19514d[0];
        }
        C1199a c1199a = new C1199a(c19514dArrMo26398n.length);
        for (C19514d c19514d : c19514dArrMo26398n) {
            c1199a.put(c19514d.f62737a, Long.valueOf(c19514d.m25883a0()));
        }
        for (C19514d c19514d2 : c19514dArr) {
            Long l = (Long) c1199a.get(c19514d2.f62737a);
            if (l == null || l.longValue() < c19514d2.m25883a0()) {
                return c19514d2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public final void m26856l(C19512b c19512b) {
        C20856m.m27422c(this.f66115r.f66046H);
        C19920a.f fVar = this.f66104g;
        String name = fVar.getClass().getName();
        String strValueOf = String.valueOf(c19512b);
        fVar.mo26389a(C2212d.m3578e(new StringBuilder(name.length() + 25 + strValueOf.length()), "onSignInFailed for ", name, " with ", strValueOf));
        m26857m(c19512b, null);
    }

    /* JADX INFO: renamed from: m */
    public final void m26857m(C19512b c19512b, RuntimeException runtimeException) {
        InterfaceC6199f interfaceC6199f;
        C20360e c20360e = this.f66115r;
        C20856m.m27422c(c20360e.f66046H);
        BinderC20341O binderC20341O = this.f66110m;
        if (binderC20341O != null && (interfaceC6199f = binderC20341O.f66014k) != null) {
            interfaceC6199f.mo5455j();
        }
        C20856m.m27422c(this.f66115r.f66046H);
        this.f66113p = null;
        SparseIntArray sparseIntArray = c20360e.f66054g.f67553a;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        m26854j(c19512b);
        if ((this.f66104g instanceof C21636d) && c19512b.f62730b != 24) {
            c20360e.f66049b = true;
            HandlerC1671f handlerC1671f = c20360e.f66046H;
            handlerC1671f.sendMessageDelayed(handlerC1671f.obtainMessage(19), 300000L);
        }
        int i10 = c19512b.f62730b;
        if (i10 == 4) {
            m26851g(C20360e.f66043Q);
            return;
        }
        if (i10 == 25) {
            m26851g(C20360e.m26822c(this.f66105h, c19512b));
            return;
        }
        LinkedList linkedList = this.f66103f;
        if (linkedList.isEmpty()) {
            this.f66113p = c19512b;
            return;
        }
        if (runtimeException != null) {
            C20856m.m27422c(c20360e.f66046H);
            m26850f(null, runtimeException, false);
            return;
        }
        if (!c20360e.f66047L) {
            m26851g(C20360e.m26822c(this.f66105h, c19512b));
            return;
        }
        C20352a c20352a = this.f66105h;
        m26850f(C20360e.m26822c(c20352a, c19512b), null, true);
        if (linkedList.isEmpty() || m26847c(c19512b) || c20360e.m26828g(c19512b, this.f66109l)) {
            return;
        }
        if (c19512b.f62730b == 18) {
            this.f66111n = true;
        }
        if (!this.f66111n) {
            m26851g(C20360e.m26822c(c20352a, c19512b));
        } else {
            HandlerC1671f handlerC1671f2 = c20360e.f66046H;
            handlerC1671f2.sendMessageDelayed(Message.obtain(handlerC1671f2, 9, c20352a), 5000L);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m26858n(AbstractC20350Y abstractC20350Y) {
        C20856m.m27422c(this.f66115r.f66046H);
        boolean zMo26396k = this.f66104g.mo26396k();
        LinkedList linkedList = this.f66103f;
        if (zMo26396k) {
            if (m26849e(abstractC20350Y)) {
                m26852h();
                return;
            } else {
                linkedList.add(abstractC20350Y);
                return;
            }
        }
        linkedList.add(abstractC20350Y);
        C19512b c19512b = this.f66113p;
        if (c19512b == null || c19512b.f62730b == 0 || c19512b.f62731c == null) {
            m26860p();
        } else {
            m26857m(c19512b, null);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m26859o() {
        C20856m.m27422c(this.f66115r.f66046H);
        Status status = C20360e.f66042M;
        m26851g(status);
        C20378r c20378r = this.f66106i;
        c20378r.getClass();
        c20378r.m26844a(false, status);
        for (C20366h.a aVar : (C20366h.a[]) this.f66108k.keySet().toArray(new C20366h.a[0])) {
            m26858n(new C20349X(aVar, new C7202l()));
        }
        m26854j(new C19512b(4, null, null));
        C19920a.f fVar = this.f66104g;
        if (fVar.mo26396k()) {
            C1557m c1557m = new C1557m();
            Objects.requireNonNull(this);
            c1557m.f5089a = this;
            fVar.mo26392d(c1557m);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: p */
    public final void m26860p() {
        C20360e c20360e = this.f66115r;
        C20856m.m27422c(c20360e.f66046H);
        C19920a.f fVar = this.f66104g;
        if (fVar.mo26396k() || fVar.mo26390b()) {
            return;
        }
        try {
            int iM27385a = c20360e.f66054g.m27385a(c20360e.f66052e, fVar);
            if (iM27385a != 0) {
                C19512b c19512b = new C19512b(iM27385a, null, null);
                new StringBuilder(fVar.getClass().getName().length() + 35 + c19512b.toString().length());
                m26857m(c19512b, null);
                return;
            }
            C20328B c20328b = new C20328B(c20360e, fVar, this.f66105h);
            if (fVar.mo1503g()) {
                BinderC20341O binderC20341O = this.f66110m;
                C20856m.m27427h(binderC20341O);
                InterfaceC6199f interfaceC6199f = binderC20341O.f66014k;
                if (interfaceC6199f != null) {
                    interfaceC6199f.mo5455j();
                }
                Integer numValueOf = Integer.valueOf(System.identityHashCode(binderC20341O));
                C20838d c20838d = binderC20341O.f66013j;
                c20838d.f67631h = numValueOf;
                HandlerC1671f handlerC1671f = binderC20341O.f66010g;
                Looper looper = handlerC1671f.getLooper();
                binderC20341O.f66014k = (InterfaceC6199f) binderC20341O.f66011h.mo4729b(binderC20341O.f66009f, looper, c20838d, c20838d.f67630g, binderC20341O, binderC20341O);
                binderC20341O.f66015l = c20328b;
                Set set = binderC20341O.f66012i;
                if (set == null || set.isEmpty()) {
                    handlerC1671f.post(new RunnableC8667e(binderC20341O));
                } else {
                    binderC20341O.f66014k.mo8462f();
                }
            }
            try {
                fVar.mo26397l(c20328b);
            } catch (SecurityException e10) {
                m26857m(new C19512b(10, null, null), e10);
            }
        } catch (IllegalStateException e11) {
            m26857m(new C19512b(10, null, null), e11);
        }
    }

    @Override // p750le.InterfaceC20371k
    /* JADX INFO: renamed from: s */
    public final void mo26808s(C19512b c19512b) {
        m26857m(c19512b, null);
    }
}
