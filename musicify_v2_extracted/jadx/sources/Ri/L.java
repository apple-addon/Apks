package Ri;

import Ei.InterfaceC1078k;
import Ei.X;
import Ei.a0;
import Ei.g0;
import Ei.n0;
import Hi.d0;
import Hi.e0;
import com.apple.android.music.library3.X0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import p426uj.AbstractC6333z;
import p426uj.l0;
import p426uj.o0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class L extends p288nj.m {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<Object>[] f18336m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Qi.i f18337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2042v f18338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p408tj.i<Collection<InterfaceC1078k>> f18339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p408tj.i<InterfaceC2024c> f18340e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p408tj.g<p087dj.f, Collection<a0>> f18341f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p408tj.h<p087dj.f, Ei.U> f18342g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p408tj.g<p087dj.f, Collection<a0>> f18343h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p408tj.i f18344i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p408tj.i f18345j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p408tj.i f18346k;
    public final p408tj.g<p087dj.f, List<Ei.U>> l;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC6333z f18347a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<n0> f18348b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList f18349c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<String> f18350d;

        public a(AbstractC6333z abstractC6333z, List list, ArrayList arrayList, List list2) {
            this.f18347a = abstractC6333z;
            this.f18348b = list;
            this.f18349c = arrayList;
            this.f18350d = list2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f18347a.equals(aVar.f18347a) && this.f18348b.equals(aVar.f18348b) && this.f18349c.equals(aVar.f18349c) && this.f18350d.equals(aVar.f18350d);
        }

        public final int hashCode() {
            return this.f18350d.hashCode() + F9.j.b((this.f18349c.hashCode() + F9.i.d(this.f18347a.hashCode() * 961, 31, this.f18348b)) * 31, 31, false);
        }

        public final String toString() {
            return "MethodSignatureData(returnType=" + this.f18347a + ", receiverType=null, valueParameters=" + this.f18348b + ", typeParameters=" + this.f18349c + ", hasStableParameterNames=false, errors=" + this.f18350d + ')';
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<n0> f18351a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f18352b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends n0> list, boolean z10) {
            this.f18351a = list;
            this.f18352b = z10;
        }
    }

    static {
        kotlin.jvm.internal.x xVar = new kotlin.jvm.internal.x(L.class, "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;", 0);
        kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
        f18336m = new p445vi.l[]{h3.g(xVar), H4.a.c(L.class, "propertyNamesLazy", "getPropertyNamesLazy()Ljava/util/Set;", 0, h3), H4.a.c(L.class, "classNamesLazy", "getClassNamesLazy()Ljava/util/Set;", 0, h3)};
    }

    public L(Qi.i c10, C2042v c2042v) {
        kotlin.jvm.internal.l.g(c10, "c");
        this.f18337b = c10;
        this.f18338c = c2042v;
        p408tj.c cVar = c10.f15907a.f15874a;
        Hi.C c11 = new Hi.C(this, 1);
        cVar.getClass();
        this.f18339d = new p408tj.d(cVar, c11);
        Hi.G g10 = new Hi.G(this, 2);
        cVar.getClass();
        this.f18340e = new tj.c.h(cVar, g10);
        this.f18341f = cVar.e(new F(this, 0));
        this.f18342g = cVar.f(new Hi.L(this, 1));
        this.f18343h = cVar.e(new G(this, 0));
        H h3 = new H(this);
        cVar.getClass();
        this.f18344i = new tj.c.h(cVar, h3);
        I i10 = new I(this);
        cVar.getClass();
        this.f18345j = new tj.c.h(cVar, i10);
        d0 d0Var = new d0(this, 1);
        cVar.getClass();
        this.f18346k = new tj.c.h(cVar, d0Var);
        this.l = cVar.e(new J(this, 0));
    }

    public static AbstractC6333z l(Ui.q method, Qi.i iVar) {
        kotlin.jvm.internal.l.g(method, "method");
        Si.a aVarH = X0.h(l0.COMMON, method.i().f11260a.isAnnotation(), null, 6);
        return iVar.f15910d.d(method.y(), aVarH);
    }

    public static b u(Qi.i iVar, Hi.D d10, List jValueParameters) {
        Pair pair;
        p087dj.f name;
        kotlin.jvm.internal.l.g(jValueParameters, "jValueParameters");
        p042bi.B bT0 = p042bi.v.T0(jValueParameters);
        ArrayList arrayList = new ArrayList(p042bi.p.A(bT0, 10));
        Iterator it = bT0.iterator();
        boolean z10 = false;
        boolean z11 = false;
        while (true) {
            p042bi.C c10 = (p042bi.C) it;
            if (!c10.f36212a.hasNext()) {
                return new b(p042bi.v.M0(arrayList), z11);
            }
            p042bi.A a10 = (p042bi.A) c10.next();
            int i10 = a10.f36208a;
            Ui.z zVar = (Ui.z) a10.f36209b;
            Qi.f fVarI = D1.v.i(iVar, zVar);
            Si.a aVarH = X0.h(l0.COMMON, z10, null, 7);
            boolean zD = zVar.d();
            Qi.c cVar = iVar.f15907a;
            Si.d dVar = iVar.f15910d;
            Hi.N n10 = cVar.f15887o;
            if (zD) {
                Ui.w type = zVar.getType();
                Ui.f fVar = type instanceof Ui.f ? (Ui.f) type : null;
                if (fVar == null) {
                    throw new AssertionError("Vararg parameter should be an array: " + zVar);
                }
                o0 o0VarC = dVar.c(fVar, aVarH, true);
                pair = new Pair(o0VarC, n10.f6405d.f(o0VarC));
            } else {
                pair = new Pair(dVar.d(zVar.getType(), aVarH), null);
            }
            AbstractC6333z abstractC6333z = (AbstractC6333z) pair.component1();
            AbstractC6333z abstractC6333z2 = (AbstractC6333z) pair.component2();
            if (kotlin.jvm.internal.l.c(d10.getName().e(), "equals") && jValueParameters.size() == 1 && n10.f6405d.p().equals(abstractC6333z)) {
                name = p087dj.f.o("other");
            } else {
                name = zVar.getName();
                if (name == null) {
                    z11 = true;
                }
                if (name == null) {
                    name = p087dj.f.o("p" + i10);
                }
            }
            arrayList.add(new e0(d10, null, i10, fVarI, name, abstractC6333z, false, false, false, abstractC6333z2, cVar.f15883j.a(zVar)));
            z10 = false;
        }
    }

    @Override // p288nj.m, p288nj.l
    public final Set<p087dj.f> a() {
        return (Set) D1.v.f(this.f18344i, f18336m[0]);
    }

    @Override // p288nj.m, p288nj.l
    public Collection b(p087dj.f name, Mi.c location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        return !c().contains(name) ? p042bi.x.f36258a : (Collection) ((tj.c.k) this.l).invoke(name);
    }

    @Override // p288nj.m, p288nj.l
    public final Set<p087dj.f> c() {
        return (Set) D1.v.f(this.f18345j, f18336m[1]);
    }

    @Override // p288nj.m, p288nj.o
    public Collection<InterfaceC1078k> d(p288nj.d kindFilter, p308oi.l<? super p087dj.f, Boolean> lVar) {
        kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
        return this.f18339d.invoke();
    }

    @Override // p288nj.m, p288nj.l
    public final Set<p087dj.f> e() {
        return (Set) D1.v.f(this.f18346k, f18336m[2]);
    }

    @Override // p288nj.m, p288nj.l
    public Collection<a0> f(p087dj.f name, Mi.a location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        return !a().contains(name) ? p042bi.x.f36258a : (Collection) ((tj.c.k) this.f18343h).invoke(name);
    }

    public abstract Set h(p288nj.d dVar, p288nj.k kVar);

    public abstract Set i(p288nj.d dVar, p288nj.k kVar);

    public void j(p087dj.f name, ArrayList arrayList) {
        kotlin.jvm.internal.l.g(name, "name");
    }

    public abstract InterfaceC2024c k();

    public abstract void m(LinkedHashSet linkedHashSet, p087dj.f fVar);

    public abstract void n(p087dj.f fVar, ArrayList arrayList);

    public abstract Set o(p288nj.d dVar);

    public abstract X p();

    public abstract InterfaceC1078k q();

    public boolean r(Pi.e eVar) {
        return true;
    }

    public abstract a s(Ui.q qVar, ArrayList arrayList, AbstractC6333z abstractC6333z, List list);

    /* JADX WARN: Type inference failed for: r3v2, types: [ai.k, java.lang.Object] */
    public final Pi.e t(Ui.q method) {
        Ei.B b10;
        kotlin.jvm.internal.l.g(method, "method");
        Qi.i iVar = this.f18337b;
        Pi.e eVarB1 = Pi.e.b1(q(), D1.v.i(iVar, method), method.getName(), iVar.f15907a.f15883j.a(method), this.f18340e.invoke().f(method.getName()) != null && ((ArrayList) method.g()).isEmpty());
        kotlin.jvm.internal.l.g(iVar, "<this>");
        Qi.i iVar2 = new Qi.i(iVar.f15907a, new Qi.j(iVar, eVarB1, method, 0), iVar.f15909c);
        ArrayList typeParameters = method.getTypeParameters();
        ArrayList arrayList = new ArrayList(p042bi.p.A(typeParameters, 10));
        Iterator it = typeParameters.iterator();
        while (it.hasNext()) {
            g0 g0VarA = iVar2.f15908b.a((Ui.x) it.next());
            kotlin.jvm.internal.l.d(g0VarA);
            arrayList.add(g0VarA);
        }
        b bVarU = u(iVar2, eVarB1, method.g());
        a aVarS = s(method, arrayList, l(method, iVar2), bVarU.f18351a);
        X xP = p();
        p042bi.x xVar = p042bi.x.f36258a;
        Ei.B.a aVar = Ei.B.Companion;
        boolean zIsAbstract = method.isAbstract();
        boolean zIsFinal = method.isFinal();
        aVar.getClass();
        if (zIsAbstract) {
            b10 = Ei.B.ABSTRACT;
        } else {
            b10 = !zIsFinal ? Ei.B.OPEN : Ei.B.FINAL;
        }
        eVarB1.a1(null, xP, xVar, aVarS.f18349c, aVarS.f18348b, aVarS.f18347a, b10, Ni.L.a(method.getVisibility()), p042bi.y.f36259a);
        eVarB1.c1(false, bVarU.f18352b);
        if (aVarS.f18350d.isEmpty()) {
            return eVarB1;
        }
        iVar2.f15907a.f15878e.getClass();
        throw new UnsupportedOperationException("Should not be called");
    }

    public String toString() {
        return "Lazy scope for " + q();
    }
}
