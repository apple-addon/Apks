package androidx.media3.exoplayer;

import C3.H;
import C3.InterfaceC1001t;
import C3.d0;
import F3.C;
import I3.AbstractC1278a;
import I3.g0;
import I3.h0;
import I3.n0;
import I3.r0;
import I3.v0;
import J3.InterfaceC1326a;
import J3.R0;
import R3.AbstractC1851a;
import R3.C1867q;
import R3.C1868s;
import R3.C1869t;
import R3.InterfaceC1870u;
import R3.InterfaceC1871v;
import R3.L;
import R3.r;
import R3.z;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import androidx.media3.exoplayer.drm.v;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import p509z3.M;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final R0 f32008a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f32012e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final InterfaceC1326a f32015h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final InterfaceC1001t f32016i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f32018k;
    public C l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public L f32017j = new L.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IdentityHashMap<InterfaceC1870u, c> f32010c = new IdentityHashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f32011d = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f32009b = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap<c, b> f32013f = new HashMap<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashSet f32014g = new HashSet();

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements z, androidx.media3.exoplayer.drm.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f32019a;

        public a(c cVar) {
            this.f32019a = cVar;
        }

        public final Pair<Integer, InterfaceC1871v.b> D(int i10, InterfaceC1871v.b bVar) {
            InterfaceC1871v.b bVarA;
            c cVar = this.f32019a;
            InterfaceC1871v.b bVar2 = null;
            if (bVar != null) {
                int i11 = 0;
                while (true) {
                    if (i11 >= cVar.f32026c.size()) {
                        bVarA = null;
                        break;
                    }
                    if (((InterfaceC1871v.b) cVar.f32026c.get(i11)).f16828d == bVar.f16828d) {
                        Object obj = cVar.f32025b;
                        int i12 = AbstractC1278a.f7012g;
                        bVarA = bVar.a(Pair.create(obj, bVar.f16825a));
                        break;
                    }
                    i11++;
                }
                if (bVarA == null) {
                    return null;
                }
                bVar2 = bVarA;
            }
            return Pair.create(Integer.valueOf(i10 + cVar.f32027d), bVar2);
        }

        @Override // R3.z
        public final void i(int i10, InterfaceC1871v.b bVar, final C1867q c1867q, final C1869t c1869t) {
            final Pair<Integer, InterfaceC1871v.b> pairD = D(i10, bVar);
            if (pairD != null) {
                h.this.f32016i.post(new Runnable() { // from class: I3.k0
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1326a interfaceC1326a = androidx.media3.exoplayer.h.this.f32015h;
                        Pair pair = pairD;
                        interfaceC1326a.i(((Integer) pair.first).intValue(), (InterfaceC1871v.b) pair.second, c1867q, c1869t);
                    }
                });
            }
        }

        @Override // R3.z
        public final void j(int i10, InterfaceC1871v.b bVar, final C1869t c1869t) {
            final Pair<Integer, InterfaceC1871v.b> pairD = D(i10, bVar);
            if (pairD != null) {
                h.this.f32016i.post(new Runnable() { // from class: I3.i0
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1326a interfaceC1326a = androidx.media3.exoplayer.h.this.f32015h;
                        Pair pair = pairD;
                        int iIntValue = ((Integer) pair.first).intValue();
                        InterfaceC1871v.b bVar2 = (InterfaceC1871v.b) pair.second;
                        bVar2.getClass();
                        interfaceC1326a.j(iIntValue, bVar2, c1869t);
                    }
                });
            }
        }

        @Override // R3.z
        public final void l(int i10, InterfaceC1871v.b bVar, final C1869t c1869t) {
            final Pair<Integer, InterfaceC1871v.b> pairD = D(i10, bVar);
            if (pairD != null) {
                h.this.f32016i.post(new Runnable() { // from class: I3.m0
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1326a interfaceC1326a = androidx.media3.exoplayer.h.this.f32015h;
                        Pair pair = pairD;
                        interfaceC1326a.l(((Integer) pair.first).intValue(), (InterfaceC1871v.b) pair.second, c1869t);
                    }
                });
            }
        }

        @Override // R3.z
        public final void m(int i10, InterfaceC1871v.b bVar, final C1867q c1867q, final C1869t c1869t) {
            final Pair<Integer, InterfaceC1871v.b> pairD = D(i10, bVar);
            if (pairD != null) {
                h.this.f32016i.post(new Runnable() { // from class: I3.o0
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1326a interfaceC1326a = androidx.media3.exoplayer.h.this.f32015h;
                        Pair pair = pairD;
                        interfaceC1326a.m(((Integer) pair.first).intValue(), (InterfaceC1871v.b) pair.second, c1867q, c1869t);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.j
        public final void onDrmKeysLoaded(int i10, InterfaceC1871v.b bVar, final v vVar) {
            final Pair<Integer, InterfaceC1871v.b> pairD = D(i10, bVar);
            if (pairD != null) {
                h.this.f32016i.post(new Runnable() { // from class: I3.j0
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1326a interfaceC1326a = androidx.media3.exoplayer.h.this.f32015h;
                        Pair pair = pairD;
                        interfaceC1326a.onDrmKeysLoaded(((Integer) pair.first).intValue(), (InterfaceC1871v.b) pair.second, vVar);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.j
        public final void onDrmKeysRestored(int i10, InterfaceC1871v.b bVar) {
            Pair<Integer, InterfaceC1871v.b> pairD = D(i10, bVar);
            if (pairD != null) {
                h.this.f32016i.post(new n0(this, 0, pairD));
            }
        }

        @Override // androidx.media3.exoplayer.drm.j
        public final void onDrmSessionAcquired(int i10, InterfaceC1871v.b bVar, final int i11) {
            final Pair<Integer, InterfaceC1871v.b> pairD = D(i10, bVar);
            if (pairD != null) {
                h.this.f32016i.post(new Runnable() { // from class: I3.p0
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1326a interfaceC1326a = androidx.media3.exoplayer.h.this.f32015h;
                        Pair pair = pairD;
                        interfaceC1326a.onDrmSessionAcquired(((Integer) pair.first).intValue(), (InterfaceC1871v.b) pair.second, i11);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.j
        public final void onDrmSessionManagerError(int i10, InterfaceC1871v.b bVar, final Exception exc) {
            final Pair<Integer, InterfaceC1871v.b> pairD = D(i10, bVar);
            if (pairD != null) {
                h.this.f32016i.post(new Runnable() { // from class: I3.l0
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1326a interfaceC1326a = androidx.media3.exoplayer.h.this.f32015h;
                        Pair pair = pairD;
                        interfaceC1326a.onDrmSessionManagerError(((Integer) pair.first).intValue(), (InterfaceC1871v.b) pair.second, exc);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.j
        public final void onDrmSessionReleased(int i10, InterfaceC1871v.b bVar) {
            Pair<Integer, InterfaceC1871v.b> pairD = D(i10, bVar);
            if (pairD != null) {
                h.this.f32016i.post(new H(this, 1, pairD));
            }
        }

        @Override // R3.z
        public final void u(int i10, InterfaceC1871v.b bVar, C1867q c1867q, C1869t c1869t, IOException iOException, boolean z10) {
            Pair<Integer, InterfaceC1871v.b> pairD = D(i10, bVar);
            if (pairD != null) {
                h.this.f32016i.post(new r0(this, pairD, c1867q, c1869t, iOException, z10, 0));
            }
        }

        @Override // R3.z
        public final void y(int i10, InterfaceC1871v.b bVar, final C1867q c1867q, final C1869t c1869t, final int i11) {
            final Pair<Integer, InterfaceC1871v.b> pairD = D(i10, bVar);
            if (pairD != null) {
                h.this.f32016i.post(new Runnable() { // from class: I3.q0
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1326a interfaceC1326a = androidx.media3.exoplayer.h.this.f32015h;
                        Pair pair = pairD;
                        interfaceC1326a.y(((Integer) pair.first).intValue(), (InterfaceC1871v.b) pair.second, c1867q, c1869t, i11);
                    }
                });
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InterfaceC1871v f32021a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final h0 f32022b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f32023c;

        public b(InterfaceC1871v interfaceC1871v, h0 h0Var, a aVar) {
            this.f32021a = interfaceC1871v;
            this.f32022b = h0Var;
            this.f32023c = aVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements g0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C1868s f32024a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f32027d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f32028e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList f32026c = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f32025b = new Object();

        public c(InterfaceC1871v interfaceC1871v, boolean z10) {
            this.f32024a = new C1868s(interfaceC1871v, z10);
        }

        @Override // I3.g0
        public final M a() {
            return this.f32024a.f16809o;
        }

        @Override // I3.g0
        public final Object getUid() {
            return this.f32025b;
        }
    }

    public h(d dVar, InterfaceC1326a interfaceC1326a, InterfaceC1001t interfaceC1001t, R0 r10) {
        this.f32008a = r10;
        this.f32012e = dVar;
        this.f32015h = interfaceC1326a;
        this.f32016i = interfaceC1001t;
    }

    public final M a(int i10, ArrayList arrayList, L l) {
        if (!arrayList.isEmpty()) {
            this.f32017j = l;
            for (int i11 = i10; i11 < arrayList.size() + i10; i11++) {
                c cVar = (c) arrayList.get(i11 - i10);
                ArrayList arrayList2 = this.f32009b;
                if (i11 > 0) {
                    c cVar2 = (c) arrayList2.get(i11 - 1);
                    cVar.f32027d = cVar2.f32024a.f16809o.f16786e.o() + cVar2.f32027d;
                    cVar.f32028e = false;
                    cVar.f32026c.clear();
                } else {
                    cVar.f32027d = 0;
                    cVar.f32028e = false;
                    cVar.f32026c.clear();
                }
                int iO = cVar.f32024a.f16809o.f16786e.o();
                for (int i12 = i11; i12 < arrayList2.size(); i12++) {
                    ((c) arrayList2.get(i12)).f32027d += iO;
                }
                arrayList2.add(i11, cVar);
                this.f32011d.put(cVar.f32025b, cVar);
                if (this.f32018k) {
                    e(cVar);
                    if (this.f32010c.isEmpty()) {
                        this.f32014g.add(cVar);
                    } else {
                        b bVar = this.f32013f.get(cVar);
                        if (bVar != null) {
                            bVar.f32021a.m(bVar.f32022b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final M b() {
        ArrayList arrayList = this.f32009b;
        if (arrayList.isEmpty()) {
            return M.f86495a;
        }
        int iO = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            c cVar = (c) arrayList.get(i10);
            cVar.f32027d = iO;
            iO += cVar.f32024a.f16809o.f16786e.o();
        }
        return new v0(arrayList, this.f32017j);
    }

    public final void c() {
        Iterator it = this.f32014g.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar.f32026c.isEmpty()) {
                b bVar = this.f32013f.get(cVar);
                if (bVar != null) {
                    bVar.f32021a.m(bVar.f32022b);
                }
                it.remove();
            }
        }
    }

    public final void d(c cVar) {
        if (cVar.f32028e && cVar.f32026c.isEmpty()) {
            b bVarRemove = this.f32013f.remove(cVar);
            bVarRemove.getClass();
            h0 h0Var = bVarRemove.f32022b;
            InterfaceC1871v interfaceC1871v = bVarRemove.f32021a;
            interfaceC1871v.d(h0Var);
            a aVar = bVarRemove.f32023c;
            interfaceC1871v.n(aVar);
            interfaceC1871v.f(aVar);
            this.f32014g.remove(cVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [I3.h0, R3.v$c] */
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
    public final void e(c cVar) {
        C1868s c1868s = cVar.f32024a;
        ?? r10 = new InterfaceC1871v.c() { // from class: I3.h0
            @Override // R3.InterfaceC1871v.c
            public final void a(AbstractC1851a abstractC1851a, p509z3.M m10) {
                InterfaceC1001t interfaceC1001t = this.f7083a.f32012e.f31798h;
                interfaceC1001t.removeMessages(2);
                interfaceC1001t.sendEmptyMessage(22);
            }
        };
        a aVar = new a(cVar);
        this.f32013f.put(cVar, new b(c1868s, r10, aVar));
        int i10 = d0.f1720a;
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = Looper.getMainLooper();
        }
        c1868s.o(new Handler(looperMyLooper, null), aVar);
        Looper looperMyLooper2 = Looper.myLooper();
        if (looperMyLooper2 == null) {
            looperMyLooper2 = Looper.getMainLooper();
        }
        c1868s.e(new Handler(looperMyLooper2, null), aVar);
        c1868s.c(r10, this.l, this.f32008a);
    }

    public final void f(InterfaceC1870u interfaceC1870u) {
        IdentityHashMap<InterfaceC1870u, c> identityHashMap = this.f32010c;
        c cVarRemove = identityHashMap.remove(interfaceC1870u);
        cVarRemove.getClass();
        cVarRemove.f32024a.j(interfaceC1870u);
        cVarRemove.f32026c.remove(((r) interfaceC1870u).f16799a);
        if (!identityHashMap.isEmpty()) {
            c();
        }
        d(cVarRemove);
    }

    public final void g(int i10, int i11) {
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            ArrayList arrayList = this.f32009b;
            c cVar = (c) arrayList.remove(i12);
            this.f32011d.remove(cVar.f32025b);
            int i13 = -cVar.f32024a.f16809o.f16786e.o();
            for (int i14 = i12; i14 < arrayList.size(); i14++) {
                ((c) arrayList.get(i14)).f32027d += i13;
            }
            cVar.f32028e = true;
            if (this.f32018k) {
                d(cVar);
            }
        }
    }
}
