package p506z0;

import F.H;
import F.K;
import F.L;
import F.P;
import F.Q;
import F.W;
import F.X;
import F.Y;
import Fj.m;
import H0.p;
import I.C1260q0;
import M0.C1640b;
import M0.g;
import M0.i;
import M0.n;
import Nj.C1699g;
import Nj.C1709l;
import Nj.C1725t0;
import Nj.InterfaceC1705j;
import Nj.InterfaceC1721r0;
import Qj.y0;
import Qj.z0;
import Rb.r;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p024b0.C2991b1;
import p033b9.C3087a;
import p042bi.s;
import p042bi.v;
import p042bi.x;
import p108ei.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U0 extends AbstractC7007x {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final y0 f85927A = z0.a(F0.b.f3694d);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final AtomicReference<Boolean> f85928B = new AtomicReference<>(Boolean.FALSE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f85929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C6965e f85930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C7006w0 f85931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f85932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InterfaceC1721r0 f85933e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Throwable f85934f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f85935g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f85936h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public L<Object> f85937i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final B0.c<L> f85938j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f85939k;
    public final ArrayList l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final K<Object, Object> f85940m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C2991b1 f85941n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final K<C6993p0, C6991o0> f85942o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final K<Object, Object> f85943p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList f85944q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public LinkedHashSet f85945r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public C1709l f85946s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public b f85947t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f85948u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final y0 f85949v;
    public final p<L<S0>> w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final C1725t0 f85950x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final e f85951y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final c f85952z;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f85953a;

        public b(Throwable th2) {
            this.f85953a = th2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ d[] $VALUES;
        public static final d Idle;
        public static final d Inactive;
        public static final d InactivePendingWork;
        public static final d PendingWork;
        public static final d ShutDown;
        public static final d ShuttingDown;

        static {
            d dVar = new d("ShutDown", 0);
            ShutDown = dVar;
            d dVar2 = new d("ShuttingDown", 1);
            ShuttingDown = dVar2;
            d dVar3 = new d("Inactive", 2);
            Inactive = dVar3;
            d dVar4 = new d("InactivePendingWork", 3);
            InactivePendingWork = dVar4;
            d dVar5 = new d("Idle", 4);
            Idle = dVar5;
            d dVar6 = new d("PendingWork", 5);
            PendingWork = dVar6;
            d[] dVarArr = {dVar, dVar2, dVar3, dVar4, dVar5, dVar6};
            $VALUES = dVarArr;
            $ENTRIES = C4609h0.e(dVarArr);
        }

        public d() {
            throw null;
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }
    }

    public U0(e eVar) {
        C6965e c6965e = new C6965e(new m(this, 16));
        this.f85930b = c6965e;
        this.f85931c = new C7006w0(new C1260q0(this, 16));
        this.f85932d = new Object();
        this.f85935g = new ArrayList();
        this.f85937i = new L<>((Object) null);
        this.f85938j = new B0.c<>(0, new L[16]);
        this.f85939k = new ArrayList();
        this.l = new ArrayList();
        this.f85940m = B0.b.b();
        this.f85941n = new C2991b1();
        this.f85942o = W.b();
        this.f85943p = B0.b.b();
        this.f85949v = z0.a(d.Inactive);
        this.w = new p<>();
        C1725t0 c1725t0 = new C1725t0((InterfaceC1721r0) eVar.get(InterfaceC1721r0.a.f13653a));
        c1725t0.G(new D0.b(this, 10));
        this.f85950x = c1725t0;
        this.f85951y = eVar.plus(c6965e).plus(c1725t0);
        this.f85952z = new c();
    }

    public static final void A(U0 u9, C6993p0 c6993p0, C6993p0 c6993p1) {
        ArrayList arrayList = c6993p1.f86118h;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                C6993p0 c6993p2 = (C6993p0) arrayList.get(i10);
                C2991b1 c2991b1 = u9.f85941n;
                C6989n0<Object> c6989n0 = c6993p2.f86111a;
                B0.b.a((K) c2991b1.f34472a, c6989n0, new C7002u0(c6993p2, c6993p0));
                B0.b.a((K) c2991b1.f34473b, c6993p0, c6989n0);
                A(u9, c6993p0, c6993p2);
            }
        }
    }

    public static final void J(ArrayList arrayList, U0 u9, L l) {
        arrayList.clear();
        synchronized (u9.f85932d) {
            try {
                Iterator it = u9.l.iterator();
                while (it.hasNext()) {
                    C6993p0 c6993p0 = (C6993p0) it.next();
                    if (l.c(c6993p0.f86113c, l)) {
                        arrayList.add(c6993p0);
                        it.remove();
                    }
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void y(C1640b c1640b) {
        try {
            if (c1640b.w() instanceof i.a) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
            c1640b.c();
        } catch (Throwable th2) {
            c1640b.c();
            throw th2;
        }
    }

    public final InterfaceC1705j<Unit> B() {
        d dVar;
        y0 y0Var = this.f85949v;
        int iCompareTo = ((d) y0Var.getValue()).compareTo(d.ShuttingDown);
        ArrayList arrayList = this.l;
        ArrayList arrayList2 = this.f85939k;
        B0.c<L> cVar = this.f85938j;
        if (iCompareTo > 0) {
            if (this.f85947t != null) {
                dVar = d.Inactive;
            } else if (this.f85933e == null) {
                this.f85937i = new L<>((Object) null);
                cVar.o();
                dVar = (C() || E()) ? d.InactivePendingWork : d.Inactive;
            } else {
                dVar = (cVar.f757c != 0 || this.f85937i.c() || !arrayList2.isEmpty() || !arrayList.isEmpty() || C() || E() || this.f85940m.f()) ? d.PendingWork : d.Idle;
            }
            y0Var.setValue(dVar);
            if (dVar != d.PendingWork) {
                return null;
            }
            C1709l c1709l = this.f85946s;
            this.f85946s = null;
            return c1709l;
        }
        List<L> listG = G();
        int size = listG.size();
        for (int i10 = 0; i10 < size; i10++) {
            listG.get(i10);
        }
        this.f85935g.clear();
        this.f85936h = x.f36258a;
        this.f85937i = new L<>((Object) null);
        cVar.o();
        arrayList2.clear();
        arrayList.clear();
        this.f85944q = null;
        C1709l c1709l2 = this.f85946s;
        if (c1709l2 != null) {
            c1709l2.q(null);
        }
        this.f85946s = null;
        this.f85947t = null;
        return null;
    }

    public final boolean C() {
        return !this.f85948u && (this.f85930b.f86010b.f5917c.get() & 134217727) > 0;
    }

    public final boolean D() {
        return this.f85938j.f757c != 0 || C() || E() || this.f85940m.f();
    }

    public final boolean E() {
        return !this.f85948u && (this.f85931c.f86202b.f5917c.get() & 134217727) > 0;
    }

    public final boolean F() {
        boolean z10;
        synchronized (this.f85932d) {
            z10 = this.f85937i.c() || this.f85938j.f757c != 0 || C() || E();
        }
        return z10;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List<z0.L>] */
    public final List<L> G() {
        ?? r10 = this.f85936h;
        if (r10 != 0) {
            return r10;
        }
        ArrayList arrayList = this.f85935g;
        List<L> arrayList2 = arrayList.isEmpty() ? x.f36258a : new ArrayList(arrayList);
        this.f85936h = arrayList2;
        return arrayList2;
    }

    public final void H() {
        InterfaceC1705j<Unit> interfaceC1705jB;
        synchronized (this.f85932d) {
            interfaceC1705jB = B();
            if (((d) this.f85949v.getValue()).compareTo(d.ShuttingDown) <= 0) {
                throw L0.a.c("Recomposer shutdown; frame clock awaiter will never resume", this.f85934f);
            }
        }
        if (interfaceC1705jB != null) {
            ((C1709l) interfaceC1705jB).resumeWith(Unit.f62964a);
        }
    }

    public final void I(L l) {
        synchronized (this.f85932d) {
            ArrayList arrayList = this.l;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (l.c(((C6993p0) arrayList.get(i10)).f86113c, l)) {
                    Unit unit = Unit.f62964a;
                    ArrayList arrayList2 = new ArrayList();
                    J(arrayList2, this, l);
                    while (!arrayList2.isEmpty()) {
                        K(arrayList2, null);
                        J(arrayList2, this, l);
                    }
                    return;
                }
            }
        }
    }

    public final List<L> K(List<C6993p0> list, L<Object> l) {
        C1640b c1640bC;
        ArrayList arrayList;
        HashMap map = new HashMap(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            C6993p0 c6993p0 = list.get(i10);
            L l10 = c6993p0.f86113c;
            Object arrayList2 = map.get(l10);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map.put(l10, arrayList2);
            }
            ((ArrayList) arrayList2).add(c6993p0);
        }
        for (Map.Entry entry : map.entrySet()) {
            L l11 = (L) entry.getKey();
            List list2 = (List) entry.getValue();
            if (l11.t()) {
                C7003v.a("Check failed");
            }
            C3087a c3087a = new C3087a(l11, 9);
            com.apple.mediaservices.amsuikit.pageview.b bVar = new com.apple.mediaservices.amsuikit.pageview.b(l11, 2, l);
            g gVarJ = n.j();
            C1640b c1640b = gVarJ instanceof C1640b ? (C1640b) gVarJ : null;
            if (c1640b == null || (c1640bC = c1640b.C(c3087a, bVar)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                g gVarJ2 = c1640bC.j();
                try {
                    synchronized (this.f85932d) {
                        try {
                            arrayList = new ArrayList(list2.size());
                            int size2 = list2.size();
                            for (int i11 = 0; i11 < size2; i11++) {
                                C6993p0 c6993p1 = (C6993p0) list2.get(i11);
                                Object objC = B0.b.c(this.f85940m, c6993p1.f86111a);
                                C6993p0 c6993p2 = (C6993p0) objC;
                                if (c6993p2 != null) {
                                    this.f85941n.c(c6993p2);
                                }
                                arrayList.add(new Pair(c6993p1, objC));
                            }
                            int size3 = arrayList.size();
                            for (int i12 = 0; i12 < size3; i12++) {
                                Pair pair = (Pair) arrayList.get(i12);
                                if (pair.getSecond() == null) {
                                    if (((K) this.f85941n.f34472a).a(((C6993p0) pair.getFirst()).f86111a)) {
                                        ArrayList arrayList3 = new ArrayList(arrayList.size());
                                        int size4 = arrayList.size();
                                        for (int i13 = 0; i13 < size4; i13++) {
                                            Pair pair2 = (Pair) arrayList.get(i13);
                                            if (pair2.getSecond() == null) {
                                                C2991b1 c2991b1 = this.f85941n;
                                                C6989n0<Object> c6989n0 = ((C6993p0) pair2.getFirst()).f86111a;
                                                K k10 = (K) c2991b1.f34472a;
                                                C7002u0 c7002u0 = (C7002u0) B0.b.c(k10, c6989n0);
                                                if (k10.e()) {
                                                    ((K) c2991b1.f34473b).g();
                                                }
                                                if (c7002u0 != null) {
                                                    C6993p0 c6993p3 = c7002u0.f86185a;
                                                    B0.b.a(this.f85943p, c7002u0.f86186b, c6993p3);
                                                    pair2 = new Pair(pair2.getFirst(), c6993p3);
                                                }
                                            }
                                            arrayList3.add(pair2);
                                        }
                                        arrayList = arrayList3;
                                        break;
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    int size5 = arrayList.size();
                    for (int i14 = 0; i14 < size5; i14++) {
                        if (((Pair) arrayList.get(i14)).getSecond() != null) {
                            int size6 = arrayList.size();
                            for (int i15 = 0; i15 < size6; i15++) {
                                if (((Pair) arrayList.get(i15)).getSecond() == null) {
                                    ArrayList arrayList4 = new ArrayList(arrayList.size());
                                    int size7 = arrayList.size();
                                    for (int i16 = 0; i16 < size7; i16++) {
                                        Pair pair3 = (Pair) arrayList.get(i16);
                                        C6993p0 c6993p4 = pair3.getSecond() == null ? (C6993p0) pair3.getFirst() : null;
                                        if (c6993p4 != null) {
                                            arrayList4.add(c6993p4);
                                        }
                                    }
                                    synchronized (this.f85932d) {
                                        s.D(arrayList4, this.l);
                                        Unit unit = Unit.f62964a;
                                    }
                                    ArrayList arrayList5 = new ArrayList(arrayList.size());
                                    int size8 = arrayList.size();
                                    for (int i17 = 0; i17 < size8; i17++) {
                                        Object obj = arrayList.get(i17);
                                        if (((Pair) obj).getSecond() != null) {
                                            arrayList5.add(obj);
                                        }
                                    }
                                    arrayList = arrayList5;
                                    break;
                                }
                            }
                            break;
                        }
                    }
                    l11.o(arrayList);
                    Unit unit2 = Unit.f62964a;
                    g.q(gVarJ2);
                    y(c1640bC);
                } catch (Throwable th3) {
                    g.q(gVarJ2);
                    throw th3;
                }
            } catch (Throwable th4) {
                y(c1640bC);
                throw th4;
            }
        }
        return v.M0(map.keySet());
    }

    public final L L(L l, L<Object> l10) {
        LinkedHashSet linkedHashSet;
        C1640b c1640bC;
        if (!l.t() && !l.e() && ((linkedHashSet = this.f85945r) == null || !linkedHashSet.contains(l))) {
            C3087a c3087a = new C3087a(l, 9);
            com.apple.mediaservices.amsuikit.pageview.b bVar = new com.apple.mediaservices.amsuikit.pageview.b(l, 2, l10);
            g gVarJ = n.j();
            C1640b c1640b = gVarJ instanceof C1640b ? (C1640b) gVarJ : null;
            if (c1640b == null || (c1640bC = c1640b.C(c3087a, bVar)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                g gVarJ2 = c1640bC.j();
                if (l10 != null) {
                    try {
                        if (l10.c()) {
                            l.g(new r(l10, 3, l));
                        }
                    } catch (Throwable th2) {
                        g.q(gVarJ2);
                        throw th2;
                    }
                }
                boolean zL = l.l();
                g.q(gVarJ2);
                y(c1640bC);
                if (zL) {
                    return l;
                }
            } catch (Throwable th3) {
                y(c1640bC);
                throw th3;
            }
        }
        return null;
    }

    public final void M(Throwable th2, L l) throws Throwable {
        if (!f85928B.get().booleanValue() || (th2 instanceof C6986m)) {
            synchronized (this.f85932d) {
                b bVar = this.f85947t;
                if (bVar != null) {
                    throw bVar.f85953a;
                }
                this.f85947t = new b(th2);
                Unit unit = Unit.f62964a;
            }
            throw th2;
        }
        synchronized (this.f85932d) {
            try {
                this.f85939k.clear();
                this.f85938j.o();
                this.f85937i = new L<>((Object) null);
                this.l.clear();
                this.f85940m.g();
                this.f85942o.g();
                this.f85947t = new b(th2);
                if (l != null) {
                    O(l);
                }
                B();
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final boolean N() {
        boolean zD;
        synchronized (this.f85932d) {
            if (this.f85937i.b()) {
                return D();
            }
            List<L> listG = G();
            B0.e eVar = new B0.e(this.f85937i);
            this.f85937i = new L<>((Object) null);
            try {
                int size = listG.size();
                for (int i10 = 0; i10 < size; i10++) {
                    listG.get(i10).h(eVar);
                    if (((d) this.f85949v.getValue()).compareTo(d.ShuttingDown) <= 0) {
                        break;
                    }
                }
                synchronized (this.f85932d) {
                    if (B() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    zD = D();
                }
                return zD;
            } catch (Throwable th2) {
                synchronized (this.f85932d) {
                    L<Object> l = this.f85937i;
                    l.getClass();
                    Iterator<T> it = eVar.iterator();
                    while (it.hasNext()) {
                        l.k(it.next());
                    }
                    throw th2;
                }
            }
        }
    }

    public final void O(L l) {
        ArrayList arrayList = this.f85944q;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f85944q = arrayList;
        }
        if (!arrayList.contains(l)) {
            arrayList.add(l);
        }
        if (this.f85935g.remove(l)) {
            this.f85936h = null;
        }
    }

    public final Object P(p150gi.i iVar) throws Throwable {
        Object objF = C1699g.f(this.f85930b, new W0(this, new Y0(this, null), C6987m0.a(iVar.getContext()), null), iVar);
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        if (objF != aVar) {
            objF = Unit.f62964a;
        }
        return objF == aVar ? objF : Unit.f62964a;
    }

    @Override // p506z0.AbstractC7007x
    public final void a(L l, p308oi.p<? super InterfaceC6988n, ? super Integer, Unit> pVar) throws Throwable {
        d dVar;
        boolean zContains;
        C1640b c1640bC;
        boolean zT = l.t();
        synchronized (this.f85932d) {
            d dVar2 = (d) this.f85949v.getValue();
            dVar = d.ShuttingDown;
            zContains = dVar2.compareTo(dVar) > 0 ? true ^ G().contains(l) : true;
        }
        try {
            C3087a c3087a = new C3087a(l, 9);
            com.apple.mediaservices.amsuikit.pageview.b bVar = new com.apple.mediaservices.amsuikit.pageview.b(l, 2, null);
            g gVarJ = n.j();
            C1640b c1640b = gVarJ instanceof C1640b ? (C1640b) gVarJ : null;
            if (c1640b == null || (c1640bC = c1640b.C(c3087a, bVar)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                g gVarJ2 = c1640bC.j();
                try {
                    l.s(pVar);
                    Unit unit = Unit.f62964a;
                    g.q(gVarJ2);
                    y(c1640bC);
                    synchronized (this.f85932d) {
                        if (((d) this.f85949v.getValue()).compareTo(dVar) > 0 && !G().contains(l)) {
                            this.f85935g.add(l);
                            this.f85936h = null;
                        }
                    }
                    if (!zT) {
                        n.j().m();
                    }
                    try {
                        I(l);
                        try {
                            l.r();
                            l.f();
                            if (zT) {
                                return;
                            }
                            n.j().m();
                        } catch (Throwable th2) {
                            M(th2, null);
                        }
                    } catch (Throwable th3) {
                        M(th3, l);
                    }
                } catch (Throwable th4) {
                    g.q(gVarJ2);
                    throw th4;
                }
            } catch (Throwable th5) {
                y(c1640bC);
                throw th5;
            }
        } catch (Throwable th6) {
            if (zContains) {
                synchronized (this.f85932d) {
                    Unit unit2 = Unit.f62964a;
                }
            }
            M(th6, l);
        }
    }

    @Override // p506z0.AbstractC7007x
    public final X<S0> b(L l, InterfaceC6979i1 interfaceC6979i1, p308oi.p<? super InterfaceC6988n, ? super Integer, Unit> pVar) {
        p<L<S0>> pVar2 = this.w;
        try {
            InterfaceC6979i1 interfaceC6979i1Q = l.q(interfaceC6979i1);
            try {
                a(l, pVar);
                L<Object> lA = pVar2.a();
                if (lA == null) {
                    lA = Y.f3559a;
                    l.e(lA, "null cannot be cast to non-null type androidx.collection.ScatterSet<E of androidx.collection.ScatterSetKt.emptyScatterSet>");
                }
                l.q(interfaceC6979i1Q);
                pVar2.b(null);
                return lA;
            } catch (Throwable th2) {
                l.q(interfaceC6979i1Q);
                throw th2;
            }
        } catch (Throwable th3) {
            pVar2.b(null);
            throw th3;
        }
    }

    @Override // p506z0.AbstractC7007x
    public final void c(C6993p0 c6993p0) {
        InterfaceC1705j<Unit> interfaceC1705jB;
        synchronized (this.f85932d) {
            try {
                B0.b.a(this.f85940m, c6993p0.f86111a, c6993p0);
                if (c6993p0.f86118h != null) {
                    A(this, c6993p0, c6993p0);
                }
                interfaceC1705jB = B();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (interfaceC1705jB != null) {
            ((C1709l) interfaceC1705jB).resumeWith(Unit.f62964a);
        }
    }

    @Override // p506z0.AbstractC7007x
    public final boolean e() {
        return f85928B.get().booleanValue();
    }

    @Override // p506z0.AbstractC7007x
    public final boolean f() {
        return false;
    }

    @Override // p506z0.AbstractC7007x
    public final boolean g() {
        return false;
    }

    @Override // p506z0.AbstractC7007x
    public final long h() {
        return ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
    }

    @Override // p506z0.AbstractC7007x
    public final InterfaceC7005w i() {
        return null;
    }

    @Override // p506z0.AbstractC7007x
    public final e k() {
        return this.f85951y;
    }

    @Override // p506z0.AbstractC7007x
    public final boolean l() {
        return false;
    }

    @Override // p506z0.AbstractC7007x
    public final void m(L l) {
        InterfaceC1705j<Unit> interfaceC1705jB;
        synchronized (this.f85932d) {
            if (this.f85938j.q(l)) {
                interfaceC1705jB = null;
            } else {
                this.f85938j.e(l);
                interfaceC1705jB = B();
            }
        }
        if (interfaceC1705jB != null) {
            ((C1709l) interfaceC1705jB).resumeWith(Unit.f62964a);
        }
    }

    @Override // p506z0.AbstractC7007x
    public final void n(C6993p0 c6993p0, C6991o0 c6991o0, InterfaceC6959c<?> interfaceC6959c) {
        P p8;
        boolean z10;
        boolean z11 = true;
        synchronized (this.f85932d) {
            try {
                this.f85942o.m(c6993p0, c6991o0);
                Object objD = this.f85943p.d(c6993p0);
                if (objD == null) {
                    P p10 = Q.f3530b;
                    l.e(p10, "null cannot be cast to non-null type androidx.collection.ObjectList<E of androidx.collection.ObjectListKt.emptyObjectList>");
                    p8 = p10;
                } else if (objD instanceof H) {
                    p8 = (P) objD;
                } else {
                    Object[] objArr = Q.f3529a;
                    H h3 = new H(1);
                    h3.g(objD);
                    p8 = h3;
                }
                if (p8.e()) {
                    K kB = c6991o0.b(interfaceC6959c, p8);
                    Object[] objArr2 = kB.f3548b;
                    Object[] objArr3 = kB.f3549c;
                    long[] jArr = kB.f3547a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i10 = 0;
                        while (true) {
                            long j10 = jArr[i10];
                            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i11 = 8 - ((~(i10 - length)) >>> 31);
                                int i12 = 0;
                                while (i12 < i11) {
                                    if ((255 & j10) < 128) {
                                        int i13 = (i10 << 3) + i12;
                                        Object obj = objArr2[i13];
                                        this.f85942o.m((C6993p0) obj, (C6991o0) objArr3[i13]);
                                    }
                                    j10 >>= 8;
                                    i12++;
                                    z11 = z11;
                                }
                                z10 = z11;
                                if (i11 != 8) {
                                    break;
                                }
                            } else {
                                z10 = z11;
                            }
                            if (i10 == length) {
                                break;
                            }
                            i10++;
                            z11 = z10;
                        }
                    }
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p506z0.AbstractC7007x
    public final C6991o0 o(C6993p0 c6993p0) {
        C6991o0 c6991o0K;
        synchronized (this.f85932d) {
            c6991o0K = this.f85942o.k(c6993p0);
        }
        return c6991o0K;
    }

    @Override // p506z0.AbstractC7007x
    public final X<S0> p(L l, InterfaceC6979i1 interfaceC6979i1, X<S0> x10) {
        p<L<S0>> pVar = this.w;
        try {
            N();
            l.h(new B0.e(x10));
            InterfaceC6979i1 interfaceC6979i1Q = l.q(interfaceC6979i1);
            try {
                L L5 = L(l, null);
                if (L5 != null) {
                    I(l);
                    L5.r();
                    L5.f();
                }
                L<Object> lA = pVar.a();
                if (lA == null) {
                    lA = Y.f3559a;
                    l.e(lA, "null cannot be cast to non-null type androidx.collection.ScatterSet<E of androidx.collection.ScatterSetKt.emptyScatterSet>");
                }
                l.q(interfaceC6979i1Q);
                pVar.b(null);
                return lA;
            } catch (Throwable th2) {
                l.q(interfaceC6979i1Q);
                throw th2;
            }
        } catch (Throwable th3) {
            pVar.b(null);
            throw th3;
        }
    }

    @Override // p506z0.AbstractC7007x
    public final void s(S0 s10) {
        p<L<S0>> pVar = this.w;
        L<S0> lA = pVar.a();
        if (lA == null) {
            lA = Y.a();
            pVar.b(lA);
        }
        lA.d(s10);
    }

    @Override // p506z0.AbstractC7007x
    public final void t(A a10) {
        synchronized (this.f85932d) {
            try {
                LinkedHashSet linkedHashSet = this.f85945r;
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    this.f85945r = linkedHashSet;
                }
                linkedHashSet.add(a10);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p506z0.AbstractC7007x
    public final InterfaceC6968f u(androidx.compose.ui.platform.c cVar) {
        C7006w0 c7006w0 = this.f85931c;
        c7006w0.getClass();
        C7006w0.a aVar = new C7006w0.a();
        aVar.f86204a = cVar;
        return c7006w0.f86202b.a(aVar, c7006w0.f86203c);
    }

    @Override // p506z0.AbstractC7007x
    public final void x(A a10) {
        synchronized (this.f85932d) {
            if (this.f85935g.remove(a10)) {
                this.f85936h = null;
            }
            this.f85938j.s(a10);
            this.f85939k.remove(a10);
            Unit unit = Unit.f62964a;
        }
    }

    public final void z() {
        synchronized (this.f85932d) {
            try {
                if (((d) this.f85949v.getValue()).compareTo(d.Idle) >= 0) {
                    this.f85949v.setValue(d.ShuttingDown);
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f85950x.a(null);
    }

    @Override // p506z0.AbstractC7007x
    public final void q(Set<N0.e> set) {
    }
}
