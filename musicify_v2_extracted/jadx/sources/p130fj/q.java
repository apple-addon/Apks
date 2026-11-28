package p130fj;

import A.c;
import Bi.i;
import Bi.m;
import Bi.s;
import Ei.AbstractC1083p;
import Ei.B;
import Ei.C1084q;
import Ei.D;
import Ei.EnumC1073f;
import Ei.I;
import Ei.InterfaceC1068a;
import Ei.InterfaceC1069b;
import Ei.InterfaceC1071d;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1076i;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1080m;
import Ei.InterfaceC1081n;
import Ei.InterfaceC1088v;
import Ei.S;
import Ei.T;
import Ei.U;
import Ei.W;
import Ei.X;
import Ei.f0;
import Ei.g0;
import Ei.k0;
import Ei.n0;
import Ei.o0;
import Ei.r;
import Fi.d;
import Gj.C1149a;
import Hi.A;
import Hi.AbstractC1207f;
import Hi.AbstractC1211j;
import Hi.AbstractC1215n;
import Hi.C1216o;
import Hi.H;
import Hi.J;
import Hi.N;
import Hi.P;
import Hi.V;
import Hi.e0;
import Ri.C2033l;
import Vi.C2623u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import p020ai.l;
import p020ai.n;
import p020ai.t;
import p042bi.o;
import p042bi.p;
import p042bi.v;
import p042bi.x;
import p087dj.f;
import p151gj.h;
import p190ij.C5078a;
import p190ij.C5079b;
import p190ij.g;
import p388sj.w;
import p426uj.AbstractC6327t;
import p426uj.AbstractC6333z;
import p426uj.C6309a;
import p426uj.C6322n;
import p426uj.C6332y;
import p426uj.Q;
import p426uj.Y;
import p426uj.d0;
import p426uj.m0;
import p426uj.q0;
import wj.j;
import wj.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends n implements s {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f58196f = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w f58197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t f58198e = l.b(new C2033l(this, 1));

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements InterfaceC1080m<Unit, StringBuilder> {

        /* JADX INFO: renamed from: fj.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0688a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f58200a;

            static {
                int[] iArr = new int[B.values().length];
                try {
                    iArr[B.PRETTY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[B.DEBUG.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[B.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f58200a = iArr;
            }
        }

        public a() {
        }

        /* JADX WARN: Code duplicated, block: B:24:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:56:0x01ac  */
        /* JADX WARN: Code duplicated, block: B:58:0x01b3  */
        /* JADX WARN: Code duplicated, block: B:59:0x01b6  */
        public final void a(InterfaceC1088v interfaceC1088v, StringBuilder builder) {
            String strY;
            boolean z10;
            kotlin.jvm.internal.l.g(builder, "builder");
            q qVar = q.this;
            boolean zR = qVar.r();
            w wVar = qVar.f58197d;
            if (!zR) {
                v vVar = wVar.f58237g;
                p445vi.l<?>[] lVarArr = w.f58206Y;
                if (!((Boolean) vVar.c(wVar, lVarArr[5])).booleanValue()) {
                    List<X> listW0 = interfaceC1088v.w0();
                    kotlin.jvm.internal.l.f(listW0, "getContextReceiverParameters(...)");
                    qVar.C(builder, listW0);
                    qVar.y(builder, interfaceC1088v, null);
                    r visibility = interfaceC1088v.getVisibility();
                    kotlin.jvm.internal.l.f(visibility, "getVisibility(...)");
                    qVar.i0(visibility, builder);
                    qVar.N(interfaceC1088v, builder);
                    if (((Boolean) wVar.f58226T.c(wVar, lVarArr[44])).booleanValue()) {
                        qVar.L(interfaceC1088v, builder);
                    }
                    qVar.T(interfaceC1088v, builder);
                    if (((Boolean) wVar.f58226T.c(wVar, lVarArr[44])).booleanValue()) {
                        boolean z11 = false;
                        if (interfaceC1088v.isOperator()) {
                            Collection<? extends InterfaceC1069b> collectionK = interfaceC1088v.k();
                            kotlin.jvm.internal.l.f(collectionK, "getOverriddenDescriptors(...)");
                            Collection<? extends InterfaceC1069b> collection = collectionK;
                            if (!collection.isEmpty()) {
                                Iterator<T> it = collection.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (((InterfaceC1088v) it.next()).isOperator()) {
                                            if (!((Boolean) wVar.f58221O.c(wVar, w.f58206Y[39])).booleanValue()) {
                                                z10 = false;
                                            }
                                        }
                                    }
                                }
                            }
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (interfaceC1088v.isInfix()) {
                            Collection<? extends InterfaceC1069b> collectionK2 = interfaceC1088v.k();
                            kotlin.jvm.internal.l.f(collectionK2, "getOverriddenDescriptors(...)");
                            Collection<? extends InterfaceC1069b> collection2 = collectionK2;
                            if (!collection2.isEmpty()) {
                                Iterator<T> it2 = collection2.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (((InterfaceC1088v) it2.next()).isInfix()) {
                                            if (!((Boolean) wVar.f58221O.c(wVar, w.f58206Y[39])).booleanValue()) {
                                                break;
                                            } else {
                                                break;
                                            }
                                        }
                                    }
                                    z11 = true;
                                    break;
                                }
                            }
                            z11 = true;
                            break;
                        }
                        qVar.O(builder, interfaceC1088v.D(), "tailrec");
                        qVar.O(builder, interfaceC1088v.isSuspend(), "suspend");
                        qVar.O(builder, interfaceC1088v.isInline(), "inline");
                        qVar.O(builder, z11, "infix");
                        qVar.O(builder, z10, "operator");
                    } else {
                        qVar.O(builder, interfaceC1088v.isSuspend(), "suspend");
                    }
                    qVar.K(interfaceC1088v, builder);
                    if (qVar.u()) {
                        if (interfaceC1088v.B0()) {
                            builder.append("/*isHiddenToOvercomeSignatureClash*/ ");
                        }
                        if (interfaceC1088v.E0()) {
                            builder.append("/*isHiddenForResolutionEverywhereBesideSupercalls*/ ");
                        }
                    }
                }
                builder.append(qVar.J("fun"));
                builder.append(" ");
                List<g0> typeParameters = interfaceC1088v.getTypeParameters();
                kotlin.jvm.internal.l.f(typeParameters, "getTypeParameters(...)");
                qVar.d0(typeParameters, builder, true);
                qVar.V(interfaceC1088v, builder);
            }
            qVar.Q(interfaceC1088v, builder, true);
            List<n0> listG = interfaceC1088v.g();
            kotlin.jvm.internal.l.f(listG, "getValueParameters(...)");
            qVar.h0(listG, interfaceC1088v.e0(), builder);
            qVar.W(interfaceC1088v, builder);
            AbstractC6333z returnType = interfaceC1088v.getReturnType();
            v vVar2 = wVar.l;
            p445vi.l<?>[] lVarArr2 = w.f58206Y;
            if (!((Boolean) vVar2.c(wVar, lVarArr2[10])).booleanValue()) {
                if (((Boolean) wVar.f58241k.c(wVar, lVarArr2[9])).booleanValue() || returnType == null) {
                    builder.append(": ");
                    if (returnType == null) {
                        strY = "[NULL]";
                    } else {
                        strY = qVar.Y(returnType);
                    }
                    builder.append(strY);
                } else {
                    f fVar = m.f1460e;
                    if (!m.E(returnType, s.a.f1525d)) {
                        builder.append(": ");
                        if (returnType == null) {
                            strY = "[NULL]";
                        } else {
                            strY = qVar.Y(returnType);
                        }
                        builder.append(strY);
                    }
                }
            }
            List<g0> typeParameters2 = interfaceC1088v.getTypeParameters();
            kotlin.jvm.internal.l.f(typeParameters2, "getTypeParameters(...)");
            qVar.j0(builder, typeParameters2);
        }

        @Override // Ei.InterfaceC1080m
        public final Object b(J j10, Object obj) {
            InterfaceC1071d interfaceC1071dF;
            String str;
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.l.g(builder, "builder");
            q qVar = q.this;
            qVar.getClass();
            boolean z10 = j10.getKind() == EnumC1073f.ENUM_ENTRY;
            if (!qVar.r()) {
                List<X> listY = j10.Y();
                kotlin.jvm.internal.l.f(listY, "getContextReceivers(...)");
                qVar.C(builder, listY);
                qVar.y(builder, j10, null);
                if (!z10) {
                    r visibility = j10.getVisibility();
                    kotlin.jvm.internal.l.f(visibility, "getVisibility(...)");
                    qVar.i0(visibility, builder);
                }
                if ((j10.getKind() != EnumC1073f.INTERFACE || j10.p() != B.ABSTRACT) && (!j10.getKind().a() || j10.p() != B.FINAL)) {
                    B bP = j10.p();
                    kotlin.jvm.internal.l.f(bP, "getModality(...)");
                    qVar.M(bP, builder, q.v(j10));
                }
                qVar.L(j10, builder);
                qVar.O(builder, qVar.q().contains(r.INNER) && j10.A(), "inner");
                qVar.O(builder, qVar.q().contains(r.DATA) && j10.G0(), "data");
                qVar.O(builder, qVar.q().contains(r.INLINE) && j10.isInline(), "inline");
                qVar.O(builder, qVar.q().contains(r.VALUE) && j10.q(), "value");
                qVar.O(builder, qVar.q().contains(r.FUN) && j10.c0(), "fun");
                if (j10 instanceof f0) {
                    str = "typealias";
                } else if (j10.Z()) {
                    str = "companion object";
                } else {
                    switch (n.a.C0687a.f58192a[j10.getKind().ordinal()]) {
                        case 1:
                            str = "class";
                            break;
                        case 2:
                            str = "interface";
                            break;
                        case 3:
                            str = "enum class";
                            break;
                        case 4:
                            str = "object";
                            break;
                        case 5:
                            str = "annotation class";
                            break;
                        case 6:
                            str = "enum entry";
                            break;
                        default:
                            throw new n();
                    }
                }
                builder.append(qVar.J(str));
            }
            boolean zL = h.l(j10);
            w wVar = qVar.f58197d;
            if (zL) {
                if (((Boolean) wVar.f58213G.c(wVar, w.f58206Y[31])).booleanValue()) {
                    if (qVar.r()) {
                        builder.append("companion object");
                    }
                    q.X(builder);
                    InterfaceC1078k interfaceC1078kD = j10.d();
                    if (interfaceC1078kD != null) {
                        builder.append("of ");
                        f name = interfaceC1078kD.getName();
                        kotlin.jvm.internal.l.f(name, "getName(...)");
                        builder.append(qVar.P(name, false));
                    }
                }
                if (qVar.u() || !kotlin.jvm.internal.l.c(j10.getName(), p087dj.h.f56910b)) {
                    if (!qVar.r()) {
                        q.X(builder);
                    }
                    f name2 = j10.getName();
                    kotlin.jvm.internal.l.f(name2, "getName(...)");
                    builder.append(qVar.P(name2, true));
                }
            } else {
                if (!qVar.r()) {
                    q.X(builder);
                }
                qVar.Q(j10, builder, true);
            }
            if (!z10) {
                List<g0> listN = j10.n();
                kotlin.jvm.internal.l.f(listN, "getDeclaredTypeParameters(...)");
                qVar.d0(listN, builder, false);
                qVar.A(j10, builder);
                if (!j10.getKind().a() && ((Boolean) wVar.f58239i.c(wVar, w.f58206Y[7])).booleanValue() && (interfaceC1071dF = j10.F()) != null) {
                    builder.append(" ");
                    qVar.y(builder, interfaceC1071dF, null);
                    r visibility2 = interfaceC1071dF.getVisibility();
                    kotlin.jvm.internal.l.f(visibility2, "getVisibility(...)");
                    qVar.i0(visibility2, builder);
                    builder.append(qVar.J("constructor"));
                    List<n0> listG = interfaceC1071dF.g();
                    kotlin.jvm.internal.l.f(listG, "getValueParameters(...)");
                    qVar.h0(listG, interfaceC1071dF.e0(), builder);
                }
                if (!((Boolean) wVar.f58252x.c(wVar, w.f58206Y[22])).booleanValue() && !m.F(j10.m())) {
                    Collection<AbstractC6333z> collectionB = j10.i().b();
                    kotlin.jvm.internal.l.f(collectionB, "getSupertypes(...)");
                    if (!collectionB.isEmpty() && (collectionB.size() != 1 || !m.y(collectionB.iterator().next()))) {
                        q.X(builder);
                        builder.append(": ");
                        v.h0(collectionB, builder, ", ", null, null, new Bi.l(qVar, 2), 60);
                    }
                }
                qVar.j0(builder, listN);
            }
            return Unit.f62964a;
        }

        @Override // Ei.InterfaceC1080m
        public final Object c(N n10, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.l.g(builder, "builder");
            q.this.Q(n10, builder, true);
            return Unit.f62964a;
        }

        @Override // Ei.InterfaceC1080m
        public final Object d(P p8, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.l.g(builder, "builder");
            q qVar = q.this;
            qVar.getClass();
            builder.append(qVar.J("package-fragment"));
            String strH = qVar.H(p8.f6418e.f56897a);
            if (strH.length() > 0) {
                builder.append(" ");
                builder.append(strH);
            }
            if (qVar.f58197d.n()) {
                builder.append(" in ");
                qVar.Q(p8.d(), builder, false);
            }
            return Unit.f62964a;
        }

        public final void e(T t9, StringBuilder sb2, String str) {
            q qVar = q.this;
            w wVar = qVar.f58197d;
            int i10 = C0688a.f58200a[((B) wVar.f58214H.c(wVar, w.f58206Y[32])).ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    a(t9, sb2);
                    return;
                } else {
                    if (i10 != 3) {
                        throw new n();
                    }
                    return;
                }
            }
            qVar.L(t9, sb2);
            sb2.append(str.concat(" for "));
            U uV = t9.V();
            kotlin.jvm.internal.l.f(uV, "getCorrespondingProperty(...)");
            q.n(qVar, uV, sb2);
        }

        @Override // Ei.InterfaceC1080m
        public final Object f(H h3, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.l.g(builder, "builder");
            q qVar = q.this;
            qVar.getClass();
            builder.append(qVar.J("package"));
            String strH = qVar.H(h3.f6389d.f56897a);
            if (strH.length() > 0) {
                builder.append(" ");
                builder.append(strH);
            }
            if (qVar.f58197d.n()) {
                builder.append(" in context of ");
                qVar.Q(h3.f6388c, builder, false);
            }
            return Unit.f62964a;
        }

        @Override // Ei.InterfaceC1080m
        public final Object g(AbstractC1215n abstractC1215n, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.l.g(builder, "builder");
            q.this.b0(abstractC1215n, builder, true);
            return Unit.f62964a;
        }

        @Override // Ei.InterfaceC1080m
        public final Object h(AbstractC1207f abstractC1207f, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.l.g(builder, "builder");
            builder.append(abstractC1207f.getName());
            return Unit.f62964a;
        }

        @Override // Ei.InterfaceC1080m
        public final Object i(Hi.T descriptor, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.l.g(descriptor, "descriptor");
            kotlin.jvm.internal.l.g(builder, "builder");
            q.n(q.this, descriptor, builder);
            return Unit.f62964a;
        }

        @Override // Ei.InterfaceC1080m
        public final Object j(Hi.U u9, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.l.g(builder, "builder");
            e(u9, builder, "getter");
            return Unit.f62964a;
        }

        @Override // Ei.InterfaceC1080m
        public final /* bridge */ /* synthetic */ Unit k(InterfaceC1088v interfaceC1088v, StringBuilder sb2) {
            a(interfaceC1088v, sb2);
            return Unit.f62964a;
        }

        @Override // Ei.InterfaceC1080m
        public final Object l(AbstractC1211j abstractC1211j, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.l.g(builder, "builder");
            q qVar = q.this;
            qVar.getClass();
            qVar.y(builder, abstractC1211j, null);
            AbstractC1083p abstractC1083p = abstractC1211j.f6506f;
            kotlin.jvm.internal.l.f(abstractC1083p, "getVisibility(...)");
            qVar.i0(abstractC1083p, builder);
            qVar.L(abstractC1211j, builder);
            builder.append(qVar.J("typealias"));
            builder.append(" ");
            qVar.Q(abstractC1211j, builder, true);
            qVar.d0(abstractC1211j.n(), builder, false);
            qVar.A(abstractC1211j, builder);
            builder.append(" = ");
            builder.append(qVar.Y(((w) abstractC1211j).s0()));
            return Unit.f62964a;
        }

        @Override // Ei.InterfaceC1080m
        public final Object m(e0 e0Var, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.l.g(builder, "builder");
            q.this.g0(e0Var, true, builder, true);
            return Unit.f62964a;
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0048  */
        @Override // Ei.InterfaceC1080m
        public final Object n(C1216o c1216o, Object obj) {
            boolean z10;
            InterfaceC1071d interfaceC1071dF;
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.l.g(builder, "builder");
            q qVar = q.this;
            qVar.getClass();
            qVar.y(builder, c1216o, null);
            w wVar = qVar.f58197d;
            wVar.getClass();
            p445vi.l<?>[] lVarArr = w.f58206Y;
            if (((Boolean) wVar.f58244o.c(wVar, lVarArr[13])).booleanValue() || c1216o.b0().p() != B.SEALED) {
                r visibility = c1216o.getVisibility();
                kotlin.jvm.internal.l.f(visibility, "getVisibility(...)");
                if (qVar.i0(visibility, builder)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            qVar.K(c1216o, builder);
            boolean zBooleanValue = ((Boolean) wVar.f58222P.c(wVar, lVarArr[40])).booleanValue();
            boolean z11 = c1216o.f6524g0;
            boolean z12 = zBooleanValue || !z11 || z10;
            if (z12) {
                builder.append(qVar.J("constructor"));
            }
            InterfaceC1072e interfaceC1072eX0 = c1216o.d();
            kotlin.jvm.internal.l.f(interfaceC1072eX0, "getContainingDeclaration(...)");
            if (((Boolean) wVar.f58207A.c(wVar, lVarArr[25])).booleanValue()) {
                if (z12) {
                    builder.append(" ");
                }
                qVar.Q(interfaceC1072eX0, builder, true);
                qVar.d0(c1216o.getTypeParameters(), builder, false);
            }
            List<n0> listG = c1216o.g();
            kotlin.jvm.internal.l.f(listG, "getValueParameters(...)");
            qVar.h0(listG, c1216o.e0(), builder);
            if (((Boolean) wVar.f58246q.c(wVar, lVarArr[15])).booleanValue() && !z11 && (interfaceC1071dF = interfaceC1072eX0.F()) != null) {
                List<n0> listG2 = interfaceC1071dF.g();
                kotlin.jvm.internal.l.f(listG2, "getValueParameters(...)");
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listG2) {
                    n0 n0Var = (n0) obj2;
                    if (!n0Var.z0() && n0Var.t0() == null) {
                        arrayList.add(obj2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    builder.append(" : ");
                    builder.append(qVar.J("this"));
                    builder.append(v.j0(arrayList, ", ", "(", ")", p.f58195a, 24));
                }
            }
            if (((Boolean) wVar.f58207A.c(wVar, w.f58206Y[25])).booleanValue()) {
                qVar.j0(builder, c1216o.getTypeParameters());
            }
            return Unit.f62964a;
        }

        @Override // Ei.InterfaceC1080m
        public final Object o(V v9, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.l.g(builder, "builder");
            e(v9, builder, "setter");
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f58201a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f58202b;

        static {
            int[] iArr = new int[C.values().length];
            try {
                iArr[C.PLAIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C.HTML.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f58201a = iArr;
            int[] iArr2 = new int[A.values().length];
            try {
                iArr2[A.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[A.ONLY_NON_SYNTHESIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[A.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f58202b = iArr2;
        }
    }

    public q(w wVar) {
        this.f58197d = wVar;
    }

    public static void X(StringBuilder sb2) {
        int length = sb2.length();
        if (length == 0 || sb2.charAt(length - 1) != ' ') {
            sb2.append(' ');
        }
    }

    public static boolean k0(AbstractC6333z abstractC6333z) {
        if (!i.h(abstractC6333z)) {
            return false;
        }
        List<d0> listY = abstractC6333z.y();
        if ((listY instanceof Collection) && listY.isEmpty()) {
            return true;
        }
        Iterator<T> it = listY.iterator();
        while (it.hasNext()) {
            if (((d0) it.next()).b()) {
                return false;
            }
        }
        return true;
    }

    public static final void n(q qVar, U u9, StringBuilder sb2) {
        if (!qVar.r()) {
            w wVar = qVar.f58197d;
            v vVar = wVar.f58237g;
            p445vi.l<?>[] lVarArr = w.f58206Y;
            if (!((Boolean) vVar.c(wVar, lVarArr[5])).booleanValue()) {
                List<X> listW0 = u9.w0();
                kotlin.jvm.internal.l.f(listW0, "getContextReceiverParameters(...)");
                qVar.C(sb2, listW0);
                if (qVar.q().contains(r.ANNOTATIONS)) {
                    qVar.y(sb2, u9, null);
                    A aV0 = u9.v0();
                    if (aV0 != null) {
                        qVar.y(sb2, aV0, d.FIELD);
                    }
                    A aP = u9.P();
                    if (aP != null) {
                        qVar.y(sb2, aP, d.PROPERTY_DELEGATE_FIELD);
                    }
                    if (((B) wVar.f58214H.c(wVar, lVarArr[32])) == B.NONE) {
                        Hi.U getter = u9.getGetter();
                        if (getter != null) {
                            qVar.y(sb2, getter, d.PROPERTY_GETTER);
                        }
                        W wE = u9.e();
                        if (wE != null) {
                            qVar.y(sb2, wE, d.PROPERTY_SETTER);
                            List<n0> listG = wE.g();
                            kotlin.jvm.internal.l.f(listG, "getValueParameters(...)");
                            n0 n0Var = (n0) v.z0(listG);
                            kotlin.jvm.internal.l.d(n0Var);
                            qVar.y(sb2, n0Var, d.SETTER_PARAMETER);
                        }
                    }
                }
                r visibility = u9.getVisibility();
                kotlin.jvm.internal.l.f(visibility, "getVisibility(...)");
                qVar.i0(visibility, sb2);
                qVar.O(sb2, qVar.q().contains(r.CONST) && u9.isConst(), "const");
                qVar.L(u9, sb2);
                qVar.N(u9, sb2);
                qVar.T(u9, sb2);
                qVar.O(sb2, qVar.q().contains(r.LATEINIT) && u9.x0(), "lateinit");
                qVar.K(u9, sb2);
            }
            qVar.f0(u9, sb2, false);
            List<g0> typeParameters = u9.getTypeParameters();
            kotlin.jvm.internal.l.f(typeParameters, "getTypeParameters(...)");
            qVar.d0(typeParameters, sb2, true);
            qVar.V(u9, sb2);
        }
        qVar.Q(u9, sb2, true);
        sb2.append(": ");
        AbstractC6333z type = u9.getType();
        kotlin.jvm.internal.l.f(type, "getType(...)");
        sb2.append(qVar.Y(type));
        qVar.W(u9, sb2);
        qVar.I(u9, sb2);
        List<g0> typeParameters2 = u9.getTypeParameters();
        kotlin.jvm.internal.l.f(typeParameters2, "getTypeParameters(...)");
        qVar.j0(sb2, typeParameters2);
    }

    public static B v(Ei.A a10) {
        if (a10 instanceof InterfaceC1072e) {
            return ((InterfaceC1072e) a10).getKind() == EnumC1073f.INTERFACE ? B.ABSTRACT : B.FINAL;
        }
        InterfaceC1078k interfaceC1078kD = a10.d();
        InterfaceC1072e interfaceC1072e = interfaceC1078kD instanceof InterfaceC1072e ? (InterfaceC1072e) interfaceC1078kD : null;
        if (interfaceC1072e == null) {
            return B.FINAL;
        }
        if (!(a10 instanceof InterfaceC1069b)) {
            return B.FINAL;
        }
        InterfaceC1069b interfaceC1069b = (InterfaceC1069b) a10;
        Collection<? extends InterfaceC1069b> collectionK = interfaceC1069b.k();
        kotlin.jvm.internal.l.f(collectionK, "getOverriddenDescriptors(...)");
        if (!collectionK.isEmpty() && interfaceC1072e.p() != B.FINAL) {
            return B.OPEN;
        }
        if (interfaceC1072e.getKind() != EnumC1073f.INTERFACE || kotlin.jvm.internal.l.c(interfaceC1069b.getVisibility(), C1084q.f3452a)) {
            return B.FINAL;
        }
        B bP = interfaceC1069b.p();
        B b10 = B.ABSTRACT;
        return bP == b10 ? b10 : B.OPEN;
    }

    public final void A(InterfaceC1076i interfaceC1076i, StringBuilder sb2) {
        List<g0> listN = interfaceC1076i.n();
        kotlin.jvm.internal.l.f(listN, "getDeclaredTypeParameters(...)");
        List<g0> parameters = interfaceC1076i.i().getParameters();
        kotlin.jvm.internal.l.f(parameters, "getParameters(...)");
        if (u() && interfaceC1076i.A() && parameters.size() > listN.size()) {
            sb2.append(" /*captured type parameters: ");
            c0(sb2, parameters.subList(listN.size(), parameters.size()));
            sb2.append("*/");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String B(g<?> gVar) {
        w wVar = this.f58197d;
        p308oi.l lVar = (p308oi.l) wVar.f58251v.c(wVar, w.f58206Y[20]);
        if (lVar != null) {
            return (String) lVar.invoke(gVar);
        }
        if (gVar instanceof C5079b) {
            Iterable iterable = (Iterable) ((C5079b) gVar).f59905a;
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                String strB = B((g) it.next());
                if (strB != null) {
                    arrayList.add(strB);
                }
            }
            return v.j0(arrayList, ", ", "{", "}", null, 56);
        }
        if (gVar instanceof C5078a) {
            return Gj.A.V(x((Fi.b) ((C5078a) gVar).f59905a, null), "@");
        }
        if (!(gVar instanceof p190ij.t)) {
            return gVar.toString();
        }
        ij.t.a aVar = (ij.t.a) ((p190ij.t) gVar).f59905a;
        if (aVar instanceof ij.t.a.C0711a) {
            return ((ij.t.a.C0711a) aVar).f59914a + "::class";
        }
        if (!(aVar instanceof ij.t.a.b)) {
            throw new n();
        }
        ij.t.a.b bVar = (ij.t.a.b) aVar;
        String strC = bVar.f59915a.f59903a.a().f56897a.f56900a;
        int i10 = bVar.f59915a.f59904b;
        for (int i11 = 0; i11 < i10; i11++) {
            strC = J3.J.c('>', "kotlin.Array<", strC);
        }
        return c.d(strC, "::class");
    }

    public final void C(StringBuilder sb2, List list) {
        if (list.isEmpty()) {
            return;
        }
        sb2.append("context(");
        Iterator it = list.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            int i11 = i10 + 1;
            X x10 = (X) it.next();
            y(sb2, x10, d.RECEIVER);
            AbstractC6333z type = x10.getType();
            kotlin.jvm.internal.l.f(type, "getType(...)");
            sb2.append(G(type));
            if (i10 == o.s(list)) {
                sb2.append(") ");
            } else {
                sb2.append(", ");
            }
            i10 = i11;
        }
    }

    public final void D(StringBuilder sb2, p426uj.H h3) {
        y(sb2, h3, null);
        C6322n c6322n = h3 instanceof C6322n ? (C6322n) h3 : null;
        p426uj.H h10 = c6322n != null ? c6322n.f77070b : null;
        if (p133g1.c.l(h3)) {
            boolean z10 = h3 instanceof wj.i;
            boolean z11 = z10 && ((wj.i) h3).f82353d.e();
            w wVar = this.f58197d;
            if (z11 && ((Boolean) wVar.f58228V.c(wVar, w.f58206Y[47])).booleanValue()) {
                wj.l lVar = wj.l.f82361a;
                if (z10) {
                    ((wj.i) h3).f82353d.e();
                }
                Y yN0 = h3.n0();
                kotlin.jvm.internal.l.e(yN0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
                sb2.append(E(((j) yN0).f82359b[0]));
            } else {
                if (!z10 || ((Boolean) wVar.f58230X.c(wVar, w.f58206Y[49])).booleanValue()) {
                    sb2.append(h3.n0().toString());
                } else {
                    sb2.append(((wj.i) h3).f82357h);
                }
                sb2.append(Z(h3.y()));
            }
        } else {
            if (h3 instanceof Q) {
                throw null;
            }
            if (h10 instanceof Q) {
                ((Q) h10).getClass();
                throw null;
            }
            Y yN1 = h3.n0();
            InterfaceC1075h interfaceC1075hD = h3.n0().d();
            S sF = k0.f(h3, interfaceC1075hD instanceof InterfaceC1076i ? (InterfaceC1076i) interfaceC1075hD : null, 0);
            if (sF == null) {
                sb2.append(a0(yN1));
                sb2.append(Z(h3.y()));
            } else {
                U(sb2, sF);
            }
            Unit unit = Unit.f62964a;
        }
        if (h3.I0()) {
            sb2.append("?");
        }
        if (h3 instanceof C6322n) {
            sb2.append(" & Any");
        }
    }

    public final String E(String str) {
        int i10 = b.f58201a[s().ordinal()];
        if (i10 == 1) {
            return str;
        }
        if (i10 == 2) {
            return F9.j.c("<font color=red><b>", str, "</b></font>");
        }
        throw new n();
    }

    public final String F(String lowerRendered, String upperRendered, m mVar) {
        kotlin.jvm.internal.l.g(lowerRendered, "lowerRendered");
        kotlin.jvm.internal.l.g(upperRendered, "upperRendered");
        if (Bj.a.p(lowerRendered, upperRendered)) {
            return Gj.w.E(upperRendered, "(", false) ? F9.j.c("(", lowerRendered, ")!") : lowerRendered.concat("!");
        }
        String strI0 = Gj.A.i0(p().a(mVar.j(s.a.f1495C), this), "Collection");
        String strM = Bj.a.m(lowerRendered, strI0.concat("Mutable"), upperRendered, strI0, strI0.concat("(Mutable)"));
        if (strM != null) {
            return strM;
        }
        String strM2 = Bj.a.m(lowerRendered, strI0.concat("MutableMap.MutableEntry"), upperRendered, strI0.concat("Map.Entry"), strI0.concat("(Mutable)Map.(Mutable)Entry"));
        if (strM2 != null) {
            return strM2;
        }
        String strI1 = Gj.A.i0(p().a(mVar.k("Array"), this), "Array");
        String strM3 = Bj.a.m(lowerRendered, strI1.concat(o("Array<")), upperRendered, strI1.concat(o("Array<out ")), strI1.concat(o("Array<(out) ")));
        if (strM3 != null) {
            return strM3;
        }
        return "(" + lowerRendered + ".." + upperRendered + ')';
    }

    public final String G(AbstractC6333z abstractC6333z) {
        String strY = Y(abstractC6333z);
        return ((!k0(abstractC6333z) || m0.e(abstractC6333z)) && !(abstractC6333z instanceof C6322n)) ? strY : J3.J.c(')', "(", strY);
    }

    public final String H(p087dj.d fqName) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        return o(Bj.a.l(p087dj.d.e(fqName)));
    }

    public final void I(o0 o0Var, StringBuilder sb2) {
        g<?> gVarL0;
        String strB;
        w wVar = this.f58197d;
        if (!((Boolean) wVar.f58250u.c(wVar, w.f58206Y[19])).booleanValue() || (gVarL0 = o0Var.l0()) == null || (strB = B(gVarL0)) == null) {
            return;
        }
        sb2.append(" = ");
        sb2.append(o(strB));
    }

    public final String J(String str) {
        int i10 = b.f58201a[s().ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                throw new n();
            }
            w wVar = this.f58197d;
            if (!((Boolean) wVar.f58229W.c(wVar, w.f58206Y[48])).booleanValue()) {
                return F9.j.c("<b>", str, "</b>");
            }
        }
        return str;
    }

    public final void K(InterfaceC1069b interfaceC1069b, StringBuilder sb2) {
        if (q().contains(r.MEMBER_KIND) && u() && interfaceC1069b.getKind() != InterfaceC1069b.a.DECLARATION) {
            sb2.append("/*");
            sb2.append(Bj.a.o(interfaceC1069b.getKind().name()));
            sb2.append("*/ ");
        }
    }

    public final void L(Ei.A a10, StringBuilder sb2) {
        O(sb2, a10.isExternal(), "external");
        boolean z10 = false;
        O(sb2, q().contains(r.EXPECT) && a10.h0(), "expect");
        if (q().contains(r.ACTUAL) && a10.X()) {
            z10 = true;
        }
        O(sb2, z10, "actual");
    }

    public final void M(B b10, StringBuilder sb2, B b11) {
        w wVar = this.f58197d;
        if (((Boolean) wVar.f58245p.c(wVar, w.f58206Y[14])).booleanValue() || b10 != b11) {
            O(sb2, q().contains(r.MODALITY), Bj.a.o(b10.name()));
        }
    }

    public final void N(InterfaceC1069b interfaceC1069b, StringBuilder sb2) {
        if (h.s(interfaceC1069b) && interfaceC1069b.p() == B.FINAL) {
            return;
        }
        w wVar = this.f58197d;
        if (((z) wVar.f58208B.c(wVar, w.f58206Y[26])) == z.RENDER_OVERRIDE && interfaceC1069b.p() == B.OPEN && !interfaceC1069b.k().isEmpty()) {
            return;
        }
        B bP = interfaceC1069b.p();
        kotlin.jvm.internal.l.f(bP, "getModality(...)");
        M(bP, sb2, v(interfaceC1069b));
    }

    public final void O(StringBuilder sb2, boolean z10, String str) {
        if (z10) {
            sb2.append(J(str));
            sb2.append(" ");
        }
    }

    public final String P(f fVar, boolean z10) {
        String strO = o(Bj.a.k(fVar));
        w wVar = this.f58197d;
        return (((Boolean) wVar.f58229W.c(wVar, w.f58206Y[48])).booleanValue() && s() == C.HTML && z10) ? F9.j.c("<b>", strO, "</b>") : strO;
    }

    public final void Q(InterfaceC1078k interfaceC1078k, StringBuilder sb2, boolean z10) {
        f name = interfaceC1078k.getName();
        kotlin.jvm.internal.l.f(name, "getName(...)");
        sb2.append(P(name, z10));
    }

    public final void R(StringBuilder sb2, AbstractC6333z abstractC6333z) {
        p426uj.o0 o0VarK0 = abstractC6333z.K0();
        C6309a c6309a = o0VarK0 instanceof C6309a ? (C6309a) o0VarK0 : null;
        if (c6309a == null) {
            S(sb2, abstractC6333z);
            return;
        }
        w wVar = this.f58197d;
        v vVar = wVar.f58224R;
        p445vi.l<?>[] lVarArr = w.f58206Y;
        boolean zBooleanValue = ((Boolean) vVar.c(wVar, lVarArr[42])).booleanValue();
        p426uj.H h3 = c6309a.f77034c;
        p426uj.H h10 = c6309a.f77033b;
        if (zBooleanValue) {
            S(sb2, h10);
            if (((Boolean) wVar.f58225S.c(wVar, lVarArr[43])).booleanValue()) {
                C cS = s();
                C c10 = C.HTML;
                if (cS == c10) {
                    sb2.append("<font color=\"808080\"><i>");
                }
                sb2.append(" /* ");
                sb2.append("from: ");
                S(sb2, h3);
                sb2.append(" */");
                if (s() == c10) {
                    sb2.append("</i></font>");
                    return;
                }
                return;
            }
            return;
        }
        S(sb2, h3);
        if (((Boolean) wVar.f58223Q.c(wVar, lVarArr[41])).booleanValue()) {
            C cS2 = s();
            C c11 = C.HTML;
            if (cS2 == c11) {
                sb2.append("<font color=\"808080\"><i>");
            }
            sb2.append(" /* ");
            sb2.append("= ");
            S(sb2, h10);
            sb2.append(" */");
            if (s() == c11) {
                sb2.append("</i></font>");
            }
        }
    }

    public final void S(StringBuilder sb2, AbstractC6333z abstractC6333z) {
        f fVarC;
        String strO;
        boolean z10 = abstractC6333z instanceof q0;
        w wVar = this.f58197d;
        if (z10 && wVar.n() && !((q0) abstractC6333z).M0()) {
            sb2.append("<Not computed yet>");
            return;
        }
        p426uj.o0 o0VarK0 = abstractC6333z.K0();
        if (o0VarK0 instanceof AbstractC6327t) {
            sb2.append(((AbstractC6327t) o0VarK0).P0(this, this));
            return;
        }
        if (!(o0VarK0 instanceof p426uj.H)) {
            throw new n();
        }
        p426uj.H h3 = (p426uj.H) o0VarK0;
        if (h3.equals(m0.f77066b) || h3.n0() == m0.f77065a.f82351b) {
            sb2.append("???");
            return;
        }
        Y yN0 = h3.n0();
        if ((yN0 instanceof j) && ((j) yN0).f82358a == k.UNINFERRED_TYPE_VARIABLE) {
            if (!((Boolean) wVar.f58249t.c(wVar, w.f58206Y[18])).booleanValue()) {
                sb2.append("???");
                return;
            }
            Y yN1 = h3.n0();
            kotlin.jvm.internal.l.e(yN1, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
            sb2.append(E(((j) yN1).f82359b[0]));
            return;
        }
        if (p133g1.c.l(h3)) {
            D(sb2, h3);
            return;
        }
        if (!k0(h3)) {
            D(sb2, h3);
            return;
        }
        int length = sb2.length();
        ((q) this.f58198e.getValue()).y(sb2, h3, null);
        boolean z11 = sb2.length() != length;
        AbstractC6333z abstractC6333zF = i.f(h3);
        List<AbstractC6333z> listD = i.d(h3);
        boolean zI = i.i(h3);
        boolean zI0 = h3.I0();
        boolean z12 = zI0 || (z11 && abstractC6333zF != null);
        if (z12) {
            if (zI) {
                sb2.insert(length, '(');
            } else {
                if (z11) {
                    C1149a.q(Gj.B.p0(sb2));
                    if (sb2.charAt(Gj.A.K(sb2) - 1) != ')') {
                        sb2.insert(Gj.A.K(sb2), "()");
                    }
                }
                sb2.append("(");
            }
        }
        if (!listD.isEmpty()) {
            sb2.append("context(");
            Iterator<AbstractC6333z> it = listD.subList(0, o.s(listD)).iterator();
            while (it.hasNext()) {
                R(sb2, it.next());
                sb2.append(", ");
            }
            R(sb2, (AbstractC6333z) v.l0(listD));
            sb2.append(") ");
        }
        O(sb2, zI, "suspend");
        if (abstractC6333zF != null) {
            boolean z13 = (k0(abstractC6333zF) && !abstractC6333zF.I0()) || i.i(abstractC6333zF) || !abstractC6333zF.getAnnotations().isEmpty() || (abstractC6333zF instanceof C6322n);
            if (z13) {
                sb2.append("(");
            }
            R(sb2, abstractC6333zF);
            if (z13) {
                sb2.append(")");
            }
            sb2.append(".");
        }
        sb2.append("(");
        if (!i.h(h3) || h3.getAnnotations().x(s.a.f1537p) == null || h3.y().size() > 1) {
            int i10 = 0;
            for (d0 d0Var : i.g(h3)) {
                int i11 = i10 + 1;
                if (i10 > 0) {
                    sb2.append(", ");
                }
                if (((Boolean) wVar.f58227U.c(wVar, w.f58206Y[45])).booleanValue()) {
                    AbstractC6333z type = d0Var.getType();
                    kotlin.jvm.internal.l.f(type, "getType(...)");
                    fVarC = i.c(type);
                } else {
                    fVarC = null;
                }
                if (fVarC != null) {
                    sb2.append(P(fVarC, false));
                    sb2.append(": ");
                }
                sb2.append(e0(d0Var));
                i10 = i11;
            }
        } else {
            sb2.append("???");
        }
        sb2.append(") ");
        int i12 = b.f58201a[s().ordinal()];
        if (i12 == 1) {
            strO = o("->");
        } else {
            if (i12 != 2) {
                throw new n();
            }
            strO = "&rarr;";
        }
        sb2.append(strO);
        sb2.append(" ");
        i.h(h3);
        AbstractC6333z type2 = ((d0) v.l0(h3.y())).getType();
        kotlin.jvm.internal.l.f(type2, "getType(...)");
        R(sb2, type2);
        if (z12) {
            sb2.append(")");
        }
        if (zI0) {
            sb2.append("?");
        }
    }

    public final void T(InterfaceC1069b interfaceC1069b, StringBuilder sb2) {
        if (q().contains(r.OVERRIDE) && !interfaceC1069b.k().isEmpty()) {
            w wVar = this.f58197d;
            if (((z) wVar.f58208B.c(wVar, w.f58206Y[26])) != z.RENDER_OPEN) {
                O(sb2, true, "override");
                if (u()) {
                    sb2.append("/*");
                    sb2.append(interfaceC1069b.k().size());
                    sb2.append("*/ ");
                }
            }
        }
    }

    public final void U(StringBuilder sb2, S s10) {
        S s11 = (S) s10.f3422d;
        InterfaceC1076i interfaceC1076i = (InterfaceC1076i) s10.f3420b;
        if (s11 != null) {
            U(sb2, s11);
            sb2.append('.');
            f name = interfaceC1076i.getName();
            kotlin.jvm.internal.l.f(name, "getName(...)");
            sb2.append(P(name, false));
        } else {
            Y yI = interfaceC1076i.i();
            kotlin.jvm.internal.l.f(yI, "getTypeConstructor(...)");
            sb2.append(a0(yI));
        }
        sb2.append(Z((List) s10.f3421c));
    }

    public final void V(InterfaceC1069b interfaceC1069b, StringBuilder sb2) {
        X xO = interfaceC1069b.O();
        if (xO != null) {
            y(sb2, xO, d.RECEIVER);
            AbstractC6333z type = xO.getType();
            kotlin.jvm.internal.l.f(type, "getType(...)");
            sb2.append(G(type));
            sb2.append(".");
        }
    }

    public final void W(InterfaceC1069b interfaceC1069b, StringBuilder sb2) {
        X xO;
        w wVar = this.f58197d;
        if (((Boolean) wVar.f58212F.c(wVar, w.f58206Y[30])).booleanValue() && (xO = interfaceC1069b.O()) != null) {
            sb2.append(" on ");
            AbstractC6333z type = xO.getType();
            kotlin.jvm.internal.l.f(type, "getType(...)");
            sb2.append(Y(type));
        }
    }

    public final String Y(AbstractC6333z type) {
        kotlin.jvm.internal.l.g(type, "type");
        StringBuilder sb2 = new StringBuilder();
        w wVar = this.f58197d;
        R(sb2, (AbstractC6333z) ((p308oi.l) wVar.f58253y.c(wVar, w.f58206Y[23])).invoke(type));
        return sb2.toString();
    }

    public final String Z(List<? extends d0> typeArguments) {
        kotlin.jvm.internal.l.g(typeArguments, "typeArguments");
        if (typeArguments.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(o("<"));
        v.h0(typeArguments, sb2, ", ", null, null, new C2623u(this, 1), 60);
        sb2.append(o(">"));
        return sb2.toString();
    }

    @Override // p130fj.s
    public final void a() {
        this.f58197d.a();
    }

    public final String a0(Y typeConstructor) {
        kotlin.jvm.internal.l.g(typeConstructor, "typeConstructor");
        InterfaceC1075h klass = typeConstructor.d();
        if ((klass instanceof g0) || (klass instanceof InterfaceC1072e) || (klass instanceof f0)) {
            kotlin.jvm.internal.l.g(klass, "klass");
            return wj.l.f(klass) ? klass.i().toString() : p().a(klass, this);
        }
        if (klass == null) {
            return typeConstructor instanceof C6332y ? ((C6332y) typeConstructor).g(o.f58194a) : typeConstructor.toString();
        }
        throw new IllegalStateException(("Unexpected classifier: " + klass.getClass()).toString());
    }

    @Override // p130fj.s
    public final void b() {
        this.f58197d.b();
    }

    public final void b0(g0 g0Var, StringBuilder sb2, boolean z10) {
        if (z10) {
            sb2.append(o("<"));
        }
        if (u()) {
            sb2.append("/*");
            sb2.append(g0Var.getIndex());
            sb2.append("*/ ");
        }
        O(sb2, g0Var.x(), "reified");
        String label = g0Var.B().getLabel();
        boolean z11 = true;
        O(sb2, label.length() > 0, label);
        y(sb2, g0Var, null);
        Q(g0Var, sb2, z10);
        int size = g0Var.getUpperBounds().size();
        if ((size > 1 && !z10) || size == 1) {
            AbstractC6333z next = g0Var.getUpperBounds().iterator().next();
            if (next == null) {
                m.a(141);
                throw null;
            }
            if (!m.y(next) || !next.I0()) {
                sb2.append(" : ");
                sb2.append(Y(next));
            }
        } else if (z10) {
            for (AbstractC6333z abstractC6333z : g0Var.getUpperBounds()) {
                if (abstractC6333z == null) {
                    m.a(141);
                    throw null;
                }
                if (!m.y(abstractC6333z) || !abstractC6333z.I0()) {
                    if (z11) {
                        sb2.append(" : ");
                    } else {
                        sb2.append(" & ");
                    }
                    sb2.append(Y(abstractC6333z));
                    z11 = false;
                }
            }
        }
        if (z10) {
            sb2.append(o(">"));
        }
    }

    @Override // p130fj.s
    public final void c() {
        this.f58197d.c();
    }

    public final void c0(StringBuilder sb2, List<? extends g0> list) {
        Iterator<? extends g0> it = list.iterator();
        while (it.hasNext()) {
            b0(it.next(), sb2, false);
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
    }

    @Override // p130fj.s
    public final void d(C c10) {
        kotlin.jvm.internal.l.g(c10, "<set-?>");
        this.f58197d.d(c10);
    }

    public final void d0(List<? extends g0> list, StringBuilder sb2, boolean z10) {
        w wVar = this.f58197d;
        if (((Boolean) wVar.w.c(wVar, w.f58206Y[21])).booleanValue() || list.isEmpty()) {
            return;
        }
        sb2.append(o("<"));
        c0(sb2, list);
        sb2.append(o(">"));
        if (z10) {
            sb2.append(" ");
        }
    }

    @Override // p130fj.s
    public final void e(InterfaceC4953b interfaceC4953b) {
        this.f58197d.e(interfaceC4953b);
    }

    public final String e0(d0 typeProjection) {
        kotlin.jvm.internal.l.g(typeProjection, "typeProjection");
        StringBuilder sb2 = new StringBuilder();
        v.h0(Bd.c.l(typeProjection), sb2, ", ", null, null, new C2623u(this, 1), 60);
        return sb2.toString();
    }

    @Override // p130fj.s
    public final void f() {
        this.f58197d.f();
    }

    public final void f0(o0 o0Var, StringBuilder sb2, boolean z10) {
        if (z10 || !(o0Var instanceof n0)) {
            sb2.append(J(o0Var.N() ? "var" : "val"));
            sb2.append(" ");
        }
    }

    @Override // p130fj.s
    public final void g(A a10) {
        kotlin.jvm.internal.l.g(a10, "<set-?>");
        this.f58197d.g(a10);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x006a  */
    public final void g0(n0 n0Var, boolean z10, StringBuilder sb2, boolean z11) {
        boolean z12;
        if (z11) {
            sb2.append(J("value-parameter"));
            sb2.append(" ");
        }
        if (u()) {
            sb2.append("/*");
            sb2.append(n0Var.getIndex());
            sb2.append("*/ ");
        }
        y(sb2, n0Var, null);
        O(sb2, n0Var.p0(), "crossinline");
        O(sb2, n0Var.m0(), "noinline");
        w wVar = this.f58197d;
        v vVar = wVar.f58247r;
        p445vi.l<?>[] lVarArr = w.f58206Y;
        boolean z13 = false;
        if (((Boolean) vVar.c(wVar, lVarArr[16])).booleanValue()) {
            InterfaceC1068a interfaceC1068aD = n0Var.d();
            InterfaceC1071d interfaceC1071d = interfaceC1068aD instanceof InterfaceC1071d ? (InterfaceC1071d) interfaceC1068aD : null;
            if (interfaceC1071d == null || !interfaceC1071d.a0()) {
                z12 = false;
            } else {
                z12 = true;
            }
        } else {
            z12 = false;
        }
        if (z12) {
            O(sb2, ((Boolean) wVar.f58248s.c(wVar, lVarArr[17])).booleanValue(), "actual");
        }
        AbstractC6333z type = n0Var.getType();
        kotlin.jvm.internal.l.f(type, "getType(...)");
        AbstractC6333z abstractC6333zT0 = n0Var.t0();
        AbstractC6333z abstractC6333z = abstractC6333zT0 == null ? type : abstractC6333zT0;
        O(sb2, abstractC6333zT0 != null, "vararg");
        if (z12 || (z11 && !r())) {
            f0(n0Var, sb2, z12);
        }
        if (z10) {
            Q(n0Var, sb2, z11);
            sb2.append(": ");
        }
        sb2.append(Y(abstractC6333z));
        I(n0Var, sb2);
        if (u() && abstractC6333zT0 != null) {
            sb2.append(" /*");
            sb2.append(Y(type));
            sb2.append("*/");
        }
        if (((p308oi.l) wVar.f58254z.c(wVar, lVarArr[24])) != null) {
            if (wVar.n() ? n0Var.z0() : p232kj.d.a(n0Var)) {
                z13 = true;
            }
        }
        if (z13) {
            StringBuilder sb3 = new StringBuilder(" = ");
            p308oi.l lVar = (p308oi.l) wVar.f58254z.c(wVar, lVarArr[24]);
            kotlin.jvm.internal.l.d(lVar);
            sb3.append((String) lVar.invoke(n0Var));
            sb2.append(sb3.toString());
        }
    }

    @Override // p130fj.s
    public final Set<p087dj.c> h() {
        return this.f58197d.h();
    }

    public final void h0(Collection<? extends n0> collection, boolean z10, StringBuilder sb2) {
        w wVar = this.f58197d;
        int i10 = b.f58202b[((A) wVar.f58211E.c(wVar, w.f58206Y[29])).ordinal()];
        boolean z11 = true;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new n();
                }
            } else if (z10) {
            }
            z11 = false;
        }
        int size = collection.size();
        t().a(sb2);
        int i11 = 0;
        for (n0 n0Var : collection) {
            t().c(n0Var, sb2);
            g0(n0Var, z11, sb2, false);
            t().b(n0Var, i11, size, sb2);
            i11++;
        }
        t().d(sb2);
    }

    @Override // p130fj.s
    public final void i() {
        this.f58197d.i();
    }

    public final boolean i0(r rVar, StringBuilder sb2) {
        if (!q().contains(r.VISIBILITY)) {
            return false;
        }
        w wVar = this.f58197d;
        v vVar = wVar.f58243n;
        p445vi.l<?>[] lVarArr = w.f58206Y;
        if (((Boolean) vVar.c(wVar, lVarArr[12])).booleanValue()) {
            rVar = rVar.d();
        }
        if (!((Boolean) wVar.f58244o.c(wVar, lVarArr[13])).booleanValue() && rVar.equals(C1084q.l)) {
            return false;
        }
        sb2.append(J(rVar.b()));
        sb2.append(" ");
        return true;
    }

    @Override // p130fj.s
    public final void j() {
        this.f58197d.j();
    }

    public final void j0(StringBuilder sb2, List list) {
        w wVar = this.f58197d;
        if (((Boolean) wVar.w.c(wVar, w.f58206Y[21])).booleanValue()) {
            return;
        }
        ArrayList arrayList = new ArrayList(0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            g0 g0Var = (g0) it.next();
            List<AbstractC6333z> upperBounds = g0Var.getUpperBounds();
            kotlin.jvm.internal.l.f(upperBounds, "getUpperBounds(...)");
            for (AbstractC6333z abstractC6333z : v.V(upperBounds, 1)) {
                StringBuilder sb3 = new StringBuilder();
                f name = g0Var.getName();
                kotlin.jvm.internal.l.f(name, "getName(...)");
                sb3.append(P(name, false));
                sb3.append(" : ");
                kotlin.jvm.internal.l.d(abstractC6333z);
                sb3.append(Y(abstractC6333z));
                arrayList.add(sb3.toString());
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        sb2.append(" ");
        sb2.append(J("where"));
        sb2.append(" ");
        v.h0(arrayList, sb2, ", ", null, null, null, 124);
    }

    @Override // p130fj.s
    public final void k(Set<? extends r> set) {
        kotlin.jvm.internal.l.g(set, "<set-?>");
        this.f58197d.k(set);
    }

    @Override // p130fj.s
    public final void l(LinkedHashSet linkedHashSet) {
        this.f58197d.l(linkedHashSet);
    }

    @Override // p130fj.s
    public final void m() {
        this.f58197d.m();
    }

    public final String o(String str) {
        return s().a(str);
    }

    public final InterfaceC4953b p() {
        w wVar = this.f58197d;
        return (InterfaceC4953b) wVar.f58232b.c(wVar, w.f58206Y[0]);
    }

    public final Set<r> q() {
        w wVar = this.f58197d;
        return (Set) wVar.f58235e.c(wVar, w.f58206Y[3]);
    }

    public final boolean r() {
        w wVar = this.f58197d;
        return ((Boolean) wVar.f58236f.c(wVar, w.f58206Y[4])).booleanValue();
    }

    public final C s() {
        w wVar = this.f58197d;
        return (C) wVar.f58210D.c(wVar, w.f58206Y[28]);
    }

    public final n.b t() {
        w wVar = this.f58197d;
        return (n.b) wVar.f58209C.c(wVar, w.f58206Y[27]);
    }

    public final boolean u() {
        w wVar = this.f58197d;
        return ((Boolean) wVar.f58240j.c(wVar, w.f58206Y[8])).booleanValue();
    }

    public final String w(InterfaceC1078k declarationDescriptor) {
        InterfaceC1078k interfaceC1078kD;
        String str;
        kotlin.jvm.internal.l.g(declarationDescriptor, "declarationDescriptor");
        StringBuilder sb2 = new StringBuilder();
        declarationDescriptor.D0(new a(), sb2);
        w wVar = this.f58197d;
        v vVar = wVar.f58233c;
        p445vi.l<?>[] lVarArr = w.f58206Y;
        if (((Boolean) vVar.c(wVar, lVarArr[1])).booleanValue() && !(declarationDescriptor instanceof I) && !(declarationDescriptor instanceof Ei.P) && (interfaceC1078kD = declarationDescriptor.d()) != null && !(interfaceC1078kD instanceof D)) {
            sb2.append(" ");
            int i10 = b.f58201a[s().ordinal()];
            if (i10 == 1) {
                str = "defined in";
            } else {
                if (i10 != 2) {
                    throw new n();
                }
                str = "<i>defined in</i>";
            }
            sb2.append(str);
            sb2.append(" ");
            p087dj.d dVarG = h.g(interfaceC1078kD);
            kotlin.jvm.internal.l.f(dVarG, "getFqName(...)");
            sb2.append(dVarG.c() ? "root package" : H(dVarG));
            if (((Boolean) wVar.f58234d.c(wVar, lVarArr[2])).booleanValue() && (interfaceC1078kD instanceof I) && (declarationDescriptor instanceof InterfaceC1081n)) {
                ((InterfaceC1081n) declarationDescriptor).h().getClass();
            }
        }
        return sb2.toString();
    }

    public final String x(Fi.b annotation, d dVar) {
        InterfaceC1071d interfaceC1071dF;
        List<n0> listG;
        kotlin.jvm.internal.l.g(annotation, "annotation");
        StringBuilder sb2 = new StringBuilder();
        sb2.append('@');
        if (dVar != null) {
            sb2.append(dVar.a() + ':');
        }
        AbstractC6333z type = annotation.getType();
        sb2.append(Y(type));
        w wVar = this.f58197d;
        wVar.getClass();
        p445vi.l<?>[] lVarArr = w.f58206Y;
        p445vi.l<?> lVar = lVarArr[38];
        v vVar = wVar.f58220N;
        if (((EnumC4952a) vVar.c(wVar, lVar)).a()) {
            Map<f, g<?>> mapA = annotation.a();
            List list = null;
            InterfaceC1072e interfaceC1072eD = ((Boolean) wVar.f58215I.c(wVar, lVarArr[33])).booleanValue() ? p232kj.d.d(annotation) : null;
            if (interfaceC1072eD != null && (interfaceC1071dF = interfaceC1072eD.F()) != null && (listG = interfaceC1071dF.g()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listG) {
                    if (((n0) obj).z0()) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(p.A(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((n0) it.next()).getName());
                }
                list = arrayList2;
            }
            if (list == null) {
                list = x.f36258a;
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                if (!mapA.containsKey((f) obj2)) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList(p.A(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList4.add(((f) it2.next()).e() + " = ...");
            }
            Set<Map.Entry<f, g<?>>> setEntrySet = mapA.entrySet();
            ArrayList arrayList5 = new ArrayList(p.A(setEntrySet, 10));
            Iterator<T> it3 = setEntrySet.iterator();
            while (it3.hasNext()) {
                Map.Entry entry = (Map.Entry) it3.next();
                f fVar = (f) entry.getKey();
                g<?> gVar = (g) entry.getValue();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(fVar.e());
                sb3.append(" = ");
                sb3.append(!list.contains(fVar) ? B(gVar) : "...");
                arrayList5.add(sb3.toString());
            }
            List listD0 = v.D0(v.u0(arrayList5, arrayList4));
            if (((EnumC4952a) vVar.c(wVar, w.f58206Y[38])).e() || !listD0.isEmpty()) {
                v.h0(listD0, sb2, ", ", "(", ")", null, 112);
            }
        }
        if (u() && (p133g1.c.l(type) || (type.n0().d() instanceof Ei.H.b))) {
            sb2.append(" /* annotation class not found */");
        }
        return sb2.toString();
    }

    public final void y(StringBuilder sb2, Fi.a aVar, d dVar) {
        if (q().contains(r.ANNOTATIONS)) {
            boolean z10 = aVar instanceof AbstractC6333z;
            w wVar = this.f58197d;
            Set<p087dj.c> setH = z10 ? wVar.h() : (Set) wVar.f58217K.c(wVar, w.f58206Y[35]);
            p308oi.l lVar = (p308oi.l) wVar.f58219M.c(wVar, w.f58206Y[37]);
            for (Fi.b bVar : aVar.getAnnotations()) {
                if (!v.T(setH, bVar.c()) && !kotlin.jvm.internal.l.c(bVar.c(), s.a.f1539r) && (lVar == null || ((Boolean) lVar.invoke(bVar)).booleanValue())) {
                    sb2.append(x(bVar, dVar));
                    if (((Boolean) wVar.f58216J.c(wVar, w.f58206Y[34])).booleanValue()) {
                        sb2.append('\n');
                    } else {
                        sb2.append(" ");
                    }
                }
            }
        }
    }
}
