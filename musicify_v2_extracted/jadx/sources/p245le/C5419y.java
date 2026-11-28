package p245le;

import F.C1093a;
import I3.C1283d;
import Ve.l;
import android.content.Context;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.SparseIntArray;
import androidx.biometric.e;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import p186ie.p;
import p206je.C5155b;
import p206je.C5157d;
import p227ke.a;
import p227ke.f;
import p227ke.g;
import p227ke.m;
import p283ne.AbstractC5527b;
import p283ne.C5529d;
import p283ne.C5537l;
import p283ne.C5538m;
import p324pe.d;

/* JADX INFO: renamed from: le.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5419y implements g.a, g.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedList f64459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a.f f64460g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C5396a f64461h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final r f64462i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashSet f64463j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f64464k;
    public final int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final O f64465m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f64466n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList f64467o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public C5155b f64468p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f64469q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C5400e f64470r;

    /* JADX WARN: Multi-variable type inference failed */
    public C5419y(C5400e c5400e, f fVar) {
        Objects.requireNonNull(c5400e);
        this.f64470r = c5400e;
        this.f64459f = new LinkedList();
        this.f64463j = new HashSet();
        this.f64464k = new HashMap();
        this.f64467o = new ArrayList();
        this.f64468p = null;
        this.f64469q = 0;
        Looper looper = c5400e.f64403H.getLooper();
        C5529d.a aVarA = fVar.a();
        C5529d c5529d = new C5529d(aVarA.f65975a, aVarA.f65976b, aVarA.f65977c, aVarA.f65978d);
        a.AbstractC0741a abstractC0741a = fVar.f62870d.f62855a;
        C5538m.h(abstractC0741a);
        a.f fVarB = abstractC0741a.b(fVar.f62867a, looper, c5529d, fVar.f62871e, this, this);
        Ee.g gVar = fVar.f62869c;
        if (gVar != null && (fVarB instanceof AbstractC5527b)) {
            ((AbstractC5527b) fVarB).f65944W = gVar;
        } else if (gVar == null || !(fVarB instanceof ServiceConnectionC5405j)) {
            String str = fVar.f62868b;
            if (str != null && (fVarB instanceof AbstractC5527b)) {
                ((AbstractC5527b) fVarB).f65943V = str;
            }
            if (str != null && (fVarB instanceof ServiceConnectionC5405j)) {
                ((ServiceConnectionC5405j) fVarB).getClass();
            }
        } else {
            ((ServiceConnectionC5405j) fVarB).getClass();
        }
        this.f64460g = fVarB;
        this.f64461h = fVar.f62872f;
        this.f64462i = new r();
        this.l = fVar.f62874h;
        if (!fVarB.g()) {
            this.f64465m = null;
            return;
        }
        Context context = c5400e.f64409e;
        Ge.f fVar2 = c5400e.f64403H;
        C5529d.a aVarA2 = fVar.a();
        this.f64465m = new O(context, fVar2, new C5529d(aVarA2.f65975a, aVarA2.f65976b, aVarA2.f65977c, aVarA2.f65978d));
    }

    @Override // p245le.InterfaceC5399d
    public final void A(int i10) {
        C5400e c5400e = this.f64470r;
        if (Looper.myLooper() == c5400e.f64403H.getLooper()) {
            b(i10);
        } else {
            c5400e.f64403H.post(new RunnableC5417w(this, i10));
        }
    }

    public final void a() {
        a.f fVar = this.f64460g;
        C5400e c5400e = this.f64470r;
        C5538m.c(c5400e.f64403H);
        this.f64468p = null;
        j(C5155b.f61139f);
        if (this.f64466n) {
            Ge.f fVar2 = c5400e.f64403H;
            C5396a c5396a = this.f64461h;
            fVar2.removeMessages(11, c5396a);
            c5400e.f64403H.removeMessages(9, c5396a);
            this.f64466n = false;
        }
        Iterator it = this.f64464k.values().iterator();
        while (it.hasNext()) {
            K k10 = ((J) it.next()).f64359a;
            if (k(k10.f64434b) != null) {
                it.remove();
            } else {
                try {
                    k10.f64361d.f64438a.accept(fVar, new l());
                } catch (DeadObjectException unused) {
                    A(3);
                    fVar.a("DeadObjectException thrown while calling register listener method.");
                } catch (RemoteException | RuntimeException unused2) {
                    it.remove();
                }
            }
        }
        d();
        h();
    }

    public final void b(int i10) {
        C5538m.c(this.f64470r.f64403H);
        this.f64468p = null;
        this.f64466n = true;
        String strO = this.f64460g.o();
        r rVar = this.f64462i;
        rVar.getClass();
        StringBuilder sb2 = new StringBuilder("The connection to Google Play services was lost");
        if (i10 == 1) {
            sb2.append(" due to service disconnection.");
        } else if (i10 == 3) {
            sb2.append(" due to dead object exception.");
        }
        if (strO != null) {
            sb2.append(" Last reason for disconnect: ");
            sb2.append(strO);
        }
        rVar.a(true, new Status(20, sb2.toString(), null, null));
        C5400e c5400e = this.f64470r;
        Ge.f fVar = c5400e.f64403H;
        C5396a c5396a = this.f64461h;
        fVar.sendMessageDelayed(Message.obtain(fVar, 9, c5396a), 5000L);
        Ge.f fVar2 = c5400e.f64403H;
        fVar2.sendMessageDelayed(Message.obtain(fVar2, 11, c5396a), 120000L);
        SparseIntArray sparseIntArray = c5400e.f64411g.f65897a;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        Iterator it = this.f64464k.values().iterator();
        while (it.hasNext()) {
            ((J) it.next()).getClass();
        }
    }

    public final boolean c(C5155b c5155b) {
        synchronized (C5400e.f64401T) {
            try {
                C5400e c5400e = this.f64470r;
                if (c5400e.l == null || !c5400e.f64415x.contains(this.f64461h)) {
                    return false;
                }
                C5413s c5413s = c5400e.l;
                int i10 = this.l;
                c5413s.getClass();
                a0 a0Var = new a0(c5155b, i10);
                AtomicReference atomicReference = c5413s.f64396c;
                while (!atomicReference.compareAndSet(null, a0Var)) {
                    if (atomicReference.get() != null) {
                        return true;
                    }
                }
                c5413s.f64397d.post(new b0(c5413s, a0Var));
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void d() {
        LinkedList linkedList = this.f64459f;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Y y10 = (Y) arrayList.get(i10);
            if (!this.f64460g.k()) {
                return;
            }
            if (e(y10)) {
                linkedList.remove(y10);
            }
        }
    }

    public final boolean e(Y y10) {
        if (y10 instanceof H) {
            H h3 = (H) y10;
            C5157d c5157dK = k(h3.f(this));
            if (c5157dK != null) {
                String name = this.f64460g.getClass().getName();
                String str = c5157dK.f61148a;
                long jA0 = c5157dK.a0();
                int length = name.length();
                new StringBuilder(length + 53 + String.valueOf(str).length() + 2 + String.valueOf(jA0).length() + 2);
                C5400e c5400e = this.f64470r;
                if (!c5400e.f64404L || !h3.g(this)) {
                    h3.b(new m(c5157dK));
                    return true;
                }
                C5420z c5420z = new C5420z(this.f64461h, c5157dK);
                ArrayList arrayList = this.f64467o;
                int iIndexOf = arrayList.indexOf(c5420z);
                if (iIndexOf >= 0) {
                    C5420z c5420z2 = (C5420z) arrayList.get(iIndexOf);
                    c5400e.f64403H.removeMessages(15, c5420z2);
                    c5400e.f64403H.sendMessageDelayed(Message.obtain(c5400e.f64403H, 15, c5420z2), 5000L);
                    return false;
                }
                arrayList.add(c5420z);
                c5400e.f64403H.sendMessageDelayed(Message.obtain(c5400e.f64403H, 15, c5420z), 5000L);
                c5400e.f64403H.sendMessageDelayed(Message.obtain(c5400e.f64403H, 16, c5420z), 120000L);
                C5155b c5155b = new C5155b(2, null, null);
                if (c(c5155b)) {
                    String str2 = c5157dK.f61148a;
                    long jA1 = c5157dK.a0();
                    new StringBuilder(String.valueOf(str2).length() + 61 + String.valueOf(jA1).length());
                    return false;
                }
                if (!c5400e.g(c5155b, this.l)) {
                    return false;
                }
                String str3 = c5157dK.f61148a;
                long jA2 = c5157dK.a0();
                new StringBuilder(String.valueOf(str3).length() + 55 + String.valueOf(jA2).length());
                return false;
            }
            a.f fVar = this.f64460g;
            y10.c(this.f64462i, fVar.g());
            try {
                y10.d(this);
                return true;
            } catch (DeadObjectException unused) {
                A(1);
                fVar.a("DeadObjectException thrown while running ApiCallRunner.");
            }
        } else {
            a.f fVar2 = this.f64460g;
            y10.c(this.f64462i, fVar2.g());
            try {
                y10.d(this);
                return true;
            } catch (DeadObjectException unused2) {
                A(1);
                fVar2.a("DeadObjectException thrown while running ApiCallRunner.");
            }
        }
        return true;
    }

    public final void f(Status status, RuntimeException runtimeException, boolean z10) {
        C5538m.c(this.f64470r.f64403H);
        if ((status == null) == (runtimeException == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.f64459f.iterator();
        while (it.hasNext()) {
            Y y10 = (Y) it.next();
            if (!z10 || y10.f64381a == 2) {
                if (status != null) {
                    y10.a(status);
                } else {
                    y10.b(runtimeException);
                }
                it.remove();
            }
        }
    }

    public final void g(Status status) {
        C5538m.c(this.f64470r.f64403H);
        f(status, null, false);
    }

    public final void h() {
        C5400e c5400e = this.f64470r;
        Ge.f fVar = c5400e.f64403H;
        C5396a c5396a = this.f64461h;
        fVar.removeMessages(12, c5396a);
        Ge.f fVar2 = c5400e.f64403H;
        fVar2.sendMessageDelayed(fVar2.obtainMessage(12, c5396a), c5400e.f64405a);
    }

    public final boolean i(boolean z10) {
        C5538m.c(this.f64470r.f64403H);
        a.f fVar = this.f64460g;
        if (!fVar.k() || !this.f64464k.isEmpty()) {
            return false;
        }
        r rVar = this.f64462i;
        if (rVar.f64451a.isEmpty() && rVar.f64452b.isEmpty()) {
            fVar.a("Timing out service connection.");
            return true;
        }
        if (!z10) {
            return false;
        }
        h();
        return false;
    }

    public final void j(C5155b c5155b) {
        HashSet hashSet = this.f64463j;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
            return;
        }
        Z z10 = (Z) it.next();
        if (C5537l.a(c5155b, C5155b.f61139f)) {
            this.f64460g.c();
        }
        z10.getClass();
        throw null;
    }

    @Override // p245le.InterfaceC5399d
    public final void j1() {
        C5400e c5400e = this.f64470r;
        if (Looper.myLooper() == c5400e.f64403H.getLooper()) {
            a();
        } else {
            c5400e.f64403H.post(new p(this));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C5157d k(C5157d[] c5157dArr) {
        if (c5157dArr == null || c5157dArr.length == 0) {
            return null;
        }
        C5157d[] c5157dArrN = this.f64460g.n();
        if (c5157dArrN == null) {
            c5157dArrN = new C5157d[0];
        }
        C1093a c1093a = new C1093a(c5157dArrN.length);
        for (C5157d c5157d : c5157dArrN) {
            c1093a.put(c5157d.f61148a, Long.valueOf(c5157d.a0()));
        }
        for (C5157d c5157d2 : c5157dArr) {
            Long l = (Long) c1093a.get(c5157d2.f61148a);
            if (l == null || l.longValue() < c5157d2.a0()) {
                return c5157d2;
            }
        }
        return null;
    }

    public final void l(C5155b c5155b) {
        C5538m.c(this.f64470r.f64403H);
        a.f fVar = this.f64460g;
        String name = fVar.getClass().getName();
        String strValueOf = String.valueOf(c5155b);
        fVar.a(C1283d.e(new StringBuilder(name.length() + 25 + strValueOf.length()), "onSignInFailed for ", name, " with ", strValueOf));
        m(c5155b, null);
    }

    public final void m(C5155b c5155b, RuntimeException runtimeException) {
        Se.f fVar;
        C5400e c5400e = this.f64470r;
        C5538m.c(c5400e.f64403H);
        O o10 = this.f64465m;
        if (o10 != null && (fVar = o10.f64372k) != null) {
            fVar.j();
        }
        C5538m.c(this.f64470r.f64403H);
        this.f64468p = null;
        SparseIntArray sparseIntArray = c5400e.f64411g.f65897a;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        j(c5155b);
        if ((this.f64460g instanceof d) && c5155b.f61141b != 24) {
            c5400e.f64406b = true;
            Ge.f fVar2 = c5400e.f64403H;
            fVar2.sendMessageDelayed(fVar2.obtainMessage(19), 300000L);
        }
        int i10 = c5155b.f61141b;
        if (i10 == 4) {
            g(C5400e.f64400Q);
            return;
        }
        if (i10 == 25) {
            g(C5400e.c(this.f64461h, c5155b));
            return;
        }
        LinkedList linkedList = this.f64459f;
        if (linkedList.isEmpty()) {
            this.f64468p = c5155b;
            return;
        }
        if (runtimeException != null) {
            C5538m.c(c5400e.f64403H);
            f(null, runtimeException, false);
            return;
        }
        if (!c5400e.f64404L) {
            g(C5400e.c(this.f64461h, c5155b));
            return;
        }
        C5396a c5396a = this.f64461h;
        f(C5400e.c(c5396a, c5155b), null, true);
        if (linkedList.isEmpty() || c(c5155b) || c5400e.g(c5155b, this.l)) {
            return;
        }
        if (c5155b.f61141b == 18) {
            this.f64466n = true;
        }
        if (!this.f64466n) {
            g(C5400e.c(c5396a, c5155b));
        } else {
            Ge.f fVar3 = c5400e.f64403H;
            fVar3.sendMessageDelayed(Message.obtain(fVar3, 9, c5396a), 5000L);
        }
    }

    public final void n(Y y10) {
        C5538m.c(this.f64470r.f64403H);
        boolean zK = this.f64460g.k();
        LinkedList linkedList = this.f64459f;
        if (zK) {
            if (e(y10)) {
                h();
                return;
            } else {
                linkedList.add(y10);
                return;
            }
        }
        linkedList.add(y10);
        C5155b c5155b = this.f64468p;
        if (c5155b == null || c5155b.f61141b == 0 || c5155b.f61142c == null) {
            p();
        } else {
            m(c5155b, null);
        }
    }

    public final void o() {
        C5538m.c(this.f64470r.f64403H);
        Status status = C5400e.f64399M;
        g(status);
        r rVar = this.f64462i;
        rVar.getClass();
        rVar.a(false, status);
        for (C5403h.a aVar : (C5403h.a[]) this.f64464k.keySet().toArray(new C5403h.a[0])) {
            n(new X(aVar, new l()));
        }
        j(new C5155b(4, null, null));
        a.f fVar = this.f64460g;
        if (fVar.k()) {
            G5.m mVar = new G5.m();
            Objects.requireNonNull(this);
            mVar.f5051a = this;
            fVar.d(mVar);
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
    public final void p() {
        C5400e c5400e = this.f64470r;
        C5538m.c(c5400e.f64403H);
        a.f fVar = this.f64460g;
        if (fVar.k() || fVar.b()) {
            return;
        }
        try {
            int iA = c5400e.f64411g.a(c5400e.f64409e, fVar);
            if (iA != 0) {
                C5155b c5155b = new C5155b(iA, null, null);
                new StringBuilder(fVar.getClass().getName().length() + 35 + c5155b.toString().length());
                m(c5155b, null);
                return;
            }
            B b10 = new B(c5400e, fVar, this.f64461h);
            if (fVar.g()) {
                O o10 = this.f64465m;
                C5538m.h(o10);
                Se.f fVar2 = o10.f64372k;
                if (fVar2 != null) {
                    fVar2.j();
                }
                Integer numValueOf = Integer.valueOf(System.identityHashCode(o10));
                C5529d c5529d = o10.f64371j;
                c5529d.f65974h = numValueOf;
                Ge.f fVar3 = o10.f64368g;
                Looper looper = fVar3.getLooper();
                o10.f64372k = (Se.f) o10.f64369h.b(o10.f64367f, looper, c5529d, c5529d.f65973g, o10, o10);
                o10.l = b10;
                Set set = o10.f64370i;
                if (set == null || set.isEmpty()) {
                    fVar3.post(new e(o10));
                } else {
                    o10.f64372k.f();
                }
            }
            try {
                fVar.l(b10);
            } catch (SecurityException e10) {
                m(new C5155b(10, null, null), e10);
            }
        } catch (IllegalStateException e11) {
            m(new C5155b(10, null, null), e11);
        }
    }

    @Override // p245le.InterfaceC5406k
    public final void s(C5155b c5155b) {
        m(c5155b, null);
    }
}
