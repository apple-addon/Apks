package Hi;

import Ei.C1089w;
import Ei.EnumC1073f;
import Ei.InterfaceC1071d;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1079l;
import Ei.InterfaceC1080m;
import Ei.l0;
import com.apple.android.music.library3.N0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import p426uj.AbstractC6333z;
import p426uj.C6316h;
import p426uj.C6318j;
import p426uj.k0;
import p426uj.m0;
import p426uj.p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I extends J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J f6393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k0 f6394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k0 f6395c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f6396d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f6397e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C6318j f6398f;

    public I(J j10, k0 k0Var) {
        this.f6393a = j10;
        this.f6394b = k0Var;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0051  */
    /* JADX WARN: Code duplicated, block: B:35:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005b  */
    public static /* synthetic */ void u(int i10) {
        String str = (i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 8 || i10 == 10 || i10 == 13 || i10 == 23) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[(i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 8 || i10 == 10 || i10 == 13 || i10 == 23) ? 3 : 2];
        if (i10 == 2) {
            objArr[0] = "typeArguments";
        } else if (i10 == 3) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i10 == 5) {
            objArr[0] = "typeSubstitution";
        } else if (i10 == 6) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i10 == 8) {
            objArr[0] = "typeArguments";
        } else if (i10 == 10) {
            objArr[0] = "typeSubstitution";
        } else if (i10 == 13) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i10 != 23) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
        } else {
            objArr[0] = "substitutor";
        }
        switch (i10) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 10:
            case 13:
            case 23:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
                break;
            case 4:
            case 7:
            case 9:
            case 11:
                objArr[1] = "getMemberScope";
                break;
            case 12:
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getDefaultType";
                break;
            case 17:
                objArr[1] = "getContextReceivers";
                break;
            case 18:
                objArr[1] = "getConstructors";
                break;
            case 19:
                objArr[1] = "getAnnotations";
                break;
            case 20:
                objArr[1] = "getName";
                break;
            case 21:
                objArr[1] = "getOriginal";
                break;
            case 22:
                objArr[1] = "getContainingDeclaration";
                break;
            case 24:
                objArr[1] = "substitute";
                break;
            case 25:
                objArr[1] = "getKind";
                break;
            case 26:
                objArr[1] = "getModality";
                break;
            case 27:
                objArr[1] = "getVisibility";
                break;
            case 28:
                objArr[1] = "getUnsubstitutedInnerClassesScope";
                break;
            case 29:
                objArr[1] = "getSource";
                break;
            case 30:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 31:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "getTypeConstructor";
                break;
        }
        if (i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 8 || i10 == 10) {
            objArr[2] = "getMemberScope";
        } else if (i10 == 13) {
            objArr[2] = "getUnsubstitutedMemberScope";
        } else if (i10 == 23) {
            objArr[2] = "substitute";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 2 && i10 != 3 && i10 != 5 && i10 != 6 && i10 != 8 && i10 != 10 && i10 != 13 && i10 != 23) {
            throw new IllegalStateException(str2);
        }
        throw new IllegalArgumentException(str2);
    }

    @Override // Ei.InterfaceC1076i
    public final boolean A() {
        return this.f6393a.A();
    }

    @Override // Ei.InterfaceC1078k
    public final <R, D> R D0(InterfaceC1080m<R, D> interfaceC1080m, D d10) {
        return (R) interfaceC1080m.b(this, d10);
    }

    @Override // Ei.InterfaceC1072e
    public final InterfaceC1071d F() {
        return this.f6393a.F();
    }

    @Override // Ei.InterfaceC1072e
    public final boolean G0() {
        return this.f6393a.G0();
    }

    @Override // Ei.InterfaceC1072e
    public final Ei.X H0() {
        throw new UnsupportedOperationException();
    }

    @Override // Ei.InterfaceC1072e
    public final p288nj.l K(p426uj.g0 g0Var) {
        return o(g0Var, p232kj.d.i(p151gj.h.d(this)));
    }

    @Override // Ei.InterfaceC1072e
    public final p288nj.l S() {
        p288nj.l lVarS = this.f6393a.S();
        if (lVarS != null) {
            return lVarS;
        }
        u(28);
        throw null;
    }

    @Override // Ei.InterfaceC1072e
    public final l0<p426uj.H> T() {
        l0<p426uj.H> l0VarT = this.f6393a.T();
        if (l0VarT == null) {
            return null;
        }
        boolean z10 = l0VarT instanceof C1089w;
        k0 k0Var = this.f6394b;
        if (z10) {
            C1089w c1089w = (C1089w) l0VarT;
            p426uj.H h3 = (p426uj.H) c1089w.f3475b;
            if (h3 != null && !k0Var.f77062a.e()) {
                h3 = (p426uj.H) y().j(h3, p0.INVARIANT);
            }
            return new C1089w(c1089w.f3474a, h3);
        }
        if (!(l0VarT instanceof Ei.E)) {
            throw new p020ai.n();
        }
        ArrayList<Pair> arrayList = ((Ei.E) l0VarT).f3399a;
        ArrayList arrayList2 = new ArrayList(p042bi.p.A(arrayList, 10));
        for (Pair pair : arrayList) {
            p087dj.f fVar = (p087dj.f) pair.component1();
            p426uj.H h10 = (p426uj.H) ((p484xj.g) pair.component2());
            if (h10 != null && !k0Var.f77062a.e()) {
                h10 = (p426uj.H) y().j(h10, p0.INVARIANT);
            }
            arrayList2.add(new Pair(fVar, h10));
        }
        return new Ei.E(arrayList2);
    }

    @Override // Ei.InterfaceC1072e
    public final p288nj.l W() {
        p288nj.l lVarT = t(p232kj.d.i(p151gj.h.d(this.f6393a)));
        if (lVarT != null) {
            return lVarT;
        }
        u(12);
        throw null;
    }

    @Override // Ei.A
    public final boolean X() {
        return this.f6393a.X();
    }

    @Override // Ei.InterfaceC1072e
    public final List<Ei.X> Y() {
        List<Ei.X> list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        u(17);
        throw null;
    }

    @Override // Ei.InterfaceC1072e
    public final boolean Z() {
        return this.f6393a.Z();
    }

    @Override // Ei.d0
    public final InterfaceC1079l b(k0 k0Var) {
        if (k0Var != null) {
            return k0Var.f77062a.e() ? this : new I(this, k0.f(k0Var.g(), y().g()));
        }
        u(23);
        throw null;
    }

    @Override // Ei.InterfaceC1072e
    public final boolean c0() {
        return this.f6393a.c0();
    }

    @Override // Ei.InterfaceC1078k
    public final InterfaceC1078k d() {
        InterfaceC1078k interfaceC1078kD = this.f6393a.d();
        if (interfaceC1078kD != null) {
            return interfaceC1078kD;
        }
        u(22);
        throw null;
    }

    @Override // Ei.InterfaceC1072e
    public final Collection<InterfaceC1071d> f() {
        Collection<InterfaceC1071d> collectionF = this.f6393a.f();
        ArrayList arrayList = new ArrayList(collectionF.size());
        for (InterfaceC1071d interfaceC1071d : collectionF) {
            arrayList.add(((InterfaceC1071d) interfaceC1071d.F0().i(interfaceC1071d.a()).q(interfaceC1071d.p()).p(interfaceC1071d.getVisibility()).h(interfaceC1071d.getKind()).c().build()).b(y()));
        }
        return arrayList;
    }

    @Override // Fi.a
    public final Fi.g getAnnotations() {
        Fi.g annotations = this.f6393a.getAnnotations();
        if (annotations != null) {
            return annotations;
        }
        u(19);
        throw null;
    }

    @Override // Ei.InterfaceC1072e
    public final EnumC1073f getKind() {
        EnumC1073f kind = this.f6393a.getKind();
        if (kind != null) {
            return kind;
        }
        u(25);
        throw null;
    }

    @Override // Ei.InterfaceC1078k
    public final p087dj.f getName() {
        p087dj.f name = this.f6393a.getName();
        if (name != null) {
            return name;
        }
        u(20);
        throw null;
    }

    @Override // Ei.InterfaceC1072e, Ei.A, Ei.InterfaceC1082o
    public final Ei.r getVisibility() {
        Ei.r visibility = this.f6393a.getVisibility();
        if (visibility != null) {
            return visibility;
        }
        u(27);
        throw null;
    }

    @Override // Ei.InterfaceC1081n
    public final Ei.b0 h() {
        return Ei.b0.f3431a;
    }

    @Override // Ei.A
    public final boolean h0() {
        return this.f6393a.h0();
    }

    @Override // Ei.InterfaceC1075h
    public final p426uj.Y i() {
        p426uj.Y yI = this.f6393a.i();
        if (this.f6394b.f77062a.e()) {
            if (yI != null) {
                return yI;
            }
            u(0);
            throw null;
        }
        if (this.f6398f == null) {
            k0 k0VarY = y();
            Collection<AbstractC6333z> collectionB = yI.b();
            ArrayList arrayList = new ArrayList(collectionB.size());
            Iterator<AbstractC6333z> it = collectionB.iterator();
            while (it.hasNext()) {
                arrayList.add(k0VarY.j(it.next(), p0.INVARIANT));
            }
            this.f6398f = new C6318j(this, this.f6396d, arrayList, p408tj.c.f76299e);
        }
        C6318j c6318j = this.f6398f;
        if (c6318j != null) {
            return c6318j;
        }
        u(1);
        throw null;
    }

    @Override // Ei.A
    public final boolean isExternal() {
        return this.f6393a.isExternal();
    }

    @Override // Ei.InterfaceC1072e
    public final boolean isInline() {
        return this.f6393a.isInline();
    }

    @Override // Ei.InterfaceC1072e
    public final p288nj.l j0() {
        p288nj.l lVarJ0 = this.f6393a.j0();
        if (lVarJ0 != null) {
            return lVarJ0;
        }
        u(15);
        throw null;
    }

    @Override // Ei.InterfaceC1072e
    public final InterfaceC1072e k0() {
        return this.f6393a.k0();
    }

    @Override // Ei.InterfaceC1072e, Ei.InterfaceC1075h
    public final p426uj.H m() {
        p426uj.W wJ;
        List<p426uj.d0> listD = m0.d(i().getParameters());
        Fi.g annotations = getAnnotations();
        if (annotations.isEmpty()) {
            p426uj.W.f77019b.getClass();
            wJ = p426uj.W.f77020c;
        } else {
            uj.W.a aVar = p426uj.W.f77019b;
            List listL = Bd.c.l(new C6316h(annotations));
            aVar.getClass();
            wJ = uj.W.a.j(listL);
        }
        return p426uj.C.d(listD, W(), wJ, i(), false);
    }

    @Override // Ei.InterfaceC1072e, Ei.InterfaceC1076i
    public final List<Ei.g0> n() {
        y();
        ArrayList arrayList = this.f6397e;
        if (arrayList != null) {
            return arrayList;
        }
        u(30);
        throw null;
    }

    @Override // Hi.J
    public final p288nj.l o(p426uj.g0 g0Var, vj.g gVar) {
        if (gVar == null) {
            u(6);
            throw null;
        }
        p288nj.l lVarO = this.f6393a.o(g0Var, gVar);
        if (!this.f6394b.f77062a.e()) {
            return new p288nj.s(lVarO, y());
        }
        if (lVarO != null) {
            return lVarO;
        }
        u(7);
        throw null;
    }

    @Override // Ei.InterfaceC1072e, Ei.A
    public final Ei.B p() {
        Ei.B bP = this.f6393a.p();
        if (bP != null) {
            return bP;
        }
        u(26);
        throw null;
    }

    @Override // Ei.InterfaceC1072e
    public final boolean q() {
        return this.f6393a.q();
    }

    @Override // Hi.J
    public final p288nj.l t(vj.g gVar) {
        if (gVar == null) {
            u(13);
            throw null;
        }
        p288nj.l lVarT = this.f6393a.t(gVar);
        if (!this.f6394b.f77062a.e()) {
            return new p288nj.s(lVarT, y());
        }
        if (lVarT != null) {
            return lVarT;
        }
        u(14);
        throw null;
    }

    public final k0 y() {
        if (this.f6395c == null) {
            k0 k0Var = this.f6394b;
            if (k0Var.f77062a.e()) {
                this.f6395c = k0Var;
            } else {
                List<Ei.g0> parameters = this.f6393a.i().getParameters();
                this.f6396d = new ArrayList(parameters.size());
                this.f6395c = N0.i(parameters, k0Var.g(), this, this.f6396d);
                ArrayList arrayList = this.f6396d;
                kotlin.jvm.internal.l.g(arrayList, "<this>");
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (!((Ei.g0) obj).Q()) {
                        arrayList2.add(obj);
                    }
                }
                this.f6397e = arrayList2;
            }
        }
        return this.f6395c;
    }

    @Override // Ei.InterfaceC1072e
    public final Collection<InterfaceC1072e> z() {
        Collection<InterfaceC1072e> collectionZ = this.f6393a.z();
        if (collectionZ != null) {
            return collectionZ;
        }
        u(31);
        throw null;
    }

    @Override // Hi.J, Ei.InterfaceC1078k
    public final InterfaceC1072e a() {
        InterfaceC1072e interfaceC1072eA = this.f6393a.a();
        if (interfaceC1072eA != null) {
            return interfaceC1072eA;
        }
        u(21);
        throw null;
    }
}
