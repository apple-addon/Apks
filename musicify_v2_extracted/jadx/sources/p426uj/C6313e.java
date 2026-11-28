package p426uj;

import D1.v;
import Dj.d;
import Dj.e;
import Ei.g0;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.n;
import p042bi.p;
import p042bi.s;
import p042bi.x;
import p484xj.c;
import p484xj.f;
import p484xj.g;
import p484xj.i;
import p484xj.j;
import p484xj.k;
import p484xj.q;
import vj.b;

/* JADX INFO: renamed from: uj.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6313e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C6313e f77044a = new C6313e();

    /* JADX INFO: renamed from: uj.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f77045a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f77046b;

        static {
            int[] iArr = new int[q.values().length];
            try {
                iArr[q.INV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[q.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[q.IN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f77045a = iArr;
            int[] iArr2 = new int[X.a.values().length];
            try {
                iArr2[X.a.CHECK_ONLY_LOWER.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[X.a.CHECK_SUBTYPE_AND_LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[X.a.SKIP_LOWER.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            f77046b = iArr2;
        }
    }

    public static final boolean a(b bVar, g gVar) {
        o0 o0VarG;
        return bVar.k(gVar) || ((gVar instanceof c) && (o0VarG = bVar.G(bVar.t(bVar.i0((c) gVar)))) != null && bVar.k(bVar.U(o0VarG)));
    }

    public static final boolean b(b bVar, X x10, g gVar, g gVar2, boolean z10) {
        Collection<f> collectionI = bVar.i(gVar);
        if ((collectionI instanceof Collection) && collectionI.isEmpty()) {
            return false;
        }
        for (f fVar : collectionI) {
            if (l.c(bVar.p0(fVar), bVar.z(gVar2))) {
                return true;
            }
            if (z10 && i(f77044a, x10, gVar2, fVar)) {
                return true;
            }
        }
        return false;
    }

    public static List c(X x10, g gVar, k kVar) {
        X.b bVarG;
        b bVar = x10.f77023c;
        bVar.C(gVar, kVar);
        boolean zI = bVar.I(kVar);
        x xVar = x.f36258a;
        if (zI || !bVar.M(gVar)) {
            if (!bVar.e(kVar)) {
                d dVar = new d();
                x10.b();
                ArrayDeque<g> arrayDeque = x10.f77027g;
                l.d(arrayDeque);
                e eVar = x10.f77028h;
                l.d(eVar);
                arrayDeque.push(gVar);
                while (!arrayDeque.isEmpty()) {
                    g gVarPop = arrayDeque.pop();
                    l.d(gVarPop);
                    if (eVar.add(gVarPop)) {
                        g gVarO = bVar.O(gVarPop, p484xj.b.FOR_SUBTYPING);
                        if (gVarO == null) {
                            gVarO = gVarPop;
                        }
                        if (bVar.Z(bVar.z(gVarO), kVar)) {
                            dVar.add(gVarO);
                            bVarG = X.b.c.f77030a;
                        } else {
                            bVarG = bVar.B(gVarO) == 0 ? X.b.C0841b.f77029a : bVar.g(gVarO);
                        }
                        if (l.c(bVarG, X.b.c.f77030a)) {
                            bVarG = null;
                        }
                        if (bVarG != null) {
                            Iterator<f> it = bVar.n(bVar.z(gVarPop)).iterator();
                            while (it.hasNext()) {
                                arrayDeque.add(bVarG.a(x10, it.next()));
                            }
                        }
                    }
                }
                x10.a();
                return dVar;
            }
            if (bVar.Z(bVar.z(gVar), kVar)) {
                H hO = bVar.O(gVar, p484xj.b.FOR_SUBTYPING);
                if (hO != null) {
                    gVar = hO;
                }
                return Bd.c.l(gVar);
            }
        }
        return xVar;
    }

    public static List d(X x10, g gVar, k kVar) {
        List listC = c(x10, gVar, kVar);
        if (listC.size() >= 2) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listC) {
                b bVar = x10.f77023c;
                i iVarJ = bVar.J((g) obj);
                int iD = bVar.d(iVarJ);
                int i10 = 0;
                while (true) {
                    if (i10 >= iD) {
                        arrayList.add(obj);
                        break;
                    }
                    o0 o0VarG = bVar.G(bVar.q(iVarJ, i10));
                    if ((o0VarG != null ? bVar.n0(o0VarG) : null) != null) {
                        break;
                    }
                    i10++;
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return listC;
    }

    public static boolean e(X x10, f a10, f b10) {
        l.g(a10, "a");
        l.g(b10, "b");
        if (a10 == b10) {
            return true;
        }
        C6313e c6313e = f77044a;
        b bVar = x10.f77023c;
        if (g(bVar, a10) && g(bVar, b10)) {
            vj.g gVar = x10.f77025e;
            f fVarC = x10.c(gVar.c(a10));
            f fVarC2 = x10.c(gVar.c(b10));
            H hS = bVar.s(fVarC);
            if (!bVar.Z(bVar.p0(fVarC), bVar.p0(fVarC2))) {
                return false;
            }
            if (bVar.B(hS) == 0) {
                return bVar.H(fVarC) || bVar.H(fVarC2) || bVar.g0(hS) == bVar.g0(bVar.s(fVarC2));
            }
        }
        return i(c6313e, x10, a10, b10) && i(c6313e, x10, b10, a10);
    }

    public static p484xj.l f(b bVar, f fVar, g gVar) {
        o0 o0VarG;
        int iB = bVar.B(fVar);
        int i10 = 0;
        while (true) {
            if (i10 >= iB) {
                return null;
            }
            j jVarR = bVar.R(fVar, i10);
            j jVar = bVar.p(jVarR) ? null : jVarR;
            if (jVar != null && (o0VarG = bVar.G(jVar)) != null) {
                boolean z10 = bVar.e0(bVar.s(o0VarG)) && bVar.e0(bVar.s(gVar));
                if (o0VarG.equals(gVar) || (z10 && l.c(bVar.p0(o0VarG), bVar.p0(gVar)))) {
                    return bVar.d0(bVar.p0(fVar), i10);
                }
                p484xj.l lVarF = f(bVar, o0VarG, gVar);
                if (lVarF != null) {
                    return lVarF;
                }
            }
            i10++;
        }
    }

    public static boolean g(b bVar, f fVar) {
        return (!bVar.h(bVar.p0(fVar)) || bVar.S(fVar) || bVar.Q(fVar) || bVar.r(fVar) || bVar.a(fVar)) ? false : true;
    }

    public static boolean h(X x10, i capturedSubArguments, g gVar) {
        boolean zE;
        l.g(capturedSubArguments, "capturedSubArguments");
        b bVar = x10.f77023c;
        Y yZ = bVar.z(gVar);
        int iD = bVar.d(capturedSubArguments);
        int iH0 = bVar.h0(yZ);
        if (iD == iH0 && iD == bVar.B(gVar)) {
            for (int i10 = 0; i10 < iH0; i10++) {
                j jVarR = bVar.R(gVar, i10);
                o0 o0VarG = bVar.G(jVarR);
                if (o0VarG != null) {
                    j jVarQ = bVar.q(capturedSubArguments, i10);
                    bVar.D(jVarQ);
                    q qVar = q.INV;
                    o0 o0VarG2 = bVar.G(jVarQ);
                    l.d(o0VarG2);
                    q declared = bVar.l0(bVar.d0(yZ, i10));
                    q useSite = bVar.D(jVarR);
                    l.g(declared, "declared");
                    l.g(useSite, "useSite");
                    if (declared == qVar) {
                        declared = useSite;
                    } else if (useSite != qVar && declared != useSite) {
                        declared = null;
                    }
                    if (declared == null) {
                        return x10.f77021a;
                    }
                    C6313e c6313e = f77044a;
                    if (declared != qVar || (!j(bVar, o0VarG2, o0VarG, yZ) && !j(bVar, o0VarG, o0VarG2, yZ))) {
                        int i11 = x10.f77026f;
                        if (i11 > 100) {
                            throw new IllegalStateException(("Arguments depth is too high. Some related argument: " + o0VarG2).toString());
                        }
                        x10.f77026f = i11 + 1;
                        int i12 = a.f77045a[declared.ordinal()];
                        if (i12 == 1) {
                            zE = e(x10, o0VarG2, o0VarG);
                        } else if (i12 == 2) {
                            zE = i(c6313e, x10, o0VarG2, o0VarG);
                        } else {
                            if (i12 != 3) {
                                throw new n();
                            }
                            zE = i(c6313e, x10, o0VarG, o0VarG2);
                        }
                        x10.f77026f--;
                        if (!zE) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:165:0x0284  */
    /* JADX WARN: Code duplicated, block: B:193:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:370:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:371:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:372:? A[LOOP:12: B:69:0x010e->B:372:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:373:0x015e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:374:0x0171 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:375:? A[LOOP:13: B:85:0x014d->B:375:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:68:0x010a  */
    /* JADX WARN: Code duplicated, block: B:71:0x0114  */
    /* JADX WARN: Code duplicated, block: B:75:0x0127  */
    /* JADX WARN: Code duplicated, block: B:77:0x012f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0135  */
    /* JADX WARN: Code duplicated, block: B:84:0x0149  */
    /* JADX WARN: Code duplicated, block: B:87:0x0153  */
    /* JADX WARN: Code duplicated, block: B:90:0x015e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0164  */
    /* JADX WARN: Code duplicated, block: B:95:0x0171  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static boolean i(C6313e c6313e, X x10, f subType, f superType) {
        Boolean boolValueOf;
        Boolean bool;
        List listC;
        X.b bVar;
        boolean z10;
        boolean z11;
        o0 o0VarG;
        Y yZ;
        Y yZ2;
        p484xj.l lVarF;
        Collection<f> collectionN;
        Iterator<T> it;
        Collection<f> collectionN2;
        Iterator<T> it2;
        boolean z12;
        boolean z13 = true;
        c6313e.getClass();
        l.g(subType, "subType");
        l.g(superType, "superType");
        if (subType != superType) {
            x10.getClass();
            boolean z14 = false;
            vj.g gVar = x10.f77025e;
            f fVarC = x10.c(gVar.c(subType));
            f fVarC2 = x10.c(gVar.c(superType));
            b bVar2 = x10.f77023c;
            H hS = bVar2.s(fVarC);
            H hU = bVar2.U(fVarC2);
            boolean zJ0 = bVar2.j0(hS);
            C6313e c6313e2 = f77044a;
            if (!zJ0 && !bVar2.j0(hU)) {
                boolean zP = bVar2.P(hS);
                boolean z15 = x10.f77022b;
                if (zP && bVar2.P(hU)) {
                    boolValueOf = Boolean.valueOf((bVar2.z(hS) == bVar2.z(hU) && ((bVar2.a0(hS) || !bVar2.a0(hU)) && (!bVar2.g0(hS) || bVar2.g0(hU)))) || z15);
                } else if (bVar2.c0(hS) || bVar2.c0(hU)) {
                    boolValueOf = Boolean.valueOf(z15);
                } else {
                    c cVarF = bVar2.f(hU);
                    f fVarY = cVarF != null ? bVar2.Y(cVarF) : null;
                    if (cVarF == null || fVarY == null) {
                        yZ = bVar2.z(hU);
                        if (bVar2.N(yZ)) {
                            bVar2.g0(hU);
                            collectionN2 = bVar2.n(yZ);
                            if (!(collectionN2 instanceof Collection) && collectionN2.isEmpty()) {
                                z12 = true;
                                break;
                            }
                            it2 = collectionN2.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    z12 = true;
                                    break;
                                }
                                if (!i(c6313e2, x10, hS, (f) it2.next())) {
                                    z12 = false;
                                    break;
                                }
                            }
                            boolValueOf = Boolean.valueOf(z12);
                        } else {
                            yZ2 = bVar2.z(hS);
                            if (hS instanceof c) {
                                lVarF = f(bVar2, hU, hS);
                                if (lVarF == null && bVar2.m0(lVarF, bVar2.z(hU))) {
                                    boolValueOf = Boolean.TRUE;
                                } else {
                                    boolValueOf = null;
                                }
                            } else {
                                if (bVar2.N(yZ2)) {
                                    collectionN = bVar2.n(yZ2);
                                    if ((collectionN instanceof Collection) || !collectionN.isEmpty()) {
                                        it = collectionN.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                lVarF = f(bVar2, hU, hS);
                                                if (lVarF == null) {
                                                }
                                            } else if (!(((f) it.next()) instanceof c)) {
                                            }
                                        }
                                    } else {
                                        lVarF = f(bVar2, hU, hS);
                                        if (lVarF == null) {
                                        }
                                    }
                                }
                                boolValueOf = null;
                            }
                        }
                    } else {
                        if (bVar2.g0(hU)) {
                            fVarY = bVar2.y(fVarY);
                        } else if (bVar2.a0(hU)) {
                            fVarY = bVar2.k0(fVarY);
                        }
                        int i10 = a.f77046b[X.a.CHECK_SUBTYPE_AND_LOWER.ordinal()];
                        if (i10 != 1) {
                            if (i10 != 2) {
                                if (i10 != 3) {
                                    throw new n();
                                }
                            } else if (i(c6313e2, x10, hS, fVarY)) {
                                boolValueOf = Boolean.TRUE;
                            }
                            yZ = bVar2.z(hU);
                            if (bVar2.N(yZ)) {
                                bVar2.g0(hU);
                                collectionN2 = bVar2.n(yZ);
                                if (!(collectionN2 instanceof Collection)) {
                                    it2 = collectionN2.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            z12 = true;
                                            break;
                                        }
                                        if (!i(c6313e2, x10, hS, (f) it2.next())) {
                                            z12 = false;
                                            break;
                                        }
                                    }
                                } else {
                                    it2 = collectionN2.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            z12 = true;
                                            break;
                                        }
                                        if (!i(c6313e2, x10, hS, (f) it2.next())) {
                                            z12 = false;
                                            break;
                                        }
                                    }
                                }
                                boolValueOf = Boolean.valueOf(z12);
                            } else {
                                yZ2 = bVar2.z(hS);
                                if (hS instanceof c) {
                                    lVarF = f(bVar2, hU, hS);
                                    if (lVarF == null) {
                                        boolValueOf = null;
                                    } else {
                                        boolValueOf = null;
                                    }
                                } else {
                                    if (bVar2.N(yZ2)) {
                                        collectionN = bVar2.n(yZ2);
                                        if (collectionN instanceof Collection) {
                                            it = collectionN.iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    lVarF = f(bVar2, hU, hS);
                                                    if (lVarF == null) {
                                                    }
                                                } else if (!(((f) it.next()) instanceof c)) {
                                                }
                                            }
                                        } else {
                                            it = collectionN.iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    lVarF = f(bVar2, hU, hS);
                                                    if (lVarF == null) {
                                                    }
                                                } else if (!(((f) it.next()) instanceof c)) {
                                                }
                                            }
                                        }
                                    }
                                    boolValueOf = null;
                                }
                            }
                        } else {
                            boolValueOf = Boolean.valueOf(i(c6313e2, x10, hS, fVarY));
                        }
                    }
                }
            } else if (x10.f77021a) {
                boolValueOf = Boolean.TRUE;
            } else if (!bVar2.g0(hS) || bVar2.g0(hU)) {
                H a10 = bVar2.m(hS);
                H b10 = bVar2.m(hU);
                l.g(a10, "a");
                l.g(b10, "b");
                boolValueOf = Boolean.valueOf(v.m(bVar2, a10, b10));
            } else {
                boolValueOf = Boolean.FALSE;
            }
            if (boolValueOf != null) {
                return boolValueOf.booleanValue();
            }
            g gVarS = bVar2.s(fVarC);
            H hU2 = bVar2.U(fVarC2);
            if (!bVar2.g0(hU2) && !bVar2.a0(gVarS) && !bVar2.r(gVarS) && ((!(gVarS instanceof c) || !bVar2.w((c) gVarS)) && !C6311c.a(x10, gVarS, X.b.C0841b.f77029a))) {
                if (bVar2.a0(hU2) || C6311c.a(x10, hU2, X.b.d.f77031a) || bVar2.M(gVarS)) {
                    return false;
                }
                Y end = bVar2.z(hU2);
                l.g(end, "end");
                if (!C6311c.b(x10, gVarS, end)) {
                    x10.b();
                    ArrayDeque<g> arrayDeque = x10.f77027g;
                    l.d(arrayDeque);
                    e eVar = x10.f77028h;
                    l.d(eVar);
                    arrayDeque.push(gVarS);
                    loop0: while (true) {
                        if (arrayDeque.isEmpty()) {
                            x10.a();
                            return false;
                        }
                        g gVarPop = arrayDeque.pop();
                        l.d(gVarPop);
                        if (eVar.add(gVarPop)) {
                            X.b bVar3 = bVar2.g0(gVarPop) ? X.b.c.f77030a : X.b.C0841b.f77029a;
                            if (l.c(bVar3, X.b.c.f77030a)) {
                                bVar3 = null;
                            }
                            if (bVar3 == null) {
                                continue;
                            } else {
                                Iterator<f> it3 = bVar2.n(bVar2.z(gVarPop)).iterator();
                                while (it3.hasNext()) {
                                    g gVarA = bVar3.a(x10, it3.next());
                                    if (C6311c.b(x10, gVarA, end)) {
                                        x10.a();
                                        break loop0;
                                    }
                                    arrayDeque.add(gVarA);
                                }
                            }
                        }
                    }
                }
            }
            if (!bVar2.k(gVarS) && !bVar2.k(hU2)) {
                bool = null;
            } else if (a(bVar2, gVarS) && a(bVar2, hU2)) {
                bool = Boolean.TRUE;
            } else if (bVar2.k(gVarS)) {
                if (b(bVar2, x10, gVarS, hU2, false)) {
                    bool = Boolean.TRUE;
                } else {
                    bool = null;
                }
            } else if (bVar2.k(hU2)) {
                Y yZ3 = bVar2.z(gVarS);
                if (yZ3 instanceof p484xj.e) {
                    Collection<f> collectionN3 = bVar2.n(yZ3);
                    if (!(collectionN3 instanceof Collection) || !collectionN3.isEmpty()) {
                        Iterator<T> it4 = collectionN3.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                H hE = bVar2.E((f) it4.next());
                                if (hE == null || !bVar2.k(hE)) {
                                }
                            } else if (!b(bVar2, x10, hU2, gVarS, true)) {
                                bool = null;
                            }
                        }
                    } else if (!b(bVar2, x10, hU2, gVarS, true)) {
                        bool = null;
                    }
                } else if (!b(bVar2, x10, hU2, gVarS, true)) {
                    bool = null;
                }
                bool = Boolean.TRUE;
            } else {
                bool = null;
            }
            if (bool != null) {
                return bool.booleanValue();
            }
            Y superConstructor = bVar2.z(hU2);
            if ((!bVar2.Z(bVar2.z(gVarS), superConstructor) || bVar2.h0(superConstructor) != 0) && !bVar2.F(bVar2.z(hU2))) {
                l.g(superConstructor, "superConstructor");
                if (bVar2.M(gVarS)) {
                    listC = d(x10, gVarS, superConstructor);
                } else if (bVar2.I(superConstructor) || bVar2.A(superConstructor)) {
                    d<g> dVar = new d();
                    x10.b();
                    ArrayDeque<g> arrayDeque2 = x10.f77027g;
                    l.d(arrayDeque2);
                    e eVar2 = x10.f77028h;
                    l.d(eVar2);
                    arrayDeque2.push(gVarS);
                    while (!arrayDeque2.isEmpty()) {
                        g gVarPop2 = arrayDeque2.pop();
                        l.d(gVarPop2);
                        if (eVar2.add(gVarPop2)) {
                            if (bVar2.M(gVarPop2)) {
                                dVar.add(gVarPop2);
                                bVar = X.b.c.f77030a;
                            } else {
                                bVar = X.b.C0841b.f77029a;
                            }
                            if (l.c(bVar, X.b.c.f77030a)) {
                                bVar = null;
                            }
                            if (bVar != null) {
                                Iterator<f> it5 = bVar2.n(bVar2.z(gVarPop2)).iterator();
                                while (it5.hasNext()) {
                                    arrayDeque2.add(bVar.a(x10, it5.next()));
                                }
                            }
                        }
                    }
                    x10.a();
                    ArrayList arrayList = new ArrayList();
                    for (g gVar2 : dVar) {
                        l.d(gVar2);
                        s.D(d(x10, gVar2, superConstructor), arrayList);
                    }
                    listC = arrayList;
                } else {
                    listC = c(x10, gVarS, superConstructor);
                }
                listC.size();
                List<g> list = listC;
                int i11 = 10;
                ArrayList<g> arrayList2 = new ArrayList(p.A(list, 10));
                for (g gVar3 : list) {
                    H hE2 = bVar2.E(x10.c(gVar3));
                    if (hE2 != null) {
                        gVar3 = hE2;
                    }
                    arrayList2.add(gVar3);
                }
                int size = arrayList2.size();
                if (size == 0) {
                    Y yZ4 = bVar2.z(gVarS);
                    if (bVar2.I(yZ4)) {
                        return bVar2.j(yZ4);
                    }
                    if (bVar2.j(bVar2.z(gVarS))) {
                        return true;
                    }
                    x10.b();
                    ArrayDeque<g> arrayDeque3 = x10.f77027g;
                    l.d(arrayDeque3);
                    e eVar3 = x10.f77028h;
                    l.d(eVar3);
                    arrayDeque3.push(gVarS);
                    while (!arrayDeque3.isEmpty()) {
                        g gVarPop3 = arrayDeque3.pop();
                        l.d(gVarPop3);
                        if (eVar3.add(gVarPop3)) {
                            X.b bVar4 = bVar2.M(gVarPop3) ? X.b.c.f77030a : X.b.C0841b.f77029a;
                            if (l.c(bVar4, X.b.c.f77030a)) {
                                bVar4 = null;
                            }
                            if (bVar4 == null) {
                                continue;
                            } else {
                                Iterator<f> it6 = bVar2.n(bVar2.z(gVarPop3)).iterator();
                                while (it6.hasNext()) {
                                    g gVarA2 = bVar4.a(x10, it6.next());
                                    if (bVar2.j(bVar2.z(gVarA2))) {
                                        x10.a();
                                        return true;
                                    }
                                    arrayDeque3.add(gVarA2);
                                }
                            }
                        }
                    }
                    x10.a();
                    return false;
                }
                if (size == 1) {
                    return h(x10, bVar2.J((g) p042bi.v.a0(arrayList2)), hU2);
                }
                p484xj.a aVar = new p484xj.a(bVar2.h0(superConstructor));
                int iH0 = bVar2.h0(superConstructor);
                int i12 = 0;
                boolean z16 = false;
                while (i12 < iH0) {
                    z16 = (z16 || bVar2.l0(bVar2.d0(superConstructor, i12)) != q.OUT) ? z13 : z14;
                    if (z16) {
                        z10 = z13;
                        z11 = z14;
                    } else {
                        ArrayList arrayList3 = new ArrayList(p.A(arrayList2, i11));
                        for (g gVar4 : arrayList2) {
                            boolean z17 = z13;
                            boolean z18 = z14;
                            j jVarB0 = bVar2.b0(gVar4, i12);
                            if (jVarB0 != null) {
                                if (bVar2.D(jVarB0) != q.INV) {
                                    jVarB0 = null;
                                }
                                if (jVarB0 != null && (o0VarG = bVar2.G(jVarB0)) != null) {
                                    arrayList3.add(o0VarG);
                                    z14 = z18;
                                    z13 = z17;
                                }
                            }
                            throw new IllegalStateException(("Incorrect type: " + gVar4 + ", subType: " + gVarS + ", superType: " + hU2).toString());
                        }
                        z10 = z13;
                        z11 = z14;
                        aVar.add(bVar2.o(bVar2.v(arrayList3)));
                    }
                    i12++;
                    i11 = 10;
                    z14 = z11;
                    z13 = z10;
                }
                boolean z19 = z13;
                boolean z20 = z14;
                if (!z16 && h(x10, aVar, hU2)) {
                    return z19;
                }
                boolean zH = z20;
                for (g gVar5 : arrayList2) {
                    if (!zH) {
                        zH = h(x10, bVar2.J(gVar5), hU2);
                    }
                }
                Unit unit = Unit.f62964a;
                return zH;
            }
        }
        return true;
    }

    public static boolean j(b bVar, f fVar, f fVar2, k kVar) {
        g0 g0VarW;
        f fVarE = bVar.E(fVar);
        if (!(fVarE instanceof c)) {
            return false;
        }
        c cVar = (c) fVarE;
        if (bVar.f0(cVar) || !bVar.p(bVar.t(bVar.i0(cVar))) || bVar.V(cVar) != p484xj.b.FOR_SUBTYPING) {
            return false;
        }
        Y yP0 = bVar.p0(fVar2);
        p484xj.p pVar = yP0 instanceof p484xj.p ? (p484xj.p) yP0 : null;
        return (pVar == null || (g0VarW = bVar.W(pVar)) == null || !bVar.m0(g0VarW, kVar)) ? false : true;
    }
}
