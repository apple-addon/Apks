package Ri;

import Ei.C1084q;
import Ei.EnumC1073f;
import Ei.InterfaceC1071d;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1078k;
import Ei.Z;
import Ei.e0;
import Ei.g0;
import Ei.q0;
import Hi.AbstractC1217p;
import Ni.EnumC1676b;
import Vi.a0;
import com.apple.android.music.library3.X0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import p426uj.AbstractC6310b;
import p426uj.AbstractC6333z;
import p426uj.W;
import p426uj.Y;
import p426uj.f0;
import p426uj.k0;
import p426uj.l0;
import p426uj.p0;

/* JADX INFO: renamed from: Ri.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2035n extends AbstractC1217p implements Pi.c {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final Set<String> f18404Y = p042bi.n.q0(new String[]{"equals", "hashCode", "getClass", "wait", "notify", "notifyAll", "toString"});

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final q0 f18405H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final boolean f18406L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final a f18407M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final C2042v f18408Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final Z<C2042v> f18409T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final p288nj.h f18410U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final T f18411V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final Qi.f f18412W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final p408tj.i<List<g0>> f18413X;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Qi.i f18414g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Ui.g f18415h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final InterfaceC1072e f18416j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Qi.i f18417k;
    public final p020ai.t l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final EnumC1073f f18418x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Ei.B f18419y;

    /* JADX INFO: renamed from: Ri.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends AbstractC6310b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p408tj.i<List<g0>> f18420c;

        public a() {
            super(C2035n.this.f18417k.f15907a.f15874a);
            p408tj.c cVar = C2035n.this.f18417k.f15907a.f15874a;
            C2034m c2034m = new C2034m(C2035n.this, 0);
            cVar.getClass();
            this.f18420c = new tj.c.h(cVar, c2034m);
        }

        @Override // p426uj.AbstractC6310b, p426uj.Y
        public final InterfaceC1075h d() {
            return C2035n.this;
        }

        @Override // p426uj.Y
        public final boolean e() {
            return true;
        }

        /* JADX WARN: Code duplicated, block: B:100:0x022c A[LOOP:1: B:98:0x0226->B:100:0x022c, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:103:0x0247  */
        /* JADX WARN: Code duplicated, block: B:105:0x024d  */
        /* JADX WARN: Code duplicated, block: B:108:0x0254  */
        /* JADX WARN: Code duplicated, block: B:49:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:4:0x002a  */
        /* JADX WARN: Code duplicated, block: B:74:0x018d  */
        /* JADX WARN: Code duplicated, block: B:77:0x01c6  */
        /* JADX WARN: Code duplicated, block: B:80:0x01d3  */
        /* JADX WARN: Code duplicated, block: B:83:0x01dc  */
        /* JADX WARN: Code duplicated, block: B:84:0x01e1  */
        /* JADX WARN: Code duplicated, block: B:93:0x01f7  */
        /* JADX WARN: Code duplicated, block: B:94:0x020a  */
        /* JADX WARN: Code duplicated, block: B:97:0x0217  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // p426uj.AbstractC6314f
        public final Collection<AbstractC6333z> g() {
            String str;
            p087dj.c cVar;
            p087dj.c cVar2;
            ArrayList arrayList;
            p426uj.H hB;
            InterfaceC1072e interfaceC1072e;
            AbstractC6333z abstractC6333zJ;
            List listL;
            ArrayList arrayList2;
            AbstractC6333z abstractC6333zD;
            AbstractC6333z abstractC6333zB;
            Y yN0;
            Y yN1;
            C2035n c2035n = C2035n.this;
            Collection<Ui.j> collectionB = c2035n.f18415h.b();
            ArrayList arrayList3 = new ArrayList(collectionB.size());
            ArrayList<Ui.w> arrayList4 = new ArrayList(0);
            p087dj.c PURELY_IMPLEMENTS_ANNOTATION = Ni.B.f13465n;
            kotlin.jvm.internal.l.f(PURELY_IMPLEMENTS_ANNOTATION, "PURELY_IMPLEMENTS_ANNOTATION");
            Fi.b bVarX = c2035n.f18412W.x(PURELY_IMPLEMENTS_ANNOTATION);
            if (bVarX != null) {
                Object objA0 = p042bi.v.A0(bVarX.a().values());
                p190ij.x xVar = objA0 instanceof p190ij.x ? (p190ij.x) objA0 : null;
                if (xVar != null && (str = (String) xVar.f59905a) != null) {
                    p087dj.k kVar = p087dj.k.BEGINNING;
                    int i10 = 0;
                    while (true) {
                        if (i10 < str.length()) {
                            char cCharAt = str.charAt(i10);
                            int i11 = dj.e.a.f56904a[kVar.ordinal()];
                            if (i11 != 1 && i11 != 2) {
                                if (i11 != 3) {
                                    throw new p020ai.n();
                                }
                                if (cCharAt == '.') {
                                    kVar = p087dj.k.AFTER_DOT;
                                } else if (!Character.isJavaIdentifierPart(cCharAt)) {
                                }
                                i10++;
                            } else if (Character.isJavaIdentifierStart(cCharAt)) {
                                kVar = p087dj.k.MIDDLE;
                                i10++;
                            }
                        } else if (kVar != p087dj.k.AFTER_DOT) {
                            cVar = new p087dj.c(str);
                            break;
                        }
                        cVar = null;
                        break;
                    }
                }
                cVar = null;
                break;
            }
            cVar = null;
            break;
            if (cVar == null || cVar.f56897a.c() || !cVar.c(Bi.s.f1487k)) {
                cVar = null;
            }
            Qi.i iVar = c2035n.f18417k;
            if (cVar == null) {
                LinkedHashMap linkedHashMap = Ni.n.f13522a;
                cVar2 = Ni.n.f13523b.get(p232kj.d.g(c2035n));
                if (cVar2 == null) {
                    hB = null;
                }
                for (Ui.j jVar : collectionB) {
                    abstractC6333zD = iVar.f15910d.d(jVar, X0.h(l0.SUPERTYPE, false, null, 7));
                    Vi.Y y10 = iVar.f15907a.f15890r;
                    y10.getClass();
                    abstractC6333zB = y10.b(new a0(null, false, iVar, EnumC1676b.TYPE_USE, true), abstractC6333zD, p042bi.x.f36258a, null, false);
                    if (abstractC6333zB != null) {
                        abstractC6333zD = abstractC6333zB;
                    }
                    if (abstractC6333zD.n0().d() instanceof Ei.H.b) {
                        arrayList4.add(jVar);
                    }
                    yN0 = abstractC6333zD.n0();
                    if (hB != null) {
                        yN1 = hB.n0();
                    } else {
                        yN1 = null;
                    }
                    if (!kotlin.jvm.internal.l.c(yN0, yN1) && !Bi.m.y(abstractC6333zD)) {
                        arrayList3.add(abstractC6333zD);
                    }
                }
                interfaceC1072e = c2035n.f18416j;
                if (interfaceC1072e != null) {
                    abstractC6333zJ = k0.e(Di.z.a(interfaceC1072e, c2035n)).j(interfaceC1072e.m(), p0.INVARIANT);
                } else {
                    abstractC6333zJ = null;
                }
                B3.h.e(arrayList3, abstractC6333zJ);
                B3.h.e(arrayList3, hB);
                if (!arrayList4.isEmpty()) {
                    if (arrayList3.isEmpty()) {
                        listL = Bd.c.l(iVar.f15907a.f15887o.f6405d.e());
                    } else {
                        listL = p042bi.v.M0(arrayList3);
                    }
                    return listL;
                }
                Qi.c cVar3 = iVar.f15907a;
                arrayList2 = new ArrayList(p042bi.p.A(arrayList4, 10));
                for (Ui.w wVar : arrayList4) {
                    kotlin.jvm.internal.l.e(wVar, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.structure.JavaClassifierType");
                    arrayList2.add(((Ui.j) wVar).z());
                }
                cVar3.f15879f.b(c2035n, arrayList2);
                throw null;
            }
            cVar2 = cVar;
            Qi.c cVar4 = iVar.f15907a;
            Mi.c location = Mi.c.FROM_JAVA_LOADER;
            int i12 = p232kj.d.f62951a;
            Hi.N n10 = cVar4.f15887o;
            kotlin.jvm.internal.l.g(n10, "<this>");
            kotlin.jvm.internal.l.g(location, "location");
            p087dj.d dVar = cVar2.f56897a;
            dVar.c();
            InterfaceC1075h interfaceC1075hG = ((p288nj.a) n10.o0(cVar2.b()).l()).g(dVar.f(), location);
            InterfaceC1072e interfaceC1072e2 = interfaceC1075hG instanceof InterfaceC1072e ? (InterfaceC1072e) interfaceC1075hG : null;
            if (interfaceC1072e2 == null) {
                hB = null;
            } else {
                int size = interfaceC1072e2.i().getParameters().size();
                List<g0> parameters = c2035n.f18407M.getParameters();
                kotlin.jvm.internal.l.f(parameters, "getParameters(...)");
                int size2 = parameters.size();
                if (size2 == size) {
                    List<g0> list = parameters;
                    arrayList = new ArrayList(p042bi.p.A(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new f0(((g0) it.next()).m(), p0.INVARIANT));
                    }
                } else if (size2 == 1 && size > 1 && cVar == null) {
                    f0 f0Var = new f0(((g0) p042bi.v.z0(parameters)).m(), p0.INVARIANT);
                    p425ui.f fVar = new p425ui.f(1, size, 1);
                    arrayList = new ArrayList(p042bi.p.A(fVar, 10));
                    Iterator<Integer> it2 = fVar.iterator();
                    while (((p425ui.e) it2).f76981c) {
                        ((p042bi.D) it2).a();
                        arrayList.add(f0Var);
                    }
                } else {
                    hB = null;
                }
                W.f77019b.getClass();
                hB = p426uj.C.b(W.f77020c, interfaceC1072e2, arrayList);
            }
            while (r2.hasNext()) {
                abstractC6333zD = iVar.f15910d.d(jVar, X0.h(l0.SUPERTYPE, false, null, 7));
                Vi.Y y11 = iVar.f15907a.f15890r;
                y11.getClass();
                abstractC6333zB = y11.b(new a0(null, false, iVar, EnumC1676b.TYPE_USE, true), abstractC6333zD, p042bi.x.f36258a, null, false);
                if (abstractC6333zB != null) {
                    abstractC6333zD = abstractC6333zB;
                }
                if (abstractC6333zD.n0().d() instanceof Ei.H.b) {
                    arrayList4.add(jVar);
                }
                yN0 = abstractC6333zD.n0();
                if (hB != null) {
                    yN1 = hB.n0();
                } else {
                    yN1 = null;
                }
                if (!kotlin.jvm.internal.l.c(yN0, yN1)) {
                    arrayList3.add(abstractC6333zD);
                }
            }
            interfaceC1072e = c2035n.f18416j;
            if (interfaceC1072e != null) {
                abstractC6333zJ = k0.e(Di.z.a(interfaceC1072e, c2035n)).j(interfaceC1072e.m(), p0.INVARIANT);
            } else {
                abstractC6333zJ = null;
            }
            B3.h.e(arrayList3, abstractC6333zJ);
            B3.h.e(arrayList3, hB);
            if (!arrayList4.isEmpty()) {
                if (arrayList3.isEmpty()) {
                    listL = p042bi.v.M0(arrayList3);
                } else {
                    listL = Bd.c.l(iVar.f15907a.f15887o.f6405d.e());
                }
                return listL;
            }
            Qi.c cVar5 = iVar.f15907a;
            arrayList2 = new ArrayList(p042bi.p.A(arrayList4, 10));
            while (r3.hasNext()) {
                kotlin.jvm.internal.l.e(wVar, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.structure.JavaClassifierType");
                arrayList2.add(((Ui.j) wVar).z());
            }
            cVar5.f15879f.b(c2035n, arrayList2);
            throw null;
        }

        @Override // p426uj.Y
        public final List<g0> getParameters() {
            return this.f18420c.invoke();
        }

        @Override // p426uj.AbstractC6314f
        public final e0 k() {
            return C2035n.this.f18417k.f15907a.f15885m;
        }

        @Override // p426uj.AbstractC6310b
        /* JADX INFO: renamed from: p */
        public final InterfaceC1072e d() {
            return C2035n.this;
        }

        public final String toString() {
            String strE = C2035n.this.getName().e();
            kotlin.jvm.internal.l.f(strE, "asString(...)");
            return strE;
        }
    }

    /* JADX INFO: renamed from: Ri.n$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t9, T t10) {
            return com.apple.android.music.library3.librarypin.o.g(p232kj.d.g((InterfaceC1072e) t9).f56897a.f56900a, p232kj.d.g((InterfaceC1072e) t10).f56897a.f56900a);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2035n(Qi.i outerContext, InterfaceC1078k containingDeclaration, Ui.g jClass, InterfaceC1072e interfaceC1072e) {
        Ei.B b10;
        kotlin.jvm.internal.l.g(outerContext, "outerContext");
        kotlin.jvm.internal.l.g(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.l.g(jClass, "jClass");
        Qi.c cVar = outerContext.f15907a;
        super(cVar.f15874a, containingDeclaration, jClass.getName(), cVar.f15883j.a(jClass));
        this.f18414g = outerContext;
        this.f18415h = jClass;
        this.f18416j = interfaceC1072e;
        Qi.i iVarE = D1.c.e(outerContext, this, jClass, 4);
        this.f18417k = iVarE;
        Qi.c cVar2 = iVarE.f15907a;
        cVar2.f15880g.getClass();
        this.l = p020ai.l.b(new C2031j(this, 0));
        this.f18418x = jClass.j() ? EnumC1073f.ANNOTATION_CLASS : jClass.D() ? EnumC1073f.INTERFACE : jClass.o() ? EnumC1073f.ENUM_CLASS : EnumC1073f.CLASS;
        if (jClass.j() || jClass.o()) {
            b10 = Ei.B.FINAL;
        } else {
            Ei.B.a aVar = Ei.B.Companion;
            boolean zR = jClass.r();
            boolean z10 = jClass.r() || jClass.isAbstract() || jClass.D();
            boolean zIsFinal = jClass.isFinal();
            aVar.getClass();
            b10 = zR ? Ei.B.SEALED : z10 ? Ei.B.ABSTRACT : !zIsFinal ? Ei.B.OPEN : Ei.B.FINAL;
        }
        this.f18419y = b10;
        this.f18405H = jClass.getVisibility();
        this.f18406L = (jClass.k() == null || jClass.G()) ? false : true;
        this.f18407M = new a();
        C2042v c2042v = new C2042v(iVarE, this, jClass, interfaceC1072e != null, null);
        this.f18408Q = c2042v;
        Z.a aVar2 = Z.f3425e;
        p408tj.c storageManager = cVar2.f15874a;
        vj.g.a kotlinTypeRefinerForOwnerModule = cVar2.f15893u.f77925c;
        C2032k c2032k = new C2032k(this, 0);
        aVar2.getClass();
        kotlin.jvm.internal.l.g(storageManager, "storageManager");
        kotlin.jvm.internal.l.g(kotlinTypeRefinerForOwnerModule, "kotlinTypeRefinerForOwnerModule");
        this.f18409T = new Z<>(this, storageManager, c2032k, kotlinTypeRefinerForOwnerModule);
        this.f18410U = new p288nj.h(c2042v);
        this.f18411V = new T(iVarE, jClass, this);
        this.f18412W = D1.v.i(iVarE, jClass);
        C2033l c2033l = new C2033l(this, 0);
        storageManager.getClass();
        this.f18413X = new tj.c.h(storageManager, c2033l);
    }

    @Override // Ei.InterfaceC1076i
    public final boolean A() {
        return this.f18406L;
    }

    @Override // Ei.InterfaceC1072e
    public final InterfaceC1071d F() {
        return null;
    }

    @Override // Ei.InterfaceC1072e
    public final boolean G0() {
        return false;
    }

    @Override // Hi.AbstractC1205d, Ei.InterfaceC1072e
    public final p288nj.l S() {
        return this.f18410U;
    }

    @Override // Ei.InterfaceC1072e
    public final Ei.l0<p426uj.H> T() {
        return null;
    }

    public final C2042v U() {
        return (C2042v) super.W();
    }

    @Override // Hi.AbstractC1205d, Ei.InterfaceC1072e
    public final p288nj.l W() {
        return (C2042v) super.W();
    }

    @Override // Ei.A
    public final boolean X() {
        return false;
    }

    @Override // Ei.InterfaceC1072e
    public final boolean Z() {
        return false;
    }

    @Override // Ei.InterfaceC1072e
    public final boolean c0() {
        return false;
    }

    @Override // Ei.InterfaceC1072e
    public final Collection f() {
        return this.f18408Q.f18436q.invoke();
    }

    @Override // Fi.a
    public final Fi.g getAnnotations() {
        return this.f18412W;
    }

    @Override // Ei.InterfaceC1072e
    public final EnumC1073f getKind() {
        return this.f18418x;
    }

    @Override // Ei.InterfaceC1072e, Ei.A, Ei.InterfaceC1082o
    public final Ei.r getVisibility() {
        C1084q.d dVar = C1084q.f3452a;
        q0 q0Var = this.f18405H;
        if (!kotlin.jvm.internal.l.c(q0Var, dVar) || this.f18415h.k() != null) {
            return Ni.L.a(q0Var);
        }
        Ni.s.a aVar = Ni.s.f13533a;
        kotlin.jvm.internal.l.d(aVar);
        return aVar;
    }

    @Override // Ei.A
    public final boolean h0() {
        return false;
    }

    @Override // Ei.InterfaceC1075h
    public final Y i() {
        return this.f18407M;
    }

    @Override // Ei.InterfaceC1072e
    public final boolean isInline() {
        return false;
    }

    @Override // Ei.InterfaceC1072e
    public final p288nj.l j0() {
        return this.f18411V;
    }

    @Override // Ei.InterfaceC1072e
    public final InterfaceC1072e k0() {
        return null;
    }

    @Override // Ei.InterfaceC1072e, Ei.InterfaceC1076i
    public final List<g0> n() {
        return this.f18413X.invoke();
    }

    @Override // Ei.InterfaceC1072e, Ei.A
    public final Ei.B p() {
        return this.f18419y;
    }

    @Override // Ei.InterfaceC1072e
    public final boolean q() {
        return false;
    }

    @Override // Hi.J
    public final p288nj.l t(vj.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return (C2042v) this.f18409T.a(kotlinTypeRefiner);
    }

    public final String toString() {
        return "Lazy Java class " + p232kj.d.h(this);
    }

    @Override // Ei.InterfaceC1072e
    public final Collection<InterfaceC1072e> z() {
        if (this.f18419y != Ei.B.SEALED) {
            return p042bi.x.f36258a;
        }
        Si.a aVarH = X0.h(l0.COMMON, false, null, 7);
        Fj.i<Ui.j> iVarW = this.f18415h.w();
        ArrayList arrayList = new ArrayList();
        Iterator<Ui.j> it = iVarW.iterator();
        while (it.hasNext()) {
            InterfaceC1075h interfaceC1075hD = this.f18417k.f15910d.d(it.next(), aVarH).n0().d();
            InterfaceC1072e interfaceC1072e = interfaceC1075hD instanceof InterfaceC1072e ? (InterfaceC1072e) interfaceC1075hD : null;
            if (interfaceC1072e != null) {
                arrayList.add(interfaceC1072e);
            }
        }
        return p042bi.v.E0(arrayList, new b());
    }
}
